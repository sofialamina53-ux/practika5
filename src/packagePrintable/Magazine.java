package packagePrintable;

public class Magazine implements Printable {
    private String name;
    private int issueNumber;

    public Magazine(String name, int issueNumber) {
        this.name = name;
        this.issueNumber = issueNumber;
    }

    @Override
    public void print() {
        System.out.println("Журнал: '" + name + "', номер: " + issueNumber);
    }

    public String getName() {
        return name;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
}
