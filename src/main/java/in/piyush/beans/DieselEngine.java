package in.piyush.beans;

public class DieselEngine implements IEngine {

	
	public DieselEngine()
	{
		System.out.println("DieselEngine:constructor");
	}
	@Override
	public int start() {
		System.out.println("DieselEng started..");
		return 1;
	}
}
