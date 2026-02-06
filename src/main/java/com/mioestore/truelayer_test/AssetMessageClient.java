package com.mioestore.truelayer_test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.mioestore.truelayer_test.integration.*;
import com.mioestore.truelayer_test.TokenClient;

@Component
public class AssetMessageClient {
	
	
	private static final TestRepository assetRepository = null;

    private final static RestTemplate rest = new RestTemplate();
    private static TokenClient tokenClient = new TokenClient();

    public AssetMessageClient(TokenClient tokenClient) {
        AssetMessageClient.tokenClient = tokenClient;
    }

    public static  void sendHoldings() {

        String token = tokenClient.fetchToken();
    	// if suing MSAL
      //  String token = null;
	//	try {
	//		token = MSALTokenClient.getToken();
	//	} catch (ExecutionException e) {
	//		e.printStackTrace();
	//	} catch (InterruptedException e) {
	//		e.printStackTrace();
	//	}

        //this is manual - can feed this by custodian mapping the  DB values into xml format below)
        
       // List<Holdings> assets1 = assetRepository.findAll(); need to comment as no DB
//        List<Holdings> assets = new ArrayList<>();
//        assets.add(new Holdings()); // as there is no DB
//        StringBuilder xmlBuilder = new StringBuilder();
//        xmlBuilder.append("<Holdings>");
//        for (Holdings asset : assets) {
//            xmlBuilder.append("<Asset>")
//                      .append("<AssetId>").append(asset.getAssetId()).append("</AssetId>")
//                      .append("<AssetType>").append(asset.getAssetType()).append("</AssetType>")
//                      .append("<Quantity>").append(asset.getQuantity()).append("</Quantity>")
//                      .append("<Value>").append(asset.getValue()).append("</Value>")
//                      .append("</Asset>");
//        }
//        xmlBuilder.append("</Holdings>");
//
//        String xmlPayloadMapper = xmlBuilder.toString();
        
        
        
        String xmlPayload =
                "<Message>" +
                    "<Header>" +
                        "<ReceiverId>XYZ</ReceiverId>" +
                    "</Header>" +
                    "<Holdings>" +
                        "<Asset>" +
                            "<AssetId>AST-1001</AssetId>" +
                            "<AssetType>Bond</AssetType>" +
                            "<Quantity>150</Quantity>" +
                            "<Value>12000</Value>" +
                        "</Asset>" +
                        "<Asset>" +
                            "<AssetId>AST-2002</AssetId>" +
                            "<AssetType>Bond</AssetType>" +
                            "<Quantity>250</Quantity>" +
                            "<Value>34000</Value>" +
                        "</Asset>" +
                        "<Asset>" +
                            "<AssetId>AST-3003</AssetId>" +
                            "<AssetType>Bond</AssetType>" +
                            "<Quantity>500</Quantity>" +
                            "<Value>87500</Value>" +
                        "</Asset>" +
                    "</Holdings>" +
                "</Message>";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_XML);
        headers.setBearerAuth(token);

        HttpEntity<String> entity = new HttpEntity<>(xmlPayload, headers);
        
        System.out.println("Headers: " + headers);
        System.out.println("xmlPayload: " + xmlPayload);

        try {
            // 4️⃣ Send POST request
            ResponseEntity<Void> response = rest.postForEntity(
                    "http://localhost:8082/api/messages",
                    entity,
                    Void.class
            );

            System.out.println("Sent holdings – Response status: " + response.getStatusCode());

        } catch (org.springframework.web.client.HttpClientErrorException e) {
            // Print detailed error for debugging
            System.err.println("HTTP Error: " + e.getStatusCode());
            System.err.println("Response body: " + e.getResponseBodyAsString());
        }
    }
}
    