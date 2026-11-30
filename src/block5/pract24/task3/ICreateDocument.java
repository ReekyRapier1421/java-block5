package block5.pract24.task3;

import java.io.IOException;
import java.nio.file.Path;

public interface ICreateDocument {
    IDocument CreateNew();
    IDocument CreateOpen(Path path) throws IOException;
}
