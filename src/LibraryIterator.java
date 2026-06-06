import java.util.Iterator;
import java.util.List;

public class LibraryIterator implements Iterator<Book> {

    private final List<Book> books;
    private  int start=0;

    public LibraryIterator(List<Book> books) {
        this.books = books;

    }


    @Override
    public boolean hasNext() {
       return start <books.size();
    }

    @Override
    public Book next() {
      return books.get(start++);
    }
}
