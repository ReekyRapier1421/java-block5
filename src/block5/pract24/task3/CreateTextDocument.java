package block5.pract24.task3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CreateTextDocument implements ICreateDocument {
    public IDocument CreateNew() {
        return new TextDocument("", null);
    }

    public IDocument CreateOpen(Path path) throws IOException {
        return new TextDocument(Files.readString(path), path);
    }
}
