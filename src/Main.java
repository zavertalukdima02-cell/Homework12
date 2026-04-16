public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Стивен ", "Кинг");
        Author author2 = new Author("Айзек", "Азимов");

        Book book1 = new Book("Сияние", author1, 1994);
        Book book2 = new Book("Сами боги", author1, 1962);
        System.out.println(author1.getFullName());
        System.out.println(book1.getName());
        System.out.println(book1.getYearPublish());
        book1.setYearPublish(1977);
        System.out.println(book1.getYearPublish());
        System.out.println(book2.getYearPublish());
        book2.setYearPublish(1972);
        System.out.println(book2.getYearPublish());
        System.out.println(author2.getFullName());
        System.out.println(book2.getName());
    }
}