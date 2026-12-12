package Modules;
import ReusedResources.*;
import utils.propertyUtilsJson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Properties;
import org.testng.annotations.*;

public class Carts {
	public static Properties data;
	@Test 
	public static void getAllCarts() {
		reusedMethods.get(Route.CART);
	}
	
	@Test
	public static void getSingleCart() {
		reusedMethods.get(Route.CART+"/1");
	}
	
	@Test
	public static void getCartUser() {
		reusedMethods.get(Route.CART+Route.USER+"/1");
	}
	
	@Test 
	public static void limitAndSkip() {
		HashMap <String, Object>params = new HashMap<String, Object>();
		params.put("limit", 2);
		params.put("skip", 10);
		params.put("select", "total");
		reusedMethods.getParam(Route.CART,params);
	}
	
	@Test
	public static void sortCart() {
		HashMap <String, Object>params = new HashMap<String, Object>();
		params.put("sortBy","total");
		params.put("order", "desc");
		reusedMethods.getParam(Route.CART,params);
	}
	
	@Test 
	public static void addCart() {

	    String data = propertyUtilsJson.jsonLoader(
	        "src/main/resources/AddCartProduct.json"
	    );

	    reusedMethods.post(Route.CART + "/add", data);
	}
	
	@Test
	public static void updateCart() {

	    HashMap<String, Object> mainJson = new HashMap<>();
	    HashMap<String, Integer> nestedJson = new HashMap<>();

	    nestedJson.put("id", 1);
	    nestedJson.put("quantity", 1);

	    ArrayList<HashMap<String, Integer>> products = new ArrayList<>();
	    products.add(nestedJson);
	    mainJson.put("merge", true);
	    mainJson.put("products", products);

	    reusedMethods.put(Route.CART + "/1", mainJson);
	}
	
	@Test 
	public static void deleteCart() {
		reusedMethods.delete(Route.CART+"/1");
	}
	
}
