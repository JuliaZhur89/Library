public class Main {
    public static void main (String [] args) {

        Author author1 = new Author("Анжей", "Сапковский", 4);
        Book book1 = new Book("Перекресток воронов", 2025, author1, 320);
        Author author2 = new Author("Михаил", "Булгаков", 4);
        Book book2 = new Book("Мастер и Маргарита", 2021, author2, 448);
        Author author3 = new Author("Рэй", "Брэдбери", 5);
        Book book3 = new Book("451 градус по Фаренгейту", 2023, author3, 320);
        Author author4 = new Author("Юрий", "Беспалов", 3);
        Book book4 = new Book("Дела о наследовании", 2014, author4, 240);
        Author author5 = new Author("Федор", "Достоевский", 5);
        Book book5 = new Book("Преступление и наказание", 2025, author5, 592);


        System.out.println(book1.toString());
        System.out.println("является ли книга большой:" + book1.isBig());
        System.out.println(book1.matches("Анжей"));
        System.out.println("Цена книги: " + book1.estimatePrice());
        System.out.println();
        System.out.println(book2.toString());
        System.out.println("является ли книга большой:" + book2.isBig());
        System.out.println(book2.matches("Булгаков"));
        System.out.println("Цена книги: " + book2.estimatePrice());
        System.out.println();
        System.out.println(book3.toString());
        System.out.println("является ли книга большой:" + book3.isBig());
        System.out.println(book3.matches("451"));
        System.out.println("Цена книги: " + book3.estimatePrice());
        System.out.println();
        System.out.println(book4.toString());
        System.out.println("является ли книга большой:" + book4.isBig());
        System.out.println(book4.matches("наслед"));
        System.out.println("Цена книги: " + book4.estimatePrice());
        System.out.println();
        System.out.println(book5.toString());
        System.out.println("является ли книга большой:" + book5.isBig());
        System.out.println(book1.matches("наказ"));
        System.out.println("Цена книги: " + book5.estimatePrice());



    }

}
