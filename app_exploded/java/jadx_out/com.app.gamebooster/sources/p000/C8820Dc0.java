package p000;

import android.webkit.CookieManager;
import java.net.CookieHandler;
import java.net.URI;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: Dc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8820Dc0 extends CookieHandler {

    /* renamed from: a */
    public CookieManager f2786a;

    /* renamed from: a */
    public final CookieManager m1549a() {
        if (this.f2786a == null) {
            try {
                this.f2786a = CookieManager.getInstance();
            } catch (IllegalArgumentException | Exception unused) {
                return null;
            }
        }
        return this.f2786a;
    }

    @Override // java.net.CookieHandler
    public final Map get(URI uri, Map map) {
        AbstractC10379bz0.m10865q(uri, "uri");
        AbstractC10379bz0.m10865q(map, "headers");
        CookieManager m1549a = m1549a();
        String cookie = m1549a != null ? m1549a.getCookie(uri.toString()) : null;
        return (cookie == null || cookie.length() == 0) ? C13157t00.f57499a : AbstractC11112gW0.m29787f0(new Pair("Cookie", Uv2.m7483R(cookie)));
    }

    @Override // java.net.CookieHandler
    public final void put(URI uri, Map map) {
        AbstractC10379bz0.m10865q(uri, "uri");
        AbstractC10379bz0.m10865q(map, "headers");
        String uri2 = uri.toString();
        AbstractC10379bz0.m10864p(uri2, "toString(...)");
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List<String> list = (List) entry.getValue();
            if (E12.m1726m0(str, "Set-cookie", true) || E12.m1726m0(str, "Set-cookie2", true)) {
                AbstractC10379bz0.m10865q(list, "cookies");
                for (String str2 : list) {
                    CookieManager m1549a = m1549a();
                    if (m1549a != null) {
                        m1549a.setCookie(uri2, str2, null);
                    }
                }
                CookieManager m1549a2 = m1549a();
                if (m1549a2 != null) {
                    m1549a2.flush();
                }
            }
        }
    }
}
