package block5.pract24.task3;

import java.io.IOException;
import java.nio.file.Path;
import javax.swing.JComponent;

public interface IDocument {
    JComponent getView();
    Path getPath();
    void save(Path path) throws IOException;
}
