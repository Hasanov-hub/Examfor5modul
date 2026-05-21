package task4;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Task4 {
    static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {

        HttpClient httpClient= HttpClient.newBuilder().build();
        HttpRequest httpRequest=HttpRequest.newBuilder()
                .uri(new URI("https://cbu.uz/uz/arkhiv-kursov-valyut/json/"))
                .GET()
                .build();

        HttpResponse<String> send = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        System.out.println(send.statusCode());
        String body = send.body();

        JSONArray jsonArray=new JSONArray(body);
        for (int i = 0; i <jsonArray.length() ; i++) {

            JSONObject jsonObject1 = jsonArray.getJSONObject(i);
            System.out.println("=================================");
            System.out.println(jsonObject1.getString("CcyNm_UZC"));
            System.out.println(jsonObject1.getString("Rate"));
            System.out.println(jsonObject1.getString("Date"));
            System.out.println("=================================");
        }

    }
}
