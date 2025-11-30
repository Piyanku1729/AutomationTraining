package pck;

public class ChildOverride extends BaseOverride {
	
	@Override

	public void verifyTitle() {
		System.out.println("Verifying Dashbaord page title");
	}
}
