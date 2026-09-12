public class FeeAccount {
    static int hostelCount = 0;
    static int dayScholarCount = 0;

    void pay(double amount) {
        dayScholarCount++;
        System.out.println("Paid in one go (day-scholar account)");
    }

    static void processPayment(FeeAccount account, double amount) {
        if (account instanceof HostelFeeAccount) {
            ((HostelFeeAccount) account).payInInstallments(amount);
        } else {
            account.pay(amount);
        }
    }

    public static void main(String[] args) {
        FeeAccount[] accounts = {new HostelFeeAccount(), new HostelFeeAccount(), new FeeAccount(), new FeeAccount()};
        double amount = 60000;

        for (FeeAccount account : accounts) {
            processPayment(account, amount);
        }

        System.out.println("Hostel accounts processed: " + hostelCount + " | Day-scholar accounts processed: " + dayScholarCount);
    }
}

class HostelFeeAccount extends FeeAccount {
    void payInInstallments(double amount) {
        hostelCount++;
        System.out.println("Paid in two installments (hostel account)");
    }
}
