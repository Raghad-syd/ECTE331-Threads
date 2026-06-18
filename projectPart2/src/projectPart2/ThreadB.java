package projectPart2;

public class ThreadB extends Thread{
	//Shared data object between threads A & B
	private Data shared; 
	
	//Constructor: Initializes shared data reference
	public ThreadB(Data shared) {
		this.shared = shared;
		}
	@Override
	public void run() {
		//Acquired the lock
		synchronized(shared.lock) {
			//Compute B1 and print result
			shared.B1 = SumUtility.sum(250);
			System.out.println("B1 = " + shared.B1);
			
			//Wait until ThreadA completes A1
			while(!shared.A1Done) {
				try {
					shared.lock.wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			//Compute B2 using A1's result
			shared.B2 = shared.A1 + SumUtility.sum(200);
			System.out.println("B2 =  " + shared.B2);
			
			//Notify waiting thread that A2 is completed
			shared.B2Done = true;
			shared.lock.notify();
			
			//Wait until ThreadA completes A2
			while(!shared.A2Done) {
				try {
					shared.lock.wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			//Compute B3 using A2's result
			shared.B3 = shared.A2 + SumUtility.sum(400);
			System.out.println("B3 =  " + shared.B3);
			
			//Notify waiting thread that B3 is completed
			shared.B3Done = true;
			shared.lock.notify();
		}
	}
	

}
