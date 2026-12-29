package p000;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.CookieJar;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;

/* renamed from: oe0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12438oe0 {
    /* renamed from: a */
    public static C14107yr0 m33029a(ReactContext reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "context");
        HashSet hashSet = new HashSet();
        V42 v42 = new V42();
        new LinkedHashMap();
        new LinkedHashMap();
        hashSet.add(v42);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient build = builder.connectTimeout(0L, timeUnit).readTimeout(0L, timeUnit).writeTimeout(0L, timeUnit).cookieJar(new C11033fz1()).build();
        CookieJar cookieJar = build.getCookieJar();
        AbstractC10379bz0.m10863o(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        ((C11033fz1) ((InterfaceC0684KF) cookieJar)).f45323a = new JavaNetCookieJar(new C8820Dc0());
        Context applicationContext = reactContext.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        C14107yr0 c14107yr0 = new C14107yr0(applicationContext);
        c14107yr0.f61443c = new C9039Hd1(build);
        c14107yr0.f61443c = new C11558jB1(build);
        c14107yr0.f61442b = EnumC0099BV.f1106b;
        c14107yr0.f61444d = hashSet;
        C11437iV1 c11437iV1 = c14107yr0.f61447g;
        c11437iV1.getClass();
        c11437iV1.f47147b = true;
        return c14107yr0;
    }
}
