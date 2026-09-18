package practice;

import java.util.ArrayList;
import java.util.List;

// NOTE ON WORDING: Problem 2 specifies displayInfo() must return e.g.
// "General Member | Books Borrowed: 0", but Problem 4's batchPrint(...) sample shows the
// shortened "General | Books: 0". Since batchPrint is required to call displayInfo()
// polymorphically (no separate string-building), both can't be literal. This class
// follows Problem 2's explicit displayInfo() wording as the source of truth.
public class LibraryMember {
    private String memberId;
    private int borrowLimit;
    private int booksBorrowed;
    private final List<Integer> fineHistory = new ArrayList<>();
    public final String memberNumber;

    private static int membersEnrolled = 0;

    public LibraryMember(String memberId, int borrowLimit) {
        if (memberId == null || memberId.trim().isEmpty() || memberId.length() < 4) {
            throw new IllegalArgumentException("Invalid memberId: must be at least 4 non-blank characters");
        }
        this.memberId = memberId;
        this.borrowLimit = borrowLimit;
        membersEnrolled++;
        this.memberNumber = "LIB-" + (100 + membersEnrolled);
    }

    public LibraryMember(int borrowLimit) {
        this.memberId = "AUTO-" + (membersEnrolled + 1);
        this.borrowLimit = borrowLimit;
        membersEnrolled++;
        this.memberNumber = "LIB-" + (100 + membersEnrolled);
    }

    void borrowBook() {
        booksBorrowed++;
    }

    void borrowBook(String genre) {
        borrowBook();
    }

    int getBooksBorrowed() {
        return booksBorrowed;
    }

    protected void chargeFine(int amount) {
        fineHistory.add(amount);
    }

    int[] getFineHistory() {
        int[] copy = new int[fineHistory.size()];
        for (int i = 0; i < copy.length; i++) {
            copy[i] = fineHistory.get(i);
        }
        return copy;
    }

    int getTotalFine() {
        int total = 0;
        for (int fine : fineHistory) {
            total += fine;
        }
        return total;
    }

    String displayInfo() {
        return "General Member | Books Borrowed: " + booksBorrowed;
    }

    static boolean isValidRenewalCode(String code) {
        if (code == null || code.length() != 4) return false;
        if (code.charAt(0) != 'R') return false;
        if (!Character.isDigit(code.charAt(1))) return false;
        if (!Character.isDigit(code.charAt(2))) return false;
        if (!Character.isUpperCase(code.charAt(3))) return false;
        return true;
    }

    static int getMembersEnrolled() {
        return membersEnrolled;
    }

    static String enrollBatch(String[] memberIds, int borrowLimit) {
        int enrolled = 0, rejected = 0;
        for (String id : memberIds) {
            try {
                new LibraryMember(id, borrowLimit);
                enrolled++;
            } catch (IllegalArgumentException e) {
                rejected++;
            }
        }
        return "Enrolled: " + enrolled + " | Rejected: " + rejected;
    }

    static String classifyGeneration(LibraryMember member) {
        if (member instanceof HonorsStudentMember) {
            return "Multilevel descendant (3 generations deep)";
        }
        if (member instanceof FacultyMember) {
            return "Hierarchical sibling (independent branch)";
        }
        if (member instanceof StudentMember) {
            return "Direct subclass";
        }
        return "Base class";
    }

    static int getTotalBooksBorrowed(LibraryMember[] members) {
        int total = 0;
        for (LibraryMember m : members) {
            total += m.getBooksBorrowed();
        }
        return total;
    }

    static String batchPrint(LibraryMember[] members) {
        StringBuilder sb = new StringBuilder();
        for (LibraryMember m : members) {
            sb.append(m.displayInfo());
            if (m instanceof StudentMember) {
                sb.append(" [Course via downcast: ").append(((StudentMember) m).getCourse()).append("]");
            }
            sb.append(" | ");
        }
        return sb.toString();
    }

    static String processNightlyAudit(LibraryMember[] members) {
        int processed = 0, nullSkipped = 0, faculty = 0, regular = 0;
        for (LibraryMember m : members) {
            if (m == null) {
                nullSkipped++;
                continue;
            }
            processed++;
            if (m instanceof FacultyMember) {
                faculty++;
            } else {
                regular++;
            }
        }
        return processed + " processed | " + nullSkipped + " null skipped | " + faculty + " faculty | " + regular + " regular";
    }

    public static void main(String[] args) {
        // Problem 1
        try {
            new LibraryMember("LB1", 3);
        } catch (IllegalArgumentException e) {
            System.out.println("construction rejected");
        }

        StudentMember s = new StudentMember("STU10", 3, "CSE");
        s.borrowBook();
        s.borrowBook();
        System.out.println(s.getBooksBorrowed());

        System.out.println(enrollBatch(new String[]{"STU1", "LB1", "STU2", " ", "STU3"}, 3));

        // Problem 2
        System.out.println(new LibraryMember("STU1", 3).displayInfo());
        System.out.println(new StudentMember("STU2", 3, "CSE").displayInfo());
        System.out.println(new HonorsStudentMember("STU3", 3, "ECE", 2).displayInfo());
        System.out.println(new FacultyMember("STU4", 5, "Physics").displayInfo());

        HonorsStudentMember honorsMember = new HonorsStudentMember("STU7", 3, "ECE", 2);
        FacultyMember facultyMember = new FacultyMember("STU8", 5, "Physics");
        System.out.println(classifyGeneration(honorsMember));
        System.out.println(classifyGeneration(facultyMember));

        StudentMember studentMember = new StudentMember("STU9", 3, "CSE");
        studentMember.borrowBook();
        studentMember.borrowBook();
        honorsMember.borrowBook();
        facultyMember.borrowBook();
        facultyMember.borrowBook();
        facultyMember.borrowBook();
        System.out.println(getTotalBooksBorrowed(new LibraryMember[]{studentMember, honorsMember, facultyMember}));

        // Problem 3
        StudentMember s2 = new StudentMember("STU5", 3, "CSE");
        s2.chargeFine(100);
        System.out.println(s2.getTotalFine());
        int[] history = s2.getFineHistory();
        history[0] = 999;
        System.out.println(java.util.Arrays.toString(s2.getFineHistory()));

        // Problem 4
        // NOTE: The PDF's own Problem 4 examples reuse 3-character ids ("LB5", "LB6"),
        // which Problem 1's explicit rule (reject ids shorter than 4 characters) would
        // itself reject -- "LB1" is rejected for exactly this reason earlier in this
        // same demo. Using valid 4+ character ids here ("LIB5", "LIB6") instead so the
        // demo actually runs, while keeping Problem 1's validation rule intact.
        System.out.println(batchPrint(new LibraryMember[]{
                new LibraryMember("LIB5", 3),
                new StudentMember("STU6", 3, "ECE")
        }));

        try {
            LibraryMember plain = new LibraryMember("LIB6", 3);
            StudentMember bad = (StudentMember) plain;
        } catch (ClassCastException e) {
            System.out.println("ClassCastException at runtime");
        }

        // Problem 5
        LibraryMember m1 = new LibraryMember(3);
        System.out.println(m1.memberNumber);
        System.out.println(LibraryMember.getMembersEnrolled());

        System.out.println(isValidRenewalCode("R12A"));
        System.out.println(isValidRenewalCode("R1A"));
        System.out.println(isValidRenewalCode("X12A"));

        m1.borrowBook();
        m1.borrowBook("Fiction");
        System.out.println(m1.getBooksBorrowed());

        System.out.println(processNightlyAudit(new LibraryMember[]{
                new FacultyMember(5, "Physics"),
                null,
                new LibraryMember(3)
        }));
    }
}
