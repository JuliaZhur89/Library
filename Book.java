public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;




    public Book (String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;


    }

    public boolean isBig(){
        if (pages > 500){
            return true;
        }
        else {
            return false;
        }
    }

    public boolean matches(String word){
        if (title.contains(word)|| author.name.contains(word) || author.surname.contains(word)){
            return true;
        }
        else {
            return false;
        }
    }

    public int estimatePrice(){
        int price = 3 * pages;
        double squareRoot = Math.sqrt(author.rating);
        int sum = (int) Math.floor(price*squareRoot);
        if (sum < 250){
            return 250;
        }
        else {
            return sum;
        }

    }

    public String toString (){
        return title + " (" + author + ") " + " [" + pages + "с. " + releaseYear + " год]";
    }
}
