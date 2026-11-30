package block5.pract24.task3;

import javax.swing.SwingUtilities;

public class Test3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(()->new Editor(new CreateTextDocument()).setVisible(true));
    }
}
