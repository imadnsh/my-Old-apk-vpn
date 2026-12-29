package p000;

import android.content.Context;
import com.facebook.react.bridge.ReactContext;
import com.ironsource.InterfaceC5284s1;
import expo.modules.fetch.FetchAndroidContextLostException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URLConnection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;

/* renamed from: Fd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8931Fd1 implements Interceptor {

    /* renamed from: a */
    public final WeakReference f4407a;

    public C8931Fd1(ReactContext reactContext) {
        this.f4407a = new WeakReference(reactContext);
    }

    /* renamed from: a */
    public static Response m2318a(Request request) {
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(InterfaceC5284s1.a.b.f37199d).message("File not found").body(ResponseBody.INSTANCE.create("File not found", MediaType.INSTANCE.get("text/plain"))).build();
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        AbstractC10379bz0.m10865q(chain, "chain");
        Request request = chain.request();
        String m1733t0 = E12.m1733t0(request.url().getUrl(), "http://filesystem.local", "file://");
        if (!E12.m1735v0(m1733t0, "file://", false)) {
            return chain.proceed(request);
        }
        if (E12.m1735v0(m1733t0, "file:///android_asset/", false)) {
            String m35606R0 = AbstractC13814x12.m35606R0(m1733t0, "file:///android_asset/");
            Context context = (Context) this.f4407a.get();
            if (context == null) {
                throw new FetchAndroidContextLostException();
            }
            try {
                InputStream open = context.getAssets().open(m35606R0);
                AbstractC10379bz0.m10864p(open, "open(...)");
                ResponseBody.Companion companion = ResponseBody.INSTANCE;
                BufferedSource buffer = Okio.buffer(Okio.source(open));
                String guessContentTypeFromName = URLConnection.guessContentTypeFromName(m35606R0);
                if (guessContentTypeFromName == null) {
                    guessContentTypeFromName = "application/octet-stream";
                }
                MediaType.Companion companion2 = MediaType.INSTANCE;
                MediaType parse = companion2.parse(guessContentTypeFromName);
                if (parse == null) {
                    parse = companion2.get("application/octet-stream");
                }
                return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(200).message("OK").body(ResponseBody.Companion.create$default(companion, buffer, parse, 0L, 2, null)).build();
            } catch (IOException unused) {
                return m2318a(request);
            }
        }
        String substring = m1733t0.substring(7);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        File file = new File(substring);
        if (!file.exists()) {
            return m2318a(request);
        }
        ResponseBody.Companion companion3 = ResponseBody.INSTANCE;
        BufferedSource buffer2 = Okio.buffer(Okio.source(file));
        String name = file.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        String guessContentTypeFromName2 = URLConnection.guessContentTypeFromName(name);
        if (guessContentTypeFromName2 == null) {
            guessContentTypeFromName2 = "application/octet-stream";
        }
        MediaType.Companion companion4 = MediaType.INSTANCE;
        MediaType parse2 = companion4.parse(guessContentTypeFromName2);
        if (parse2 == null) {
            parse2 = companion4.get("application/octet-stream");
        }
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(200).message("OK").body(companion3.create(buffer2, parse2, file.length())).build();
    }
}
