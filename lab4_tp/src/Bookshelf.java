import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

//Book хранит элементы Bookshelf
record Book(String title, String author) {
}

//Iterator - книжная полка.
public class Bookshelf implements Iterable<Book> {
    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }
    @Override
    public Iterator<Book> iterator() {
        return new ForwardIterator();
    }

    public Iterator<Book> reverseIterator() {
        return new ReverseIterator();
    }

    private class ForwardIterator implements Iterator<Book> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < books.size();
        }

        @Override
        public Book next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Книги закончились");
            }
            return books.get(index++);
        }
    }

    private class ReverseIterator implements Iterator<Book> {
        private int index = books.size() - 1;

        @Override
        public boolean hasNext() {
            return index >= 0;
        }

        @Override
        public Book next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Книги закончились");
            }
            return books.get(index--);
        }
    }
}