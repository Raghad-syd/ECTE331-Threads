package projectPart2;

public class Main {

	public static void main(String[] args) {
		//Run the program for a number of iterations 
		for (int i = 1; i < 10; i++) {
			
			//Create shared object
			Data shared = new Data();
			
			//Create Threads A&B
			ThreadA A = new ThreadA(shared);
			ThreadB B = new ThreadB(shared);
			
			//Start Both threads
			A.start();
			B.start();
			
			try {
				//Wait until a thread finishes execution
				A.join();
				B.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			
		}

	}

}
