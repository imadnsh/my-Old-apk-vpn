package com.facebook.react.modules.network;

import android.webkit.CookieManager;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.Dispatcher;
import okhttp3.Headers;
import okhttp3.JavaNetCookieJar;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.C10251bA2;
import p000.C11033fz1;
import p000.C1131Qu;
import p000.C11735kH1;
import p000.C11898lH1;
import p000.C13345u81;
import p000.C8766Cc0;
import p000.C8820Dc0;
import p000.C9555Qs1;
import p000.C9663Ss1;
import p000.GD0;
import p000.InterfaceC0684KF;
import p000.InterfaceC13508v81;
import p000.InterfaceC13671w81;
import p000.InterfaceC13834x81;
import p000.InterfaceC13840xA1;
import p000.InterfaceC6750iI;

@InterfaceC13840xA1(name = "Networking")
@Metadata(m32049d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u0000 q2\u00020\u0001:\u0004\u0016\u001b\u001frB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fB#\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u000fB!\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\u0010B\u001b\b\u0016\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b#\u0010\u0019J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001bH\u0000¢\u0006\u0004\b%\u0010\u001dJ\u0017\u0010(\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u001fH\u0000¢\u0006\u0004\b'\u0010!J[\u00106\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020+2\u0006\u00105\u001a\u000202H\u0016¢\u0006\u0004\b6\u00107J[\u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u0002082\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020\u00042\u0006\u00103\u001a\u0002022\u0006\u0010:\u001a\u0002082\u0006\u00105\u001a\u000202¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\u00122\b\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u00122\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010>J#\u0010J\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020\u00122\u0006\u00109\u001a\u0002082\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bR\u0010QJ\u000f\u0010S\u001a\u00020\u0012H\u0002¢\u0006\u0004\bS\u0010\u0014J\u0017\u0010T\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bT\u0010QJ)\u0010X\u001a\u0004\u0018\u00010W2\u0006\u0010U\u001a\u00020-2\u0006\u0010V\u001a\u00020\u00042\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bX\u0010YJ%\u0010]\u001a\u0004\u0018\u00010\\2\b\u0010Z\u001a\u0004\u0018\u00010-2\b\u0010[\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u0002080g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001b0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00160j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010lR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u001f0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010lR\u0016\u0010o\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006s"}, m32050d2 = {"Lcom/facebook/react/modules/network/NetworkingModule;", "Lcom/facebook/fbreact/specs/NativeNetworkingAndroidSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "defaultUserAgent", "Lokhttp3/OkHttpClient;", "client", "", "", "networkInterceptorCreators", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;)V", "context", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;)V", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)V", "LTi2;", "initialize", "()V", "invalidate", "Lx81;", "handler", "addUriHandler$ReactAndroid_release", "(Lx81;)V", "addUriHandler", "Lv81;", "addRequestBodyHandler$ReactAndroid_release", "(Lv81;)V", "addRequestBodyHandler", "Lw81;", "addResponseHandler$ReactAndroid_release", "(Lw81;)V", "addResponseHandler", "removeUriHandler$ReactAndroid_release", "removeUriHandler", "removeRequestBodyHandler$ReactAndroid_release", "removeRequestBodyHandler", "removeResponseHandler$ReactAndroid_release", "removeResponseHandler", "method", "url", "", "requestIdAsDouble", "Lcom/facebook/react/bridge/ReadableArray;", "headers", "Lcom/facebook/react/bridge/ReadableMap;", "data", "responseType", "", "useIncrementalUpdates", "timeoutAsDouble", "withCredentials", "sendRequest", "(Ljava/lang/String;Ljava/lang/String;DLcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZDZ)V", "", "requestId", "timeout", "sendRequestInternal", "(Ljava/lang/String;Ljava/lang/String;ILcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;ZIZ)V", "abortRequest", "(D)V", "Lcom/facebook/react/bridge/Callback;", "callback", "clearCookies", "(Lcom/facebook/react/bridge/Callback;)V", C5126m4.i.f35978m0, "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "Lokhttp3/RequestBody;", "requestBody", "wrapRequestBodyWithProgressEmitter", "(Lokhttp3/RequestBody;I)Lokhttp3/RequestBody;", "Lokhttp3/ResponseBody;", "responseBody", "readWithProgress", "(ILokhttp3/ResponseBody;)V", "addRequest", "(I)V", "removeRequest", "cancelAllRequests", "cancelRequest", "body", "contentType", "Lokhttp3/MultipartBody$Builder;", "constructMultipartBody", "(Lcom/facebook/react/bridge/ReadableArray;Ljava/lang/String;I)Lokhttp3/MultipartBody$Builder;", "headersArray", "requestData", "Lokhttp3/Headers;", "extractHeaders", "(Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableMap;)Lokhttp3/Headers;", "Lokhttp3/OkHttpClient;", "LDc0;", "cookieHandler", "LDc0;", "Ljava/lang/String;", "LKF;", "cookieJarContainer", "LKF;", "", "requestIds", "Ljava/util/Set;", "", "requestBodyHandlers", "Ljava/util/List;", "uriHandlers", "responseHandlers", "shuttingDown", "Z", "Companion", "u81", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    public static final C13345u81 Companion = new C13345u81();
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    public static final String NAME = "Networking";
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static InterfaceC6750iI customClientBuilder;
    private final OkHttpClient client;
    private final C8820Dc0 cookieHandler;
    private InterfaceC0684KF cookieJarContainer;
    private final String defaultUserAgent;
    private final List<InterfaceC13508v81> requestBodyHandlers;
    private final Set<Integer> requestIds;
    private final List<InterfaceC13671w81> responseHandlers;
    private boolean shuttingDown;
    private final List<InterfaceC13834x81> uriHandlers;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, OkHttpClient okHttpClient, List<Object> list) {
        super(reactApplicationContext);
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        AbstractC10379bz0.m10865q(okHttpClient, "client");
        this.cookieHandler = new C8820Dc0();
        this.requestIds = new HashSet();
        this.requestBodyHandlers = new ArrayList();
        this.uriHandlers = new ArrayList();
        this.responseHandlers = new ArrayList();
        if (list != null) {
            OkHttpClient.Builder newBuilder = okHttpClient.newBuilder();
            Iterator<Object> it = list.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            okHttpClient = newBuilder.build();
        }
        this.client = okHttpClient;
        CookieJar cookieJar = okHttpClient.getCookieJar();
        this.cookieJarContainer = cookieJar instanceof InterfaceC0684KF ? (InterfaceC0684KF) cookieJar : null;
        this.defaultUserAgent = str;
    }

    public static final /* synthetic */ InterfaceC6750iI access$getCustomClientBuilder$cp() {
        return null;
    }

    public static final /* synthetic */ void access$setCustomClientBuilder$cp(InterfaceC6750iI interfaceC6750iI) {
    }

    private final synchronized void addRequest(int requestId) {
        this.requestIds.add(Integer.valueOf(requestId));
    }

    private final synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.requestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.requestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void cancelRequest(int requestId) {
        OkHttpClient okHttpClient = this.client;
        Integer valueOf = Integer.valueOf(requestId);
        AbstractC10379bz0.m10865q(okHttpClient, "client");
        Dispatcher dispatcher = okHttpClient.getDispatcher();
        for (Call call : dispatcher.queuedCalls()) {
            if (valueOf.equals(call.request().tag())) {
                call.cancel();
                return;
            }
        }
        for (Call call2 : dispatcher.runningCalls()) {
            if (valueOf.equals(call2.request().tag())) {
                call2.cancel();
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MultipartBody.Builder constructMultipartBody(ReadableArray body, String contentType, int requestId) {
        MediaType mediaType;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        MultipartBody.Builder builder = new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0);
        MediaType m36959deprecated_parse = MediaType.INSTANCE.m36959deprecated_parse(contentType);
        if (m36959deprecated_parse == null) {
            AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Invalid media type.", null);
            return null;
        }
        builder.setType(m36959deprecated_parse);
        int size = body.size();
        for (int i = 0; i < size; i++) {
            ReadableMap map = body.getMap(i);
            if (map == null) {
                AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
                return null;
            }
            Headers extractHeaders = extractHeaders(map.getArray("headers"), null);
            if (extractHeaders == null) {
                AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String str = extractHeaders.get(CONTENT_TYPE_HEADER_NAME);
            if (str != null) {
                mediaType = MediaType.INSTANCE.m36959deprecated_parse(str);
                extractHeaders = extractHeaders.newBuilder().removeAll(CONTENT_TYPE_HEADER_NAME).build();
            } else {
                mediaType = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING) && map.getString(REQUEST_BODY_KEY_STRING) != null) {
                String string = map.getString(REQUEST_BODY_KEY_STRING);
                if (string == null) {
                    string = "";
                }
                builder.addPart(extractHeaders, RequestBody.INSTANCE.create(mediaType, string));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI) || map.getString(REQUEST_BODY_KEY_URI) == null) {
                AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Unrecognized FormData part.", null);
            } else {
                if (mediaType == null) {
                    AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string2 = map.getString(REQUEST_BODY_KEY_URI);
                if (string2 == null) {
                    AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Body must have a valid file uri", null);
                    return null;
                }
                ReactApplicationContext reactApplicationContext = getReactApplicationContext();
                AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
                InputStream m32195c = C11898lH1.m32195c(reactApplicationContext, string2);
                if (m32195c == null) {
                    AbstractC13263th0.m34691K(reactApplicationContextIfActiveOrWarn, requestId, "Could not retrieve file for uri ".concat(string2), null);
                    return null;
                }
                builder.addPart(extractHeaders, new C11735kH1(mediaType, m32195c));
            }
        }
        return builder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        if (r18.hasKey(com.facebook.react.modules.network.NetworkingModule.REQUEST_BODY_KEY_STRING) != true) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final okhttp3.Headers extractHeaders(com.facebook.react.bridge.ReadableArray r17, com.facebook.react.bridge.ReadableMap r18) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            okhttp3.Headers$Builder r3 = new okhttp3.Headers$Builder
            r3.<init>()
            int r4 = r0.size()
            r5 = 0
            r6 = r5
        L13:
            r7 = 1
            if (r6 >= r4) goto L72
            com.facebook.react.bridge.ReadableArray r8 = r0.getArray(r6)
            if (r8 == 0) goto L71
            int r9 = r8.size()
            r10 = 2
            if (r9 == r10) goto L24
            goto L71
        L24:
            java.lang.String r9 = r8.getString(r5)
            if (r9 == 0) goto L62
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            int r11 = r9.length()
            r10.<init>(r11)
            int r11 = r9.length()
            r12 = r5
            r13 = r12
        L39:
            if (r12 >= r11) goto L57
            char r14 = r9.charAt(r12)
            r15 = 32
            int r15 = p000.AbstractC10379bz0.m10869u(r14, r15)
            if (r15 <= 0) goto L53
            r15 = 127(0x7f, float:1.78E-43)
            int r15 = p000.AbstractC10379bz0.m10869u(r14, r15)
            if (r15 >= 0) goto L53
            r10.append(r14)
            goto L54
        L53:
            r13 = r7
        L54:
            int r12 = r12 + 1
            goto L39
        L57:
            if (r13 == 0) goto L62
            java.lang.String r9 = r10.toString()
            java.lang.String r10 = "toString(...)"
            p000.AbstractC10379bz0.m10864p(r9, r10)
        L62:
            java.lang.String r7 = r8.getString(r7)
            if (r9 == 0) goto L71
            if (r7 != 0) goto L6b
            goto L71
        L6b:
            r3.addUnsafeNonAscii(r9, r7)
            int r6 = r6 + 1
            goto L13
        L71:
            return r2
        L72:
            java.lang.String r0 = "user-agent"
            java.lang.String r2 = r3.get(r0)
            if (r2 != 0) goto L84
            r2 = r16
            java.lang.String r4 = r2.defaultUserAgent
            if (r4 == 0) goto L86
            r3.add(r0, r4)
            goto L86
        L84:
            r2 = r16
        L86:
            if (r1 == 0) goto L91
            java.lang.String r0 = "string"
            boolean r0 = r1.hasKey(r0)
            if (r0 != r7) goto L91
            goto L96
        L91:
            java.lang.String r0 = "content-encoding"
            r3.removeAll(r0)
        L96:
            okhttp3.Headers r0 = r3.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.extractHeaders(com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableMap):okhttp3.Headers");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readWithProgress(int requestId, ResponseBody responseBody) throws IOException {
        long j;
        Charset charset;
        long j2 = -1;
        try {
            AbstractC10379bz0.m10863o(responseBody, "null cannot be cast to non-null type com.facebook.react.modules.network.ProgressResponseBody");
            C9663Ss1 c9663Ss1 = (C9663Ss1) responseBody;
            j = c9663Ss1.f14183g;
            try {
                j2 = c9663Ss1.f14180d.getContentLength();
            } catch (ClassCastException unused) {
            }
        } catch (ClassCastException unused2) {
            j = -1;
        }
        if (responseBody.get$contentType() == null) {
            charset = StandardCharsets.UTF_8;
        } else {
            MediaType mediaType = responseBody.get$contentType();
            charset = mediaType != null ? mediaType.charset(StandardCharsets.UTF_8) : null;
            if (charset == null) {
                throw new IllegalStateException(("Null character set for Content-Type: " + responseBody.get$contentType()).toString());
            }
        }
        AbstractC10379bz0.m10862n(charset);
        C10251bA2 c10251bA2 = new C10251bA2();
        CharsetDecoder newDecoder = charset.newDecoder();
        AbstractC10379bz0.m10864p(newDecoder, "newDecoder(...)");
        c10251bA2.f21691a = newDecoder;
        InputStream byteStream = responseBody.byteStream();
        try {
            byte[] bArr = new byte[8192];
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
            while (true) {
                int read = byteStream.read(bArr);
                if (read == -1) {
                    return;
                }
                String m10597G = c10251bA2.m10597G(read, bArr);
                if (reactApplicationContextIfActiveOrWarn != null) {
                    WritableArray createArray = Arguments.createArray();
                    AbstractC10379bz0.m10864p(createArray, "createArray(...)");
                    ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray);
                    readableArrayBuilder.add(requestId);
                    readableArrayBuilder.add(m10597G);
                    readableArrayBuilder.add((int) j);
                    readableArrayBuilder.add((int) j2);
                    reactApplicationContextIfActiveOrWarn.emitDeviceEvent("didReceiveNetworkIncrementalData", createArray);
                }
            }
        } finally {
            byteStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void removeRequest(int requestId) {
        this.requestIds.remove(Integer.valueOf(requestId));
    }

    public static final void setCustomClientBuilder(InterfaceC6750iI interfaceC6750iI) {
        Companion.getClass();
        access$setCustomClientBuilder$cp(interfaceC6750iI);
    }

    private final RequestBody wrapRequestBodyWithProgressEmitter(RequestBody requestBody, int requestId) {
        if (requestBody == null) {
            return null;
        }
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        C1131Qu c1131Qu = new C1131Qu();
        c1131Qu.f12767c = reactApplicationContextIfActiveOrWarn;
        c1131Qu.f12766b = requestId;
        c1131Qu.f12765a = System.nanoTime();
        return new C9555Qs1(requestBody, c1131Qu);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double requestIdAsDouble) {
        int i = (int) requestIdAsDouble;
        cancelRequest(i);
        removeRequest(i);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String eventName) {
    }

    public final void addRequestBodyHandler$ReactAndroid_release(InterfaceC13508v81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.requestBodyHandlers.add(handler);
    }

    public final void addResponseHandler$ReactAndroid_release(InterfaceC13671w81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.responseHandlers.add(handler);
    }

    public final void addUriHandler$ReactAndroid_release(InterfaceC13834x81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.uriHandlers.add(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        AbstractC10379bz0.m10865q(callback, "callback");
        C8820Dc0 c8820Dc0 = this.cookieHandler;
        c8820Dc0.getClass();
        CookieManager m1549a = c8820Dc0.m1549a();
        if (m1549a != null) {
            m1549a.removeAllCookies(new C8766Cc0(callback, 0));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        InterfaceC0684KF interfaceC0684KF = this.cookieJarContainer;
        if (interfaceC0684KF != null) {
            ((C11033fz1) interfaceC0684KF).f45323a = new JavaNetCookieJar(this.cookieHandler);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.shuttingDown = true;
        cancelAllRequests();
        this.cookieHandler.getClass();
        InterfaceC0684KF interfaceC0684KF = this.cookieJarContainer;
        if (interfaceC0684KF != null) {
            ((C11033fz1) interfaceC0684KF).f45323a = null;
        }
        this.requestBodyHandlers.clear();
        this.responseHandlers.clear();
        this.uriHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double count) {
    }

    public final void removeRequestBodyHandler$ReactAndroid_release(InterfaceC13508v81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.requestBodyHandlers.remove(handler);
    }

    public final void removeResponseHandler$ReactAndroid_release(InterfaceC13671w81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.responseHandlers.remove(handler);
    }

    public final void removeUriHandler$ReactAndroid_release(InterfaceC13834x81 handler) {
        AbstractC10379bz0.m10865q(handler, "handler");
        this.uriHandlers.remove(handler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String method, String url, double requestIdAsDouble, ReadableArray headers, ReadableMap data, String responseType, boolean useIncrementalUpdates, double timeoutAsDouble, boolean withCredentials) {
        AbstractC10379bz0.m10865q(method, "method");
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(responseType, "responseType");
        int i = (int) requestIdAsDouble;
        try {
            sendRequestInternal(method, url, i, headers, data, responseType, useIncrementalUpdates, (int) timeoutAsDouble, withCredentials);
        } catch (Throwable th) {
            AbstractC13498v50.m35063i("Networking", "Failed to send url request: ".concat(url), th);
            AbstractC13263th0.m34691K(getReactApplicationContextIfActiveOrWarn(), i, th.getMessage(), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendRequestInternal(java.lang.String r25, java.lang.String r26, int r27, com.facebook.react.bridge.ReadableArray r28, com.facebook.react.bridge.ReadableMap r29, java.lang.String r30, boolean r31, int r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.sendRequestInternal(java.lang.String, java.lang.String, int, com.facebook.react.bridge.ReadableArray, com.facebook.react.bridge.ReadableMap, java.lang.String, boolean, int, boolean):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, OkHttpClient okHttpClient) {
        this(reactApplicationContext, str, okHttpClient, null);
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        AbstractC10379bz0.m10865q(okHttpClient, "client");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            android.content.Context r0 = r3.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            okhttp3.OkHttpClient r0 = p000.AbstractC8877Ed1.m1931a(r0)
            r1 = 0
            r2.<init>(r3, r1, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3, java.util.List<java.lang.Object> r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            android.content.Context r0 = r3.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            okhttp3.OkHttpClient r0 = p000.AbstractC8877Ed1.m1931a(r0)
            r1 = 0
            r2.<init>(r3, r1, r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext, java.util.List):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NetworkingModule(com.facebook.react.bridge.ReactApplicationContext r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            android.content.Context r0 = r3.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            okhttp3.OkHttpClient r0 = p000.AbstractC8877Ed1.m1931a(r0)
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.modules.network.NetworkingModule.<init>(com.facebook.react.bridge.ReactApplicationContext, java.lang.String):void");
    }
}
