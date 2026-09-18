package practice;

public class StudentMember extends LibraryMember {
    protected String course;

    public StudentMember(String memberId, int borrowLimit, String course) {
        super(memberId, borrowLimit);
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    @Override
    String displayInfo() {
        return "Student Member | Course: " + course + " | Books Borrowed: " + getBooksBorrowed();
    }

    @Override
    protected void chargeFine(int amount) {
        // Halve the fine, then reuse the parent's own deduction + recording logic.
        super.chargeFine(amount / 2);
    }
}
