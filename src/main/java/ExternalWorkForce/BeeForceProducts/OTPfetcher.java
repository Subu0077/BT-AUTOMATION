package ExternalWorkForce.BeeForceProducts;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.chrome.ChromeDriver;

public class OTPfetcher {
	
	private static final String OTP_API_URL = "https://yourcompany.com/api/test/otp?type=%s&phone=%s";

    public static String fetchOTP(String type, String phone) {
        String otp = null;
        try {
            String urlStr = String.format(OTP_API_URL, type, phone);
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while((line = in.readLine()) != null){
                response.append(line);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());
            otp = json.getString("otp");  // adjust field based on API response
        } catch (Exception e) {
            e.printStackTrace();
        }
        return otp;
    }
    
}

