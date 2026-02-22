
public interface SIM {
	void recharge (double amt);
	void currentBalance();
	String call (Long mn);
	String sms (Long nm,String msg);


}


