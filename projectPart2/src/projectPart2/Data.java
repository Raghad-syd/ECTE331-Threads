package projectPart2;

public class Data {
	//Thread A Data
	public int A1;
	public int A2;
    public int A3;
    
    //Thread B Data
    public int B1;
    public int B2;
    public int B3;
    
    //Boolean flags to notify that the thread is done
    boolean A1Done = false;
    boolean A2Done = false;
    boolean B2Done = false;
    boolean B3Done = false;
    
    //Shared Lock
    public final Object lock = new Object();


}
