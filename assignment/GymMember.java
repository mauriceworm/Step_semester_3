package assignment;

import java.util.ArrayList;
import java.util.List;

// NOTE ON WORDING: Problem 2 specifies displayInfo() must return e.g.
// "Standard Member | Sessions: 0", but Problem 4's batchPrint(...) sample shows the
// shortened "Standard | Sessions: 0". Since batchPrint is required to call
// displayInfo() polymorphically (no separate string-building), both can't be literal.
// This class follows Problem 2's explicit displayInfo() wording as the source of truth.
public class GymMember {
    private String memberId;
    private int monthlyFee;
    private int sessionsAttended;
    private final List<Integer> lateFeeHistory = new ArrayList<>();
    private int feesPaid;
    public final String membershipNumber;

    private static int membersEnrolled = 0;

    public GymMember(String memberId, int monthlyFee) {
        if (memberId == null || memberId.trim().isEmpty() || memberId.length() < 4) {
            throw new IllegalArgumentException("Invalid memberId: must be at least 4 non-blank characters");
        }
        this.memberId = memberId;
        this.monthlyFee = monthlyFee;
        membersEnrolled++;
        this.membershipNumber = "GYM-" + (2000 + membersEnrolled);
    }

    public GymMember(int monthlyFee) {
        this.memberId = "AUTO-" + (membersEnrolled + 1);
        this.monthlyFee = monthlyFee;
        membersEnrolled++;
        this.membershipNumber = "GYM-" + (2000 + membersEnrolled);
    }

    void attendSession() {
        sessionsAttended++;
    }

    int getSessionsAttended() {
        return sessionsAttended;
    }

    protected void chargeLateFee(int amount) {
        lateFeeHistory.add(amount);
    }

    int[] getLateFeeHistory() {
        int[] copy = new int[lateFeeHistory.size()];
        for (int i = 0; i < copy.length; i++) {
            copy[i] = lateFeeHistory.get(i);
        }
        return copy;
    }

    int getTotalLateFees() {
        int total = 0;
        for (int fee : lateFeeHistory) {
            total += fee;
        }
        return total;
    }

    String displayInfo() {
        return "Standard Member | Sessions: " + sessionsAttended;
    }

    void payFee(int amount) {
        feesPaid += amount;
    }

    void payFee(int amount, String mode) {
        payFee(amount);
    }

    int getFeesPaid() {
        return feesPaid;
    }

    static boolean isValidReferralCode(String code) {
        if (code == null || code.length() != 4) return false;
        if (code.charAt(0) != 'G') return false;
        if (!Character.isDigit(code.charAt(1))) return false;
        if (!Character.isDigit(code.charAt(2))) return false;
        if (!Character.isUpperCase(code.charAt(3))) return false;
        return true;
    }

    static int getMembersEnrolled() {
        return membersEnrolled;
    }

    static String signUpBatch(String[] memberIds, int monthlyFee) {
        int signedUp = 0, rejected = 0;
        for (String id : memberIds) {
            try {
                new GymMember(id, monthlyFee);
                signedUp++;
            } catch (IllegalArgumentException e) {
                rejected++;
            }
        }
        return "Signed Up: " + signedUp + " | Rejected: " + rejected;
    }

    static String classifyGeneration(GymMember member) {
        if (member instanceof EliteMember) {
            return "Multilevel descendant (3 generations deep)";
        }
        if (member instanceof GroupClassMember) {
            return "Hierarchical sibling (independent branch)";
        }
        if (member instanceof PremiumMember) {
            return "Direct subclass";
        }
        return "Base class";
    }

    static int getTotalSessionsAttended(GymMember[] members) {
        int total = 0;
        for (GymMember m : members) {
            total += m.getSessionsAttended();
        }
        return total;
    }

    static String batchPrint(GymMember[] members) {
        StringBuilder sb = new StringBuilder();
        for (GymMember m : members) {
            sb.append(m.displayInfo());
            if (m instanceof PremiumMember) {
                sb.append(" [Trainer via downcast: ").append(((PremiumMember) m).getTrainerName()).append("]");
            }
            sb.append(" | ");
        }
        return sb.toString();
    }

    static String processWeeklyCheckIn(GymMember[] members) {
        int processed = 0, nullSkipped = 0, group = 0, individual = 0;
        for (GymMember m : members) {
            if (m == null) {
                nullSkipped++;
                continue;
            }
            processed++;
            if (m instanceof GroupClassMember) {
                group++;
            } else {
                individual++;
            }
        }
        return processed + " processed | " + nullSkipped + " null skipped | " + group + " group | " + individual + " individual";
    }

    public static void main(String[] args) {
        // Problem 1
        try {
            new GymMember("GM1", 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("construction rejected");
        }

        PremiumMember p = new PremiumMember("MEM01", 2000, "Coach Riya");
        p.attendSession();
        p.attendSession();
        System.out.println(p.getSessionsAttended());

        System.out.println(signUpBatch(new String[]{"MEM1", "GM1", "MEM2", " ", "MEM3"}, 1000));

        // Problem 2
        System.out.println(new GymMember("MEM1", 1000).displayInfo());
        System.out.println(new PremiumMember("MEM2", 2000, "Coach Riya").displayInfo());
        System.out.println(new EliteMember("MEM3", 3000, "Coach Arjun", "L12").displayInfo());
        System.out.println(new GroupClassMember("MEM4", 1500, "Zumba").displayInfo());

        EliteMember eliteMember = new EliteMember("MEM9", 3000, "Coach Arjun", "L20");
        GroupClassMember groupClassMember = new GroupClassMember("MEM10", 1500, "Yoga");
        System.out.println(classifyGeneration(eliteMember));
        System.out.println(classifyGeneration(groupClassMember));

        PremiumMember premiumMember = new PremiumMember("MEM11", 2000, "Coach Riya");
        premiumMember.attendSession();
        premiumMember.attendSession();
        premiumMember.attendSession();
        eliteMember.attendSession();
        eliteMember.attendSession();
        groupClassMember.attendSession();
        groupClassMember.attendSession();
        groupClassMember.attendSession();
        groupClassMember.attendSession();
        System.out.println(getTotalSessionsAttended(new GymMember[]{premiumMember, eliteMember, groupClassMember}));

        // Problem 3
        PremiumMember p2 = new PremiumMember("MEM5", 2000, "Coach Riya");
        p2.chargeLateFee(200);
        System.out.println(p2.getTotalLateFees());
        int[] history = p2.getLateFeeHistory();
        history[0] = 999;
        System.out.println(java.util.Arrays.toString(p2.getLateFeeHistory()));

        // Problem 4
        System.out.println(batchPrint(new GymMember[]{
                new GymMember("MEM6", 1000),
                new PremiumMember("MEM7", 2000, "Coach Riya")
        }));

        try {
            GymMember plain = new GymMember("MEM8", 1000);
            PremiumMember bad = (PremiumMember) plain;
        } catch (ClassCastException e) {
            System.out.println("ClassCastException at runtime");
        }

        // Problem 5
        GymMember m1 = new GymMember(1000);
        System.out.println(m1.membershipNumber);
        System.out.println(GymMember.getMembersEnrolled());

        System.out.println(isValidReferralCode("G45B"));
        System.out.println(isValidReferralCode("G4B"));
        System.out.println(isValidReferralCode("X45B"));

        m1.payFee(500);
        m1.payFee(500, "UPI");
        System.out.println(m1.getFeesPaid());

        System.out.println(processWeeklyCheckIn(new GymMember[]{
                new GroupClassMember(1500, "Zumba"),
                null,
                new GymMember(1000)
        }));
    }
}
