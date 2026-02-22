public class VI implements SIM {

    private double balance;

    @Override
    public void recharge(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid recharge amount");
            return;
        }
        balance += amt;
        System.out.println("VI SIM is recharged");
        currentBalance();
    }

    @Override
    public void currentBalance() {
        System.out.println("VI SIM current balance: " + balance);
    }

    @Override
    public String call(Long mn) {
        if (balance <= 0)
            return "VI: Low balance. Please recharge.";
        return "VI: The number you are dialing is unreachable.";
    }

    @Override
    public String sms(Long mn, String msg) {
        if (balance <= 0)
            return "VI: Low balance. Please recharge.";
        return "VI: Your message sent successfully";
    }
}
