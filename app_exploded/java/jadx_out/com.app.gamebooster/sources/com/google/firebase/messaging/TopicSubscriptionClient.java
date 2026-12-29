package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
class TopicSubscriptionClient {
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final long RPC_TIMEOUT_SEC = 30;
    private final FirebaseApp firebaseApp;
    private final FirebaseInstallationsApi firebaseInstallationsApi;
    private final FirebaseMessaging firebaseMessaging;

    public TopicSubscriptionClient(FirebaseApp firebaseApp, FirebaseMessaging firebaseMessaging, FirebaseInstallationsApi firebaseInstallationsApi) {
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.firebaseApp = firebaseApp;
        this.firebaseMessaging = firebaseMessaging;
    }

    private static <T> T awaitTask(Task<T> task) throws IOException {
        try {
            return (T) Tasks.await(task, RPC_TIMEOUT_SEC, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e) {
            throw new IOException(ERROR_SERVICE_NOT_AVAILABLE, e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    public static boolean isDebugLogEnabled() {
        return Log.isLoggable(Constants.TAG, 3);
    }

    private void performTopicOperation(String str, String str2, String str3, String str4) throws IOException {
        if (str2 == null || str3 == null) {
            throw new IOException("FIS auth token or FIS ID is empty");
        }
        String projectId = this.firebaseApp.getOptions().getProjectId();
        String apiKey = this.firebaseApp.getOptions().getApiKey();
        if (projectId == null) {
            throw new IOException("Project ID or API Key is missing");
        }
        URL url = new URL(GD0.m2530l(str, ":", AbstractC13186t92.m34593k("https://fcmregistrations.googleapis.com/v1/projects/", projectId, "/registrations/", str3, "/topicSubscriptions/"), str4));
        if (isDebugLogEnabled()) {
            StringBuilder m34593k = AbstractC13186t92.m34593k("Topic ", str4, " for: ", str, " with url: ");
            m34593k.append(url);
            Log.d(Constants.TAG, m34593k.toString());
        }
        HttpURLConnection createConnection = createConnection(url);
        createConnection.setRequestMethod("POST");
        createConnection.setRequestProperty("x-goog-api-key", apiKey);
        createConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
        createConnection.setDoOutput(false);
        try {
            try {
                int responseCode = createConnection.getResponseCode();
                createConnection.disconnect();
                if (responseCode >= 200 && responseCode < 300) {
                    if (isDebugLogEnabled()) {
                        Log.d(Constants.TAG, AbstractC0804Lz.m4594k("Topic ", str4, " for: ", str, " succeeded."));
                        return;
                    }
                    return;
                }
                if (responseCode == 404 || responseCode == 403) {
                    if (isDebugLogEnabled()) {
                        StringBuilder m4597n = AbstractC0804Lz.m4597n("Topic ", str4, " failed: ");
                        m4597n.append(createConnection.getResponseMessage());
                        Log.d(Constants.TAG, m4597n.toString());
                    }
                    StringBuilder m4597n2 = AbstractC0804Lz.m4597n("Topic ", str4, " failed: ");
                    m4597n2.append(createConnection.getResponseMessage());
                    throw new IOException(m4597n2.toString());
                }
                if (responseCode >= 500) {
                    throw new IOException(ERROR_INTERNAL_SERVER_ERROR);
                }
                throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
            } catch (IOException e) {
                throw new IOException(ERROR_SERVICE_NOT_AVAILABLE, e);
            }
        } catch (Throwable th) {
            createConnection.disconnect();
            throw th;
        }
    }

    public HttpURLConnection createConnection(URL url) throws IOException {
        return (HttpURLConnection) url.openConnection();
    }

    public void subscribe(String str) throws IOException {
        String token = ((InstallationTokenResult) awaitTask(this.firebaseInstallationsApi.getToken(false))).getToken();
        this.firebaseMessaging.blockingRegister(false);
        performTopicOperation(str, token, (String) awaitTask(this.firebaseInstallationsApi.getId()), "subscribe");
    }

    public void unsubscribe(String str) throws IOException {
        String token = ((InstallationTokenResult) awaitTask(this.firebaseInstallationsApi.getToken(false))).getToken();
        this.firebaseMessaging.blockingRegister(false);
        performTopicOperation(str, token, (String) awaitTask(this.firebaseInstallationsApi.getId()), "unsubscribe");
    }
}
