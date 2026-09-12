// NOTE: This problem asks for a JavaBean class also named "LibraryMember", but
// Problem 1 in this same week already defines a different "LibraryMember" class
// (the access-level domain model with membershipPin/branchCode/finesOwed/displayName).
// Renamed to LibraryMemberProfile here to avoid a duplicate-class conflict while
// keeping every required getter/setter/behavior from the spec intact.
public class LibraryMemberProfile {
    private String membershipId;
    private boolean membershipIdSet = false;
    private String name;
    private boolean premiumMember;
    private String securityAnswerHash;

    public LibraryMemberProfile() {
    }

    public String getMembershipId() {
        return membershipId;
    }

    public void setMembershipId(String id) {
        if (!membershipIdSet) {
            this.membershipId = id;
            this.membershipIdSet = true;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPremiumMember() {
        return premiumMember;
    }

    public void setPremiumMember(boolean premium) {
        this.premiumMember = premium;
    }

    public void setSecurityAnswer(String answer) {
        this.securityAnswerHash = String.valueOf(answer.hashCode());
    }

    public static void main(String[] args) {
        LibraryMemberProfile m = new LibraryMemberProfile();
        m.setMembershipId("LIB-8841");
        m.setName("Priya Nair");
        m.setPremiumMember(true);
        System.out.println(m.getMembershipId());

        m.setMembershipId("FAKE-0000");
        System.out.println(m.getMembershipId());

        System.out.println(m.isPremiumMember());

        m.setSecurityAnswer("BlueMountain");
    }
}
