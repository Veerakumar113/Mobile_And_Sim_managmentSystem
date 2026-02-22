
import java.util.Scanner;

public class MobileScreen {
	public static void main(String[] args) {
		Mobile iphone = new Mobile ();
		Scanner scn = new Scanner(System.in);
		try {
			System.out.print("Insert SIM: ");
			iphone.insertSIM(scn.next());
			System.out.println("SIM is Sucessfully activated");
			loop: while(true) {
				System.out.println("\n choose one option");
				System.out.println("Type 1 to recharge");
				System.out.println("Type 2 to currentbalance");
				System.out.println("Tyep 3 to make call");
				System.out.println("Type 4 to send sms");
				System.out.println("Type 5 to exit");
				System.out.println("\n Enter option");
				int option = scn.nextInt();
				scn.nextLine();
				switch(option) {
				case 1: // recharge
				    System.out.print("Enter mobile number: ");
				    long rmn = scn.nextLong();
				    scn.nextLine();   // clear buffer

				    System.out.print("Enter recharge amount: ");
				    double amt = scn.nextDouble();
				    scn.nextLine();   // clear buffer

				    // 🔴 THIS LINE MUST USE amt, NOT rmn
				    iphone.recharge(amt);

				    break;


				case 2: // current balance
					System.out.print("Enter mobile number: ");
					    long nm = scn.nextLong();
					    scn.nextLine();
					iphone.currentBalance();
					break;
				case 3: //make call
					System.out.println("Enter mobile number: ");
					String response = iphone.call(scn.nextLong()); scn.nextLine();
					System.out.println(response);
					break;
				case 4: // send sms
					System.out.println("Enter mobile number: ");
					Long mn = scn.nextLong(); scn.hasNextLine();
					System.out.println("\n Type message: ");
					String msg= scn.nextLine();
					response=iphone.sms(mn, msg);
					
					System.out.println(response);
					break;
				case 5:  // exit
					System.out.println("Thank you");
					break loop;
					default :
						System.out.println("Choose valid option");
				}
			}
		}catch (Exception e) {
			System.out.println(e.getMessage());
					
					
				
				}

			}
		}




