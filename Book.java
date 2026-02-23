public class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies;

    public Book(String title, String author, String isbn, int copies) throws MalformedBookEntryException,InvalidISBNException {
        validateTitle(title);
        validateAuthor(author);
        validateIsbn(isbn);
        validateCopies(copies);
        this.title=title.trim();
        this.author=author.trim();
        this.isbn=isbn.trim();
        this.copies=copies;
    }

    //getters to deal with encapsulated data
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopies() {
        return copies;
    }

    /**This function validates the title entry before initializing it in the constructor
     * 
     * @param title
     * @throws MalformedBookEntryException if the title is null or empty
    */
    public void validateTitle(String title) throws MalformedBookEntryException {
        if(title==null||title.trim().isEmpty()){
            throw new MalformedBookEntryException("Title is empty. Please enter a title");
        }
    }

    /**
     * This function validates the author entry before initializing it in the constructor
     * @param author
     * @throws MalformedBookEntryException if the author is null or empty
     */
    public void validateAuthor(String author) throws MalformedBookEntryException {
        if(author==null||author.trim().isEmpty()){
            throw new MalformedBookEntryException("Author name is empty. Please enter an author");
        }
    }

    /**
     * This function validates the ISBN entry before initializing it in the constructor
     * @param isbn
     * @throws InvalidISBNException if the ISBN is not exactly 13 digits or contains non-numeric characters
     */
    public void validateIsbn(String isbn) throws InvalidISBNException{
        if (isbn==null||!isbn.trim().matches("[0-9]{13}")) {
        throw new InvalidISBNException("ISBN must be exactly 13 digits and contain only numeric characters.");
    }
    }

    /**
     * This function validates the copies entry before initializing it in the constructor
     * @param copies
     * @throws MalformedBookEntryException if the copies is not greater than zero
     */
    public void validateCopies(int copies) throws MalformedBookEntryException{
        if(copies<=0){
            throw new MalformedBookEntryException("Copies must be an integer and greater than zero.");
        }
    }  

}
