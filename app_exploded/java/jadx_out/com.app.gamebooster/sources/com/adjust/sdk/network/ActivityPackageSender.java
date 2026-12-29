package com.adjust.sdk.network;

import android.content.Context;
import android.net.Uri;
import com.adjust.sdk.ActivityKind;
import com.adjust.sdk.ActivityPackage;
import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.AdjustSigner;
import com.adjust.sdk.Constants;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.PackageBuilder;
import com.adjust.sdk.ResponseData;
import com.adjust.sdk.SharedPreferencesManager;
import com.adjust.sdk.TrackingState;
import com.adjust.sdk.Util;
import com.adjust.sdk.network.IActivityPackageSender;
import com.adjust.sdk.network.UtilNetworking;
import com.adjust.sdk.scheduler.SingleThreadCachedScheduler;
import com.adjust.sdk.scheduler.ThreadExecutor;
import com.ironsource.C3335Cc;
import com.ironsource.C3597R5;
import com.ironsource.C5126m4;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ActivityPackageSender implements IActivityPackageSender {
    private String basePath;
    private String clientSdk;
    private int connectionTimeout;
    private Context context;
    private String gdprPath;
    private String purchaseVerificationPath;
    private String subscriptionPath;
    private UrlStrategy urlStrategy;
    private ILogger logger = AdjustFactory.getLogger();
    private ThreadExecutor executor = new SingleThreadCachedScheduler("ActivityPackageSender");
    private UtilNetworking.IHttpsURLConnectionProvider httpsURLConnectionProvider = AdjustFactory.getHttpsURLConnectionProvider();
    private UtilNetworking.IConnectionOptions connectionOptions = AdjustFactory.getConnectionOptions();

    public ActivityPackageSender(List<String> list, boolean z, String str, String str2, String str3, String str4, String str5, int i, Context context) {
        this.basePath = str;
        this.gdprPath = str2;
        this.subscriptionPath = str3;
        this.purchaseVerificationPath = str4;
        this.clientSdk = str5;
        this.connectionTimeout = i;
        this.context = context;
        this.urlStrategy = new UrlStrategy(AdjustFactory.getBaseUrl(), AdjustFactory.getGdprUrl(), AdjustFactory.getSubscriptionUrl(), AdjustFactory.getPurchaseVerificationUrl(), list, z);
    }

    private DataOutputStream configConnectionForGET(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.setRequestMethod(C3335Cc.f28222a);
        return null;
    }

    private DataOutputStream configConnectionForPOST(HttpsURLConnection httpsURLConnection, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setDoOutput(true);
        String generatePOSTBodyString = generatePOSTBodyString(map, map2, map3);
        if (generatePOSTBodyString == null) {
            return null;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection.getOutputStream());
        dataOutputStream.writeBytes(generatePOSTBodyString);
        return dataOutputStream;
    }

    private String errorMessage(Throwable th, String str, ActivityPackage activityPackage) {
        return Util.formatString("%s. (%s)", activityPackage.getFailureMessage(), Util.getReasonString(str, th));
    }

    private static String extractAuthorizationHeader(Map<String, String> map) {
        return map.remove("authorization");
    }

    private static String extractTargetUrl(Map<String, String> map, ActivityKind activityKind, UrlStrategy urlStrategy) {
        String remove = map.remove(C3597R5.f29696r);
        return remove != null ? remove : urlStrategy.targetUrlByActivityKind(activityKind);
    }

    private String generatePOSTBodyString(Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        StringBuilder sb = new StringBuilder();
        if (map3 == null || map3.isEmpty()) {
            if (map != null && !map.isEmpty()) {
                injectParametersToPOSTStringBuilder(map, sb);
            }
            if (map2 != null && !map2.isEmpty()) {
                injectParametersToPOSTStringBuilder(map2, sb);
            }
        } else {
            injectParametersToPOSTStringBuilder(map3, sb);
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == '&') {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private String generateUrlStringForGET(ActivityKind activityKind, String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        URL url = new URL(urlWithExtraPathByActivityKind(activityKind, extractTargetUrl(map3, activityKind, this.urlStrategy)));
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(url.getProtocol());
        builder.encodedAuthority(url.getAuthority());
        builder.path(url.getPath());
        builder.appendPath(str);
        this.logger.debug("Making request to url: %s", builder.toString());
        if (map3 == null || map3.isEmpty()) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    builder.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            if (map2 != null) {
                for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                    builder.appendQueryParameter(entry2.getKey(), entry2.getValue());
                }
            }
        } else {
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                builder.appendQueryParameter(entry3.getKey(), entry3.getValue());
            }
        }
        return builder.build().toString();
    }

    private String generateUrlStringForPOST(ActivityKind activityKind, String str, Map<String, String> map) {
        String formatString = Util.formatString("%s%s", urlWithExtraPathByActivityKind(activityKind, extractTargetUrl(map, activityKind, this.urlStrategy)), str);
        this.logger.debug("Making request to url : %s", formatString);
        return formatString;
    }

    private void injectParametersToPOSTStringBuilder(Map<String, String> map, StringBuilder sb) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String encode = URLEncoder.encode(entry.getKey(), Constants.ENCODING);
            String value = entry.getValue();
            AbstractC8323vk.m35210u(sb, encode, "=", value != null ? URLEncoder.encode(value, Constants.ENCODING) : "", C5126m4.j.f36035c);
        }
    }

    private void localError(Throwable th, String str, ResponseData responseData, int i) {
        String errorMessage = errorMessage(th, str, responseData.activityPackage);
        this.logger.error(errorMessage, new Object[0]);
        responseData.message = errorMessage;
        responseData.willRetry = false;
        responseData.activityPackage.addError(i);
    }

    private void parseResponse(ResponseData responseData, String str) {
        JSONObject jSONObject;
        if (str.length() == 0) {
            this.logger.error("Empty response string", new Object[0]);
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            this.logger.error(errorMessage(e, "Failed to parse JSON response", responseData.activityPackage), new Object[0]);
            jSONObject = null;
        }
        if (jSONObject == null) {
            return;
        }
        responseData.jsonResponse = jSONObject;
        responseData.message = UtilNetworking.extractJsonString(jSONObject, "message");
        responseData.adid = UtilNetworking.extractJsonString(jSONObject, "adid");
        responseData.timestamp = UtilNetworking.extractJsonString(jSONObject, "timestamp");
        String extractJsonString = UtilNetworking.extractJsonString(jSONObject, "tracking_state");
        if (extractJsonString != null && extractJsonString.equals("opted_out")) {
            responseData.trackingState = TrackingState.OPTED_OUT;
        }
        responseData.askIn = UtilNetworking.extractJsonLong(jSONObject, "ask_in");
        responseData.retryIn = UtilNetworking.extractJsonLong(jSONObject, "retry_in");
        responseData.continueIn = UtilNetworking.extractJsonLong(jSONObject, "continue_in");
        responseData.attribution = Util.attributionFromJson(jSONObject.optJSONObject("attribution"), Util.getSdkPrefixPlatform(this.clientSdk));
        responseData.resolvedDeeplink = UtilNetworking.extractJsonString(jSONObject, "resolved_click_url");
        responseData.controlParams = jSONObject.optJSONObject("control_params");
    }

    private void remoteError(Throwable th, String str, ResponseData responseData, Integer num) {
        String m4595l = AbstractC0804Lz.m4595l(errorMessage(th, str, responseData.activityPackage), " Will retry later", new StringBuilder());
        this.logger.error(m4595l, new Object[0]);
        responseData.message = m4595l;
        responseData.willRetry = true;
        responseData.activityPackage.addError(num.intValue());
    }

    private boolean shouldRetryToSendWithUrlStrategy(ResponseData responseData) {
        if (responseData.jsonResponse != null) {
            this.logger.debug("Will not retry with current url strategy, already got a valid json response", new Object[0]);
            this.urlStrategy.resetAfterSuccess();
            return false;
        }
        boolean shouldRetryAfterFailure = this.urlStrategy.shouldRetryAfterFailure(responseData.activityKind);
        ILogger iLogger = this.logger;
        if (shouldRetryAfterFailure) {
            iLogger.error("Failed with current url strategy, but it will retry with new", new Object[0]);
            return true;
        }
        iLogger.error("Failed with current url strategy and it will not retry", new Object[0]);
        return false;
    }

    private Map<String, String> signParameters(ActivityPackage activityPackage, Map<String, String> map) {
        HashMap hashMap = new HashMap(activityPackage.getParameters());
        if (map != null) {
            hashMap.putAll(map);
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put("client_sdk", activityPackage.getClientSdk());
        hashMap2.put("activity_kind", activityPackage.getActivityKind().toString());
        hashMap2.put(C3597R5.f29696r, this.urlStrategy.targetUrlByActivityKind(activityPackage.getActivityKind()));
        JSONObject controlParamsJson = SharedPreferencesManager.getDefaultInstance(this.context).getControlParamsJson();
        if (controlParamsJson != null) {
            Iterator<String> keys = controlParamsJson.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    if (controlParamsJson.get(next) instanceof String) {
                        hashMap2.put(next, (String) controlParamsJson.get(next));
                    }
                } catch (JSONException unused) {
                    this.logger.error("JSONException while iterating control params", new Object[0]);
                }
            }
        }
        return AdjustSigner.sign(hashMap, hashMap2, this.context, this.logger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void tryToGetResponse(ResponseData responseData) {
        ActivityPackageSender activityPackageSender;
        String extractAuthorizationHeader;
        boolean z;
        boolean z2;
        ActivityPackage activityPackage;
        ActivityPackageSender activityPackageSender2;
        String generateUrlStringForPOST;
        String str = "Flushing and closing connection output stream";
        DataOutputStream dataOutputStream = null;
        try {
            try {
                extractAuthorizationHeader = extractAuthorizationHeader(responseData.signedParameters);
                this.logger.verbose("authorizationHeader: %s", extractAuthorizationHeader);
                z = true;
                z2 = responseData.activityPackage.getActivityKind() == ActivityKind.ATTRIBUTION;
                activityPackage = responseData.activityPackage;
            } finally {
            }
        } catch (UnsupportedEncodingException e) {
            e = e;
            activityPackageSender = this;
        } catch (MalformedURLException e2) {
            e = e2;
            activityPackageSender = this;
        } catch (ProtocolException e3) {
            e = e3;
            activityPackageSender = this;
        } catch (SocketTimeoutException e4) {
            e = e4;
            activityPackageSender = this;
        } catch (SSLHandshakeException e5) {
            e = e5;
            activityPackageSender = this;
        } catch (IOException e6) {
            e = e6;
            activityPackageSender = this;
        } catch (Throwable th) {
            th = th;
            activityPackageSender = this;
        }
        try {
            if (z2) {
                activityPackageSender2 = this;
                generateUrlStringForPOST = activityPackageSender2.generateUrlStringForGET(activityPackage.getActivityKind(), responseData.activityPackage.getPath(), responseData.activityPackage.getParameters(), responseData.sendingParameters, responseData.signedParameters);
            } else {
                activityPackageSender2 = this;
                generateUrlStringForPOST = generateUrlStringForPOST(activityPackage.getActivityKind(), responseData.activityPackage.getPath(), responseData.signedParameters);
            }
            HttpsURLConnection generateHttpsURLConnection = activityPackageSender2.httpsURLConnectionProvider.generateHttpsURLConnection(new URL(generateUrlStringForPOST));
            activityPackageSender2.connectionOptions.applyConnectionOptions(generateHttpsURLConnection, activityPackageSender2.clientSdk, activityPackageSender2.connectionTimeout);
            if (extractAuthorizationHeader != null) {
                generateHttpsURLConnection.setRequestProperty("Authorization", extractAuthorizationHeader);
            }
            DataOutputStream configConnectionForGET = z2 ? configConnectionForGET(generateHttpsURLConnection) : configConnectionForPOST(generateHttpsURLConnection, responseData.activityPackage.getParameters(), responseData.sendingParameters, responseData.signedParameters);
            Integer readConnectionResponse = readConnectionResponse(generateHttpsURLConnection, responseData);
            responseData.success = responseData.jsonResponse != null && responseData.retryIn == null && readConnectionResponse != null && readConnectionResponse.intValue() == 200;
            JSONObject jSONObject = responseData.jsonResponse;
            if (jSONObject != null && responseData.retryIn == null) {
                z = false;
            }
            responseData.willRetry = z;
            if (jSONObject == null) {
                responseData.activityPackage.addError(1000);
            } else if (responseData.retryIn != null) {
                responseData.activityPackage.addError(1001);
            }
            if (configConnectionForGET != null) {
                try {
                    configConnectionForGET.flush();
                    configConnectionForGET.close();
                } catch (IOException e7) {
                    activityPackageSender2.logger.error(errorMessage(e7, "Flushing and closing connection output stream", responseData.activityPackage), new Object[0]);
                }
            }
        } catch (UnsupportedEncodingException e8) {
            e = e8;
            localError(e, "Failed to encode parameters", responseData, 1002);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e9) {
                    String errorMessage = errorMessage(e9, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr = new Object[0];
                    activityPackageSender.logger.error(errorMessage, objArr);
                    str = objArr;
                    responseData = errorMessage;
                }
            }
        } catch (MalformedURLException e10) {
            e = e10;
            localError(e, "Malformed URL", responseData, 1003);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e11) {
                    String errorMessage2 = errorMessage(e11, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr2 = new Object[0];
                    activityPackageSender.logger.error(errorMessage2, objArr2);
                    str = objArr2;
                    responseData = errorMessage2;
                }
            }
        } catch (ProtocolException e12) {
            e = e12;
            localError(e, "Protocol Error", responseData, 1004);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e13) {
                    String errorMessage3 = errorMessage(e13, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr3 = new Object[0];
                    activityPackageSender.logger.error(errorMessage3, objArr3);
                    str = objArr3;
                    responseData = errorMessage3;
                }
            }
        } catch (SocketTimeoutException e14) {
            e = e14;
            remoteError(e, "Request timed out", responseData, 1005);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e15) {
                    String errorMessage4 = errorMessage(e15, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr4 = new Object[0];
                    activityPackageSender.logger.error(errorMessage4, objArr4);
                    str = objArr4;
                    responseData = errorMessage4;
                }
            }
        } catch (SSLHandshakeException e16) {
            e = e16;
            remoteError(e, "Certificate failed", responseData, 1006);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e17) {
                    String errorMessage5 = errorMessage(e17, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr5 = new Object[0];
                    activityPackageSender.logger.error(errorMessage5, objArr5);
                    str = objArr5;
                    responseData = errorMessage5;
                }
            }
        } catch (IOException e18) {
            e = e18;
            remoteError(e, "Request failed", responseData, 1007);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e19) {
                    String errorMessage6 = errorMessage(e19, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr6 = new Object[0];
                    activityPackageSender.logger.error(errorMessage6, objArr6);
                    str = objArr6;
                    responseData = errorMessage6;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            localError(th, "Sending SDK package", responseData, ErrorCodes.THROWABLE);
            str = "Flushing and closing connection output stream";
            responseData = responseData;
            if (0 != 0) {
                try {
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    str = "Flushing and closing connection output stream";
                    responseData = responseData;
                } catch (IOException e20) {
                    String errorMessage7 = errorMessage(e20, "Flushing and closing connection output stream", responseData.activityPackage);
                    Object[] objArr7 = new Object[0];
                    activityPackageSender.logger.error(errorMessage7, objArr7);
                    str = objArr7;
                    responseData = errorMessage7;
                }
            }
        }
    }

    private Map<String, String> updateSendingParameters(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        PackageBuilder.addString(map, "sent_at", Util.dateFormatter.format(Long.valueOf(System.currentTimeMillis())));
        return map;
    }

    private String urlWithExtraPathByActivityKind(ActivityKind activityKind, String str) {
        if (activityKind == ActivityKind.GDPR) {
            if (this.gdprPath != null) {
                StringBuilder m35205p = AbstractC8323vk.m35205p(str);
                m35205p.append(this.gdprPath);
                return m35205p.toString();
            }
        } else if (activityKind == ActivityKind.SUBSCRIPTION) {
            if (this.subscriptionPath != null) {
                StringBuilder m35205p2 = AbstractC8323vk.m35205p(str);
                m35205p2.append(this.subscriptionPath);
                return m35205p2.toString();
            }
        } else if (activityKind == ActivityKind.PURCHASE_VERIFICATION) {
            if (this.purchaseVerificationPath != null) {
                StringBuilder m35205p3 = AbstractC8323vk.m35205p(str);
                m35205p3.append(this.purchaseVerificationPath);
                return m35205p3.toString();
            }
        } else if (this.basePath != null) {
            StringBuilder m35205p4 = AbstractC8323vk.m35205p(str);
            m35205p4.append(this.basePath);
            return m35205p4.toString();
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0047, code lost:
    
        if (r7 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Integer readConnectionResponse(javax.net.ssl.HttpsURLConnection r7, com.adjust.sdk.ResponseData r8) {
        /*
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r2 = 0
            r7.connect()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            int r3 = r7.getResponseCode()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r4 = 400(0x190, float:5.6E-43)
            if (r3 < r4) goto L20
            java.io.InputStream r3 = r7.getErrorStream()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            goto L24
        L1b:
            r8 = move-exception
            goto Lae
        L1e:
            r3 = move-exception
            goto L38
        L20:
            java.io.InputStream r3 = r7.getInputStream()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
        L24:
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
        L2e:
            java.lang.String r4 = r3.readLine()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            if (r4 == 0) goto L49
            r0.append(r4)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            goto L2e
        L38:
            java.lang.String r4 = "Connecting and reading response"
            com.adjust.sdk.ActivityPackage r5 = r8.activityPackage     // Catch: java.lang.Throwable -> L1b
            java.lang.String r3 = r6.errorMessage(r3, r4, r5)     // Catch: java.lang.Throwable -> L1b
            com.adjust.sdk.ILogger r4 = r6.logger     // Catch: java.lang.Throwable -> L1b
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L1b
            r4.error(r3, r5)     // Catch: java.lang.Throwable -> L1b
            if (r7 == 0) goto L4c
        L49:
            r7.disconnect()
        L4c:
            int r7 = r0.length()
            if (r7 != 0) goto L5c
            com.adjust.sdk.ILogger r7 = r6.logger
            java.lang.Object[] r8 = new java.lang.Object[r1]
            java.lang.String r0 = "Empty response string buffer"
            r7.error(r0, r8)
            return r2
        L5c:
            int r7 = r2.intValue()
            com.adjust.sdk.ILogger r3 = r6.logger
            r4 = 429(0x1ad, float:6.01E-43)
            if (r7 != r4) goto L6e
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r8 = "Too frequent requests to the endpoint (429)"
            r3.error(r8, r7)
            return r2
        L6e:
            java.lang.String r7 = r0.toString()
            java.lang.Object[] r0 = new java.lang.Object[]{r7}
            java.lang.String r1 = "Response string: %s"
            r3.debug(r1, r0)
            r6.parseResponse(r8, r7)
            org.json.JSONObject r7 = r8.controlParams
            if (r7 == 0) goto L8d
            android.content.Context r7 = r6.context
            com.adjust.sdk.SharedPreferencesManager r7 = com.adjust.sdk.SharedPreferencesManager.getDefaultInstance(r7)
            org.json.JSONObject r0 = r8.controlParams
            r7.saveControlParams(r0)
        L8d:
            java.lang.String r7 = r8.message
            if (r7 != 0) goto L92
            goto Lad
        L92:
            int r8 = r2.intValue()
            com.adjust.sdk.ILogger r0 = r6.logger
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.String r3 = "Response message: %s"
            if (r8 != r1) goto La6
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r0.info(r3, r7)
            goto Lad
        La6:
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r0.error(r3, r7)
        Lad:
            return r2
        Lae:
            if (r7 == 0) goto Lb3
            r7.disconnect()
        Lb3:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.network.ActivityPackageSender.readConnectionResponse(javax.net.ssl.HttpsURLConnection, com.adjust.sdk.ResponseData):java.lang.Integer");
    }

    @Override // com.adjust.sdk.network.IActivityPackageSender
    public void sendActivityPackage(ActivityPackage activityPackage, Map<String, String> map, IActivityPackageSender.ResponseDataCallbackSubscriber responseDataCallbackSubscriber) {
        this.executor.submit(new RunnableC2360a(this, responseDataCallbackSubscriber, activityPackage, map));
    }

    @Override // com.adjust.sdk.network.IActivityPackageSender
    public ResponseData sendActivityPackageSync(ActivityPackage activityPackage, Map<String, String> map) {
        ResponseData buildResponseData;
        do {
            Map<String, String> updateSendingParameters = updateSendingParameters(map);
            buildResponseData = ResponseData.buildResponseData(activityPackage, updateSendingParameters, signParameters(activityPackage, updateSendingParameters));
            tryToGetResponse(buildResponseData);
        } while (shouldRetryToSendWithUrlStrategy(buildResponseData));
        return buildResponseData;
    }
}
