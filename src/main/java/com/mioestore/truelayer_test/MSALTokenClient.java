package com.mioestore.truelayer_test;


import com.microsoft.aad.msal4j.*;

import java.net.MalformedURLException;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutionException;

public class MSALTokenClient {

    private static final String CLIENT_ID = "your-client-id";
    private static final String CLIENT_SECRET = "your-client-secret";
    private static final String AUTHORITY = "https://login.microsoftonline.com/your-tenant-id/";
    private static final Set<String> SCOPE = Collections.singleton("core-app-id/.default");

    public static String getToken() throws ExecutionException, InterruptedException {
        IClientCredential credential = ClientCredentialFactory.createFromSecret(CLIENT_SECRET);

        ConfidentialClientApplication app = null;
		try {
			app = ConfidentialClientApplication.builder(CLIENT_ID, credential)
			        .authority(AUTHORITY)
			        .build();
		} catch (MalformedURLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        ClientCredentialParameters params = ClientCredentialParameters.builder(SCOPE).build();

        IAuthenticationResult result = app.acquireToken(params).get();

        return result.accessToken();
    }
}
