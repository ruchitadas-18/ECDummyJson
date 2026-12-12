package Modules;

import java.util.HashMap;  

import org.testng.annotations.Test;  
import ReusedResources.Route;
import ReusedResources.productPayload;
import ReusedResources.reusedMethods;

public class Products {
	@Test
	public static void getSingleProduct() {
		 reusedMethods.get(Route.PRODUCT+"/194");
	}
	
	@Test
	public static void getAllProduct() {
		System.out.println("---------Display All Products ----------");
		reusedMethods.get(Route.PRODUCT);
	}
	
	@Test 
	public static void searchProduct() {
		System.out.println("---------Search Products ----------");
		reusedMethods.get(Route.PRODUCT+"/search?q=phone");
	}
	
	@Test
	public static void limitSkipProduct() {
		reusedMethods.get(Route.PRODUCT+"?limit=11&skip=20&select=title,category, price");
	}
	
	@Test 
	public static void sortProduct() {
		reusedMethods.get(Route.PRODUCT+"?sortBy=title&order=asc");
	}
	
	@Test 
	public static void addNewProduct() {
		System.out.println("---------Add New Products ----------");
		productPayload payload = new productPayload("Samsung");
		reusedMethods.post(Route.PRODUCT+"/add",payload);
	}
	
	@Test
	public static void updateNewProduct() {
		HashMap<String, Object> payload = new HashMap<>();
		payload.put("title", "Samsung Galaxy");
		reusedMethods.put(Route.PRODUCT+"/194",payload);
	}
	
	@Test
	public static void deleteNewProduct() {
		reusedMethods.delete(Route.PRODUCT+"/194");
	}
	
}
