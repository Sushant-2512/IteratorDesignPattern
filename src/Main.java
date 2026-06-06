//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
       Library library=new Library(List.of(new Book("manjula","sushant",30),new Book("mrutujay","khandekar",1000)));
       Iterator<Book> libraryIterator= library.createIterator();;
       while (libraryIterator.hasNext())
       {
           IO.println(libraryIterator.next());
       }
       IO.println("reverse");
       Iterator<Book> reverseIterator=library.createReverseIterator();
       while (reverseIterator.hasNext())
       {
           IO.println(reverseIterator.next());
       }
}
