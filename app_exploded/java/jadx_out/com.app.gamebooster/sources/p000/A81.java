package p000;

import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.network.NetworkingModule;
import com.ironsource.C5115lf;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.DeprecatedUpgrade;
import okio.GzipSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A81 implements Callback {

    /* renamed from: a */
    public final /* synthetic */ NetworkingModule f80a;

    /* renamed from: b */
    public final /* synthetic */ int f81b;

    /* renamed from: c */
    public final /* synthetic */ ReactApplicationContext f82c;

    /* renamed from: d */
    public final /* synthetic */ String f83d;

    /* renamed from: e */
    public final /* synthetic */ boolean f84e;

    public A81(NetworkingModule networkingModule, int i, ReactApplicationContext reactApplicationContext, String str, boolean z) {
        this.f80a = networkingModule;
        this.f81b = i;
        this.f82c = reactApplicationContext;
        this.f83d = str;
        this.f84e = z;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        boolean z;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(iOException, "e");
        NetworkingModule networkingModule = this.f80a;
        z = networkingModule.shuttingDown;
        if (z) {
            return;
        }
        int i = this.f81b;
        networkingModule.removeRequest(i);
        String message = iOException.getMessage();
        if (message == null) {
            message = "Error while executing request: ".concat(iOException.getClass().getSimpleName());
        }
        AbstractC13263th0.m34691K(this.f82c, i, message, iOException);
    }

    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        boolean z;
        List list;
        String str;
        InterfaceC13671w81 interfaceC13671w81;
        AbstractC10379bz0.m10865q(call, "call");
        AbstractC10379bz0.m10865q(response, C5115lf.f35640n);
        NetworkingModule networkingModule = this.f80a;
        z = networkingModule.shuttingDown;
        if (z) {
            return;
        }
        int i = this.f81b;
        networkingModule.removeRequest(i);
        int code = response.getCode();
        C13345u81 c13345u81 = NetworkingModule.Companion;
        Headers headers = response.getHeaders();
        c13345u81.getClass();
        Bundle bundle = new Bundle();
        int m36930deprecated_size = headers.m36930deprecated_size();
        for (int i2 = 0; i2 < m36930deprecated_size; i2++) {
            String name = headers.name(i2);
            if (bundle.containsKey(name)) {
                bundle.putString(name, bundle.getString(name) + ", " + headers.value(i2));
            } else {
                bundle.putString(name, headers.value(i2));
            }
        }
        WritableMap fromBundle = Arguments.fromBundle(bundle);
        AbstractC10379bz0.m10864p(fromBundle, "fromBundle(...)");
        String url = response.getRequest().getUrl().getUrl();
        ReactApplicationContext reactApplicationContext = this.f82c;
        if (reactApplicationContext != null) {
            WritableArray createArray = Arguments.createArray();
            createArray.pushInt(i);
            createArray.pushInt(code);
            createArray.pushMap(fromBundle);
            createArray.pushString(url);
            reactApplicationContext.emitDeviceEvent("didReceiveNetworkResponse", createArray);
        }
        try {
            ResponseBody body = response.getBody();
            if (body == null) {
                AbstractC13263th0.m34691K(reactApplicationContext, i, "Response body is null", null);
                return;
            }
            if ("gzip".equalsIgnoreCase(Response.header$default(response, "Content-Encoding", null, 2, null))) {
                GzipSource gzipSource = new GzipSource(body.getSource());
                String header$default = Response.header$default(response, "Content-Type", null, 2, null);
                body = ResponseBody.INSTANCE.create(header$default != null ? MediaType.INSTANCE.m36959deprecated_parse(header$default) : null, -1L, DeprecatedUpgrade.getOkio().buffer(gzipSource));
            }
            if (body == null) {
                throw new IllegalStateException("Required value was null.");
            }
            list = networkingModule.responseHandlers;
            Iterator it = list.iterator();
            do {
                boolean hasNext = it.hasNext();
                str = this.f83d;
                if (!hasNext) {
                    if (this.f84e && str.equals("text")) {
                        networkingModule.readWithProgress(i, body);
                        AbstractC13263th0.m34692L(reactApplicationContext, i);
                        return;
                    }
                    String str2 = "";
                    if (str.equals("text")) {
                        try {
                            str2 = body.string();
                        } catch (IOException e) {
                            if (!E12.m1726m0(response.getRequest().getMethod(), "HEAD", true)) {
                                AbstractC13263th0.m34691K(reactApplicationContext, i, e.getMessage(), e);
                            }
                        }
                    } else if (str.equals("base64")) {
                        str2 = Base64.encodeToString(body.bytes(), 2);
                    }
                    if (reactApplicationContext != null) {
                        WritableArray createArray2 = Arguments.createArray();
                        AbstractC10379bz0.m10864p(createArray2, "createArray(...)");
                        ReadableArrayBuilder readableArrayBuilder = new ReadableArrayBuilder(createArray2);
                        readableArrayBuilder.add(i);
                        readableArrayBuilder.add(str2);
                        reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", createArray2);
                    }
                    AbstractC13263th0.m34692L(reactApplicationContext, i);
                    return;
                }
                interfaceC13671w81 = (InterfaceC13671w81) it.next();
                ((C1252So) interfaceC13671w81).getClass();
            } while (!str.equals("blob"));
            C1252So c1252So = (C1252So) interfaceC13671w81;
            c1252So.getClass();
            byte[] bytes = body.bytes();
            WritableMap createMap = Arguments.createMap();
            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
            createMap.putString("blobId", c1252So.f14137a.store(bytes));
            createMap.putInt("offset", 0);
            createMap.putInt("size", bytes.length);
            if (reactApplicationContext != null) {
                WritableArray createArray3 = Arguments.createArray();
                createArray3.pushInt(i);
                createArray3.pushMap(createMap);
                reactApplicationContext.emitDeviceEvent("didReceiveNetworkData", createArray3);
            }
            AbstractC13263th0.m34692L(reactApplicationContext, i);
        } catch (IOException e2) {
            AbstractC13263th0.m34691K(reactApplicationContext, i, e2.getMessage(), e2);
        }
    }
}
