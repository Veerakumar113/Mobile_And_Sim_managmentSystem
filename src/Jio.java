public class Jio implements SIM {

    private double balance;

    @Override
    public void recharge(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid amount");
            return;
        }
        balance = balance + amt;   // ONLY amount
        System.out.println("Jio SIM is recharged");
        currentBalance();
    }

    @Override
    public void currentBalance() {
        System.out.println("Jio sim current  balance: " + balance);
    }

    @Override
    public String call(Long mn) {
        return "Jio: The number you are dialing is switched off.";
    }

    @Override
    public String sms(Long mn, String msg) {
        return "Jio: your message sent successfully";
    }
}
