abstract class LibraryItem {
    private String itemId;
    private String title;
    protected boolean isReserved = false; // Accessible to subclasses

    public LibraryItem(String itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    public String getTitle() { return title; }
    public abstract void processLoan();
}

class TextBook extends LibraryItem {
    public TextBook(String id, String title) { super(id, title); }

    @Override
    public void processLoan() {
        if (!isReserved) {
            isReserved = true;
            System.out.println("Textbook '" + getTitle() + "' issued for 14 days.");
        } else {
            System.out.println("Error: '" + getTitle() + "' is already on loan.");
        }
    }
}

class ResearchPaper extends LibraryItem {
    public ResearchPaper(String id, String title) { super(id, title); }

    @Override
    public void processLoan() {
        System.out.println("Generating secure PDF link for: " + getTitle());
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        LibraryItem book = new TextBook("B101", "Java Core");
        LibraryItem paper = new ResearchPaper("R99", "AI Ethics");

        book.processLoan(); // TC 1: Success
        book.processLoan(); // TC 2: Already on loan
        paper.processLoan(); // TC 3: Digital behavior
    }
}