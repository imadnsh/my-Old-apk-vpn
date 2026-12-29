package p000;

import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.DebugServerException;
import com.facebook.react.runtime.ReactHostImpl;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okio.BufferedSource;
import okio.DeprecatedUpgrade;
import okio.Sink;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Ir */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0583Ir {

    /* renamed from: a */
    public final OkHttpClient f6633a;

    /* renamed from: b */
    public Call f6634b;

    public C0583Ir(OkHttpClient okHttpClient) {
        AbstractC10379bz0.m10865q(okHttpClient, "client");
        this.f6633a = okHttpClient;
    }

    /* renamed from: a */
    public static final void m3680a(C0583Ir c0583Ir, String str, int i, Headers headers, BufferedSource bufferedSource, File file, C0383Fr c0383Fr, C0495HS c0495hs) {
        c0583Ir.getClass();
        DebugServerException debugServerException = null;
        String str2 = null;
        debugServerException = null;
        debugServerException = null;
        if (i != 200) {
            String readUtf8 = bufferedSource.readUtf8();
            int i2 = DebugServerException.f26752a;
            if (readUtf8 != null && readUtf8.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(readUtf8);
                    String string = jSONObject.getString("filename");
                    String string2 = jSONObject.getString("message");
                    AbstractC10379bz0.m10864p(string2, "getString(...)");
                    AbstractC10379bz0.m10862n(string);
                    debugServerException = new DebugServerException(string2 + "\n  at " + Y51.m8408O(string) + ":" + jSONObject.getInt("lineNumber") + ":" + jSONObject.getInt("column"));
                } catch (JSONException e) {
                    AbstractC13498v50.m35074t("ReactNative", "Could not parse DebugServerException from: ".concat(readUtf8), e);
                }
            }
            if (debugServerException != null) {
                c0495hs.m3163L(debugServerException);
                return;
            }
            String str3 = "The development server returned response error code: " + i + "\n\nURL: " + str + "\n\nBody:\n" + readUtf8;
            AbstractC10379bz0.m10864p(str3, "toString(...)");
            c0495hs.m3163L(new DebugServerException(str3));
            return;
        }
        c0383Fr.f4554c = str;
        String str4 = headers.get("X-Metro-Files-Changed-Count");
        if (str4 != null) {
            try {
                c0383Fr.f4553b = Integer.parseInt(str4);
            } catch (NumberFormatException e2) {
                c0383Fr.f4553b = -2;
                AbstractC13498v50.m35063i("BundleDownloader", "Can't populate bundle info: ", e2);
            }
        }
        File file2 = new File(AbstractC0804Lz.m4593j(file.getPath(), ".tmp"));
        Sink sink = DeprecatedUpgrade.getOkio().sink(file2);
        try {
            bufferedSource.readAll(sink);
            AbstractC8978Ga2.m2713q(sink, null);
            if (!file2.renameTo(file)) {
                throw new IOException("Couldn't rename " + file2 + " to " + file);
            }
            AbstractC0622JS abstractC0622JS = (AbstractC0622JS) c0495hs.f5793a;
            C0495HS c0495hs2 = abstractC0622JS.f7144d;
            if (c0495hs2 != null) {
                UiThreadUtil.runOnUiThread(new RunnableC7512k5(c0495hs2, 25));
            }
            abstractC0622JS.f7160t = false;
            ReactMarkerConstants reactMarkerConstants = ReactMarkerConstants.DOWNLOAD_END;
            C0383Fr c0383Fr2 = (C0383Fr) c0495hs.f5794b;
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", c0383Fr2.f4554c);
                jSONObject2.put("filesChangedCount", c0383Fr2.f4553b);
                str2 = jSONObject2.toString();
            } catch (JSONException e3) {
                AbstractC13498v50.m35063i("BundleDownloader", "Can't serialize bundle info: ", e3);
            }
            ReactMarker.logMarker(reactMarkerConstants, str2);
            C9785Uz1 c9785Uz1 = (C9785Uz1) c0495hs.f5795c;
            ReactHostImpl reactHostImpl = c9785Uz1.f15934a;
            AtomicInteger atomicInteger = ReactHostImpl.f26802A;
            reactHostImpl.m16225h("loadJSBundleFromMetro()", "Creating BundleLoader");
            c9785Uz1.f15937d.m34852e(JSBundleLoader.INSTANCE.createCachedBundleFromNetworkLoader(c9785Uz1.f15935b, c9785Uz1.f15936c.mo602a()));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC8978Ga2.m2713q(sink, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0142 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3681b(p000.C0583Ir r25, java.lang.String r26, okhttp3.Response r27, java.lang.String r28, java.io.File r29, p000.C0383Fr r30, p000.C0495HS r31) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0583Ir.m3681b(Ir, java.lang.String, okhttp3.Response, java.lang.String, java.io.File, Fr, HS):void");
    }
}
