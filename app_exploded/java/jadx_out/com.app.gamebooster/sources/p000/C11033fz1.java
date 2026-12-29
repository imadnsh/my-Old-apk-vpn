package p000;

import java.util.ArrayList;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.JavaNetCookieJar;

/* renamed from: fz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11033fz1 implements InterfaceC0684KF {

    /* renamed from: a */
    public JavaNetCookieJar f45323a;

    @Override // okhttp3.CookieJar
    public final List loadForRequest(HttpUrl httpUrl) {
        AbstractC10379bz0.m10865q(httpUrl, "url");
        JavaNetCookieJar javaNetCookieJar = this.f45323a;
        if (javaNetCookieJar == null) {
            return C12994s00.f56619a;
        }
        List<Cookie> loadForRequest = javaNetCookieJar.loadForRequest(httpUrl);
        ArrayList arrayList = new ArrayList();
        for (Cookie cookie : loadForRequest) {
            try {
                new Headers.Builder().add(cookie.getName(), cookie.getValue());
                arrayList.add(cookie);
            } catch (IllegalArgumentException unused) {
            }
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public final void saveFromResponse(HttpUrl httpUrl, List list) {
        AbstractC10379bz0.m10865q(httpUrl, "url");
        AbstractC10379bz0.m10865q(list, "cookies");
        JavaNetCookieJar javaNetCookieJar = this.f45323a;
        if (javaNetCookieJar != null) {
            javaNetCookieJar.saveFromResponse(httpUrl, list);
        }
    }
}
