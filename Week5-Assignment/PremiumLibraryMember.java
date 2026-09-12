public class PremiumLibraryMember extends LibraryMember {
    private double loyaltyPoints;

    public PremiumLibraryMember(String membershipPin, String branchCode, double finesOwed, String displayName, double loyaltyPoints) {
        super(membershipPin, branchCode, finesOwed, displayName);
        this.loyaltyPoints = loyaltyPoints;
    }

    double getFinesOwed() {
        return finesOwed;
    }
}
