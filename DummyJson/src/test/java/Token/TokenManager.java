package Token;
import java.time.Instant;
import ReusedResources.reusedMethods;
import java.util.HashMap;

import ReusedResources.SpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.configLoader;

import static io.restassured.RestAssured.*;

public class TokenManager {
	private static String access_token;
	private static Instant expiry_time = 
			expiry_time = Instant.now().plusSeconds((1440*60)-300);;
	public static String verifyTokenexpiry() {
		try {
			if(access_token == null || Instant.now().isAfter(expiry_time)) {
				System.out.println("Token expired or unavailable. Renewing token...");
				Response response = renewToken();
				access_token = response.path("accessToken");
			}else {
				System.out.println("Token is good to use..");
			}
			
		}catch (Exception e) {
		    throw new RuntimeException("ABORT !! Failed to get token", e);
		}
		return access_token;
	}
	
	

public static Response renewToken() {

    HashMap<String, String> formParams = new HashMap<>();

    String refreshToken =
        configLoader.getInstance().getRefreshToken();

    System.out.println("Refresh token available: " +
        (refreshToken != null && !refreshToken.isBlank()));

    formParams.put("refreshToken", refreshToken);
    formParams.put("expiresInMins", "1440");

    Response response = reusedMethods.postAccount(formParams);

    // Print response BEFORE checking status
    System.out.println("Renew Token Status: " +
        response.getStatusCode());

    //System.out.println("Renew Token Response: " +  response.asPrettyString());

    if (response.statusCode() != 200) {
        throw new RuntimeException(
            "Renew Token Failed. Status: " + response.statusCode()
        );
    }

    return response;
}

}
