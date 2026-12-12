package ReusedResources;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class reusedMethods {
	
	public static Response get(String path) {
		return given(SpecBuilder.getRequest())
			.when()
				.get(path)
			.then()
				.spec(SpecBuilder.getResponse())
				.extract()
				.response();
	}
	
	public static Response getParam(String path, HashMap params) {
		return given(SpecBuilder.getRequest())
				.queryParams(params)
			.when()
				.get(path)
			.then()
				.spec(SpecBuilder.getResponse())
				.extract()
				.response();
	}
	
	public static Response postAccount(HashMap<String, String> formParams) {
		Response response = given()
				.baseUri("https://dummyjson.com")
				.contentType(ContentType.JSON)
				.body(formParams)
			.when()
				.post("/auth/refresh")
			.then()
				//.spec(SpecBuilder.getResponse())
				.extract()
				.response();
		
		return response;
	}
	
	public static Response post(String path, Object payload) {
		return given(SpecBuilder.getRequest())
				.body(payload)
				.when()
					.post(path)
				.then()
					.spec(SpecBuilder.getResponse())
					.extract().response();
	}
	
	public static Response put(String path, Object payload) {
		return given(SpecBuilder.getRequest())
				.body(payload)
				.when()
					.put(path)
				.then()
					.spec(SpecBuilder.getResponse())
					.extract().response();
	}
	
	public static Response delete(String path) {
		return given(SpecBuilder.getRequest())
			.when()
				.delete(path)
			.then()
				.spec(SpecBuilder.getResponse())
				.extract()
				.response();
	}
}
