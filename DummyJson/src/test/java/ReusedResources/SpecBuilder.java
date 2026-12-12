package ReusedResources;
import Token.TokenManager;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestLogSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilder {
	
	public static  RequestSpecification getRequest() {
		return new RequestSpecBuilder()
				.setBaseUri("https://dummyjson.com")
				//.setBasePath("/v1")
				.addHeader("Authorization","Bearer "+ TokenManager.verifyTokenexpiry())
				.setContentType(ContentType.JSON)
				.log(LogDetail.ALL).build();
		
	}
	
	public static ResponseSpecification getResponse() {

		return new ResponseSpecBuilder()
				.expectContentType(ContentType.JSON)
				.log(LogDetail.ALL).build();
	}
}
