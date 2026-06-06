public class Book {
    private String name;
    private String author;
    private int noOfPages;

    public Book(String name, String author, int noOfPages) {
        this.name = name;
        this.author = author;
        this.noOfPages = noOfPages;
    }

    @Override
    public String toString() {
        return "name: " + name+", author: "+author+" no of pages: "+noOfPages;
    }

}
