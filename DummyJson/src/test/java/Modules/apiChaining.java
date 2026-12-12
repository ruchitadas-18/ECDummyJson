package Modules;
import org.testng.annotations.Test;

public class apiChaining {
	
	@Test
	public void addProduct() {
	    Products.getAllProduct();
	    Products.addNewProduct();
	    Products.searchProduct();
	}
	
	
}
