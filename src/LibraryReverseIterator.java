import java.util.Iterator;
import java.util.List;

public class LibraryReverseIterator  implements Iterator<Book> {

    private final List<Book> bookList;
    private int start;
    public LibraryReverseIterator(List<Book> bookList) {
        this.bookList = bookList;
        start=bookList.size()-1;
    }

    @Override
    public boolean hasNext() {
        return start>=0;
    }

    @Override
    public Book next() {
        return bookList.get(start--);
    }
}
