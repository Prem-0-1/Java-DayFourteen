import java.util.Scanner;

abstract class LibraryItem {
    private String title;
    protected boolean isReserved = false;

    public LibraryItem(String title) { this.title = title; }
    public String getTitle() { return title; }
    public abstract void processLoan();
}

class TextBook extends LibraryItem {
    public TextBook(String title) { super(title); }
    @Override
    public void processLoan() {
        if(!isReserved) {
            isReserved = true;
            System.out.println(getTitle() + " Issued.");
        } else System.out.println(getTitle() + " Unavailable.");
    }
}

class ResearchPaper extends LibraryItem {
    public ResearchPaper(String title) { super(title); }
    @Override
    public void processLoan() { System.out.println("PDF Link for " + getTitle() + " sent."); }
}

public class ChallengeLibrary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Item Title: ");
        String title = sc.nextLine();
        System.out.println("Type: 1.Book 2.Paper");
        int choice = sc.nextInt();

        LibraryItem item = (choice == 1) ? new TextBook(title) : new ResearchPaper(title);
        item.processLoan();
        sc.close();
    }
}