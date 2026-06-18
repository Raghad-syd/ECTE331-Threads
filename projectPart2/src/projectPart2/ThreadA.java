package projectPart2;

public class ThreadA extends Thread{
	//Shared data object between threads A & B
	private Data shared; 
	
	//Constructor: Initializes shared data reference  
	public ThreadA(Data shared) {
		this.shared = shared;
		}
	
	@Override
	public void run() {
		//Acquire the lock
		synchronized(shared.lock) {
			
			//Compute A1 and print the result
			shared.A1 = SumUtility.sum(500);
			System.out.println("A1 = " + shared.A1);
			
			//Notify waiting thread that A1 is completed
			shared.A1Done = true;
			shared.lock.notify();
			
			//Wait until ThreadB completes B2 
			while(!shared.B2Done) {
				try {
					shared.lock.wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			//Compute A2 using B2's result 
			shared.A2 = shared.B2 + SumUtility.sum(300);
			System.out.println("A2 =  " + shared.A2);
			//Notify waiting thread that A2	is completed
			shared.A2Done = true;
			shared.lock.notify();
			
			//Wait until ThreadB completes B3
			while(!shared.B3Done) {
				try {
					shared.lock.wait();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			
			//Computer A3 using B3's result
			shared.A3 = shared.B3 + SumUtility.sum(400);
			System.out.println("A3 =  " + shared.A3);
		}
	}

}
