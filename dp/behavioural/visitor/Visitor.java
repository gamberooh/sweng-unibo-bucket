import java.util.ArrayList;
import java.util.List;

// 1. Interfaccia Visitor (corrisponde a Visitor nella slide 46)
interface ArchiveVisitor {
    void visitFile(File file);
    void visitDirectory(Directory directory);
}

// 2. Concrete Visitor: calcola lo spazio totale senza usare computeDimension()
class SizeCalculatorVisitor implements ArchiveVisitor {
    private double totalSize = 0;

    @Override
    public void visitFile(File file) {
        totalSize += file.dimension;
    }

    @Override
    public void visitDirectory(Directory directory) {
        // Le cartelle non hanno peso proprio, il visitor proseguirà sui figli
    }

    public double getTotalSize() {
        return totalSize;
    }
}

// 3. Component (astratto)
abstract class ArchiveElement {
    String name;
    double dimension;

    public ArchiveElement(String name, double dimension) {
        this.name = name;
        this.dimension = dimension;
    }

    abstract double computeDimension();
    abstract void accept(ArchiveVisitor visitor);

    void add(ArchiveElement element) {
        throw new UnsupportedOperationException("Operazione non supportata su una foglia");
    }

    void remove(ArchiveElement element) {
        throw new UnsupportedOperationException("Operazione non supportata su una foglia");
    }
}

// 4. Leaf
class File extends ArchiveElement {
    public File(String name, double dimension) {
        super(name, dimension);
    }

    @Override
    public double computeDimension() {
        return dimension;
    }

    @Override
    public void accept(ArchiveVisitor visitor) {
        visitor.visitFile(this);
    }
}

// 5. Composite
class Directory extends ArchiveElement {
    private List<ArchiveElement> elements = new ArrayList<>();

    public Directory(String name) {
        super(name, 0);
    }

    @Override
    public double computeDimension() {
        double total = 0;
        for (ArchiveElement el : elements) {
            total += el.computeDimension();
        }
        return total;
    }

    @Override
    public void accept(ArchiveVisitor visitor) {
        visitor.visitDirectory(this);
        // Propaga il visitor a tutti i figli (slide 46)
        for (ArchiveElement el : elements) {
            el.accept(visitor);
        }
    }

    @Override
    public void add(ArchiveElement element) {
        elements.add(element);
    }

    @Override
    public void remove(ArchiveElement element) {
        elements.remove(element);
    }
}

// 6. Test nel main
public class Visitor {
    public static void main(String[] args) {
        ArchiveElement f1 = new File("appunti.pdf", 12.5);
        ArchiveElement f2 = new File("foto.png", 4.0);
        ArchiveElement f3 = new File("video.mp4", 100.0);

        Directory docs = new Directory("Documenti");
        docs.add(f1);
        docs.add(f2);

        Directory root = new Directory("Root");
        root.add(docs);
        root.add(f3);

        // Test Composite puro
        System.out.println("Dimensione via Composite: " + root.computeDimension() + " MB");

        // Test Visitor sull'albero Composite
        SizeCalculatorVisitor sizeVisitor = new SizeCalculatorVisitor();
        root.accept(sizeVisitor);
        System.out.println("Dimensione via Visitor:   " + sizeVisitor.getTotalSize() + " MB");
    }
}