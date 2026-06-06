import java.util.Iterator;
import java.util.List;

public class Library  implements BooKCollection{

   private List<Book> books;

    public Library(List<Book> books) {
        this.books = books;
    }


    @Override
    public Iterator<Book> createIterator() {
       return new LibraryIterator(books);
    }

    @Override
    public Iterator<Book> createReverseIterator() {
        return new LibraryReverseIterator(books);
    }
}
