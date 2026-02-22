public class BSNL implements SIM {

    private double balance;

    @Override
    public void recharge(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid recharge amount");
            return;
        }
        balance += amt;
        System.out.println("BSNL SIM is recharged");
        currentBalance();
    }

    @Override
    public void currentBalance() {
        System.out.println("BSNL SIM existing balance: " + balance);
    }

    @Override
    public String call(Long mn) {
        return "BSNL: All lines are busy. Please dial after some time.";
    }

    @Override
    public String sms(Long nm, String msg) {
        return "BSNL: Your message sent successfully";
    }
}
