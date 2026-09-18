package assignment;

public class PremiumMember extends GymMember {
    private String trainerName;

    public PremiumMember(String memberId, int monthlyFee, String trainerName) {
        super(memberId, monthlyFee);
        this.trainerName = trainerName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    @Override
    String displayInfo() {
        return "Premium Member | Trainer: " + trainerName + " | Sessions: " + getSessionsAttended();
    }

    @Override
    protected void chargeLateFee(int amount) {
        // Halve the fee, then reuse the parent's own deduction + recording logic.
        super.chargeLateFee(amount / 2);
    }
}
