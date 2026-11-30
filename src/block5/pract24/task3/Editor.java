package block5.pract24.task3;

import java.io.IOException;
import java.nio.file.Path;
import javax.swing.*;

public class Editor extends JFrame {
    private final ICreateDocument factory;
    private final JFileChooser chooser=new JFileChooser();
    private IDocument document;

    public Editor(ICreateDocument factory) {
        super("Редактор");
        this.factory=factory;
        JMenu file=new JMenu("File");
        addItem(file, "New", ()->display(factory.CreateNew()));
        addItem(file, "Open", this::open);
        addItem(file, "Save", this::save);
        addItem(file, "Exit", this::dispose);
        JMenuBar bar=new JMenuBar();
        bar.add(file);
        setJMenuBar(bar);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        display(factory.CreateNew());
        pack();
        setLocationRelativeTo(null);
    }

    private void addItem(JMenu menu, String name, Runnable action) {
        JMenuItem item=new JMenuItem(name);
        item.addActionListener(event->action.run());
        menu.add(item);
    }

    private void display(IDocument next) {
        document=next;
        setContentPane(next.getView());
        updateTitle();
        revalidate();
        repaint();
    }

    private void updateTitle() {
        Path path=document.getPath();
        setTitle(path==null?"Новый документ":path.getFileName().toString());
    }

    private void open() {
        if (chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION) {
            try {
                display(factory.CreateOpen(chooser.getSelectedFile().toPath()));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "ошибка чтения: "+e.getMessage());
            }
        }
    }

    private void save() {
        Path path=document.getPath();
        if (path==null) {
            if (chooser.showSaveDialog(this)!=JFileChooser.APPROVE_OPTION) {
                return;
            }
            path=chooser.getSelectedFile().toPath();
        }
        try {
            document.save(path);
            updateTitle();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "ошибка записи: "+e.getMessage());
        }
    }
}
