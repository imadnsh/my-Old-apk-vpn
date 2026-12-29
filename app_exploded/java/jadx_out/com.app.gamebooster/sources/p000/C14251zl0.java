package p000;

import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: zl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14251zl0 implements InterfaceC14254zm0 {

    /* renamed from: a */
    public final C7875pD f62014a;

    public C14251zl0(C7875pD c7875pD) {
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        this.f62014a = c7875pD;
    }

    /* renamed from: a */
    public final HttpURLConnection m36357a(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        URLConnection openConnection = new URL(((C7791oD) this.f62014a.m32482a()).getApiUrl() + str).openConnection();
        AbstractC10379bz0.m10863o(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        return (HttpURLConnection) openConnection;
    }
}
