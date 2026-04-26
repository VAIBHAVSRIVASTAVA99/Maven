package pgm1;
import org.testng.Assert;
import org.testng.annotations.Test;
public class ResultTest {
	@Test
	public void testPass() {
		Assert.assertEquals(program1.display(55),"Pass");
		
	}
	@Test
	public void testFail() {
		Assert.assertEquals(program1.display(10),"Fail");
		
	}
	@Test
	public void testInvalid() {
		Assert.assertEquals(program1.display(-22),"Invalid");
		
	}
	
}
