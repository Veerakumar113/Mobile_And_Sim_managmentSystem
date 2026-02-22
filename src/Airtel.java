public class Airtel implements SIM {

    private double balance;

    @Override
    public void recharge(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid recharge amount");
            return;
        }
        balance += amt;
        System.out.println("Airtel SIM is recharged");
        currentBalance();
    }

    @Override
    public void currentBalance() {
        System.out.println("Airtel SIM existing balance: " + balance);
    }

    @Override
    public String call(Long mn) {
        return "Airtel: The number you are dialing is currently busy.";
    }

    @Override
    public String sms(Long nm, String msg) {
        return "Airtel: Your message sent successfully";
    }
}
