import java.util.Iterator;

public interface BooKCollection {
    Iterator<Book> createIterator();
   Iterator<Book> createReverseIterator();
}
