package block5.pract24.task3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;

public class TextDocument implements IDocument {
    private final JTextArea text;
    private final JScrollPane view;
    private Path path;

    public TextDocument(String content, Path path) {
        text=new JTextArea(content, 20, 60);
        view=new JScrollPane(text);
        this.path=path;
    }

    public JComponent getView() {
        return view;
    }

    public Path getPath() {
        return path;
    }

    public void save(Path destination) throws IOException {
        Files.writeString(destination, text.getText());
        path=destination;
    }
}
