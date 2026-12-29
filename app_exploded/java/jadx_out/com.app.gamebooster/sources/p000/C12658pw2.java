package p000;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* renamed from: pw2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12658pw2 implements HostnameVerifier {

    /* renamed from: a */
    public final /* synthetic */ int f55227a;

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        boolean equalsIgnoreCase;
        switch (this.f55227a) {
            case 0:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 1:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 2:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 3:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 4:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 5:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 6:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            case 7:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
            default:
                equalsIgnoreCase = str.equalsIgnoreCase("www.null.com");
                break;
        }
        return !equalsIgnoreCase;
    }
}
