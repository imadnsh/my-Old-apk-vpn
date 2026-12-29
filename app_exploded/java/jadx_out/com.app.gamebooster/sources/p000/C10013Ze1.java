package p000;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: Ze1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10013Ze1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C10615dS0 f19464f;

    /* renamed from: g */
    public final /* synthetic */ C9959Ye1 f19465g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10013Ze1(C10615dS0 c10615dS0, C9959Ye1 c9959Ye1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19464f = c10615dS0;
        this.f19465g = c9959Ye1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10013Ze1(this.f19464f, this.f19465g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10013Ze1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        HttpURLConnection httpURLConnection;
        String str;
        String str2;
        byte[] bArr;
        HttpURLConnection httpURLConnection2;
        String str3;
        C9959Ye1 c9959Ye1 = this.f19465g;
        C10615dS0 c10615dS0 = this.f19464f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        try {
            String str4 = c10615dS0.f43376a;
            str = c10615dS0.f43376a;
            str2 = c10615dS0.f43378c;
            bArr = c10615dS0.f43379d;
            URLConnection openConnection = new URL(str4).openConnection();
            AbstractC10379bz0.m10863o(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection2 = (HttpURLConnection) openConnection;
            httpURLConnection2.setRequestMethod("POST");
            httpURLConnection2.setConnectTimeout(10000);
            httpURLConnection2.setReadTimeout(10000);
            httpURLConnection2.setDoOutput(true);
            httpURLConnection2.setRequestProperty("Content-Type", str2);
            for (Map.Entry entry : c10615dS0.f43377b.entrySet()) {
                httpURLConnection2.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (Throwable th) {
            th = th;
            httpURLConnection = null;
        }
        try {
            OutputStream outputStream = httpURLConnection2.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.close();
                int responseCode = httpURLConnection2.getResponseCode();
                boolean z = 200 <= responseCode && responseCode < 300;
                if (!z) {
                    InputStream errorStream = httpURLConnection2.getErrorStream();
                    if (errorStream != null) {
                        try {
                            str3 = new String(FB1.m2173w0(errorStream), AbstractC6595fw.f45310a);
                            errorStream.close();
                        } finally {
                        }
                    } else {
                        str3 = null;
                    }
                    if (((Boolean) c9959Ye1.f18738b.invoke()).booleanValue()) {
                        InterfaceC11811kn0 interfaceC11811kn0 = c9959Ye1.f18737a;
                        StringBuilder sb = new StringBuilder();
                        sb.append("OneSignalLogHttpSender: POST ");
                        sb.append(str);
                        sb.append(" -> ");
                        sb.append(responseCode);
                        sb.append(" (ct=");
                        sb.append(str2);
                        sb.append(", ");
                        sb.append(bArr.length);
                        sb.append("B) body=");
                        sb.append(str3 != null ? AbstractC13814x12.m35625k1(500, str3) : null);
                        ((C1338U9) interfaceC11811kn0).m7282d(sb.toString());
                    }
                } else if (((Boolean) c9959Ye1.f18738b.invoke()).booleanValue()) {
                    ((C1338U9) c9959Ye1.f18737a).m7279a("OneSignalLogHttpSender: POST " + str + " -> " + responseCode + " OK (" + bArr.length + "B)");
                }
                C10778eS0 c10778eS0 = new C10778eS0(z, responseCode, null, 4, null);
                httpURLConnection2.disconnect();
                return c10778eS0;
            } finally {
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = httpURLConnection2;
            try {
                if (((Boolean) c9959Ye1.f18738b.invoke()).booleanValue()) {
                    ((C1338U9) c9959Ye1.f18737a).m7282d("OneSignalLogHttpSender: POST " + c10615dS0.f43376a + " failed: " + IF1.f6249a.mo3768b(th.getClass()).mo8168i() + ": " + th.getMessage());
                }
                C10778eS0 c10778eS02 = new C10778eS0(false, -1, th.getMessage());
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return c10778eS02;
            } catch (Throwable th3) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th3;
            }
        }
    }
}
