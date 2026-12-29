package p000;

import com.ironsource.C3597R5;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import org.apache.commons.p027io.IOUtils;

/* renamed from: r20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12837r20 {
    /* renamed from: a */
    public final InterfaceC12674q20 m33748a(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "baseUrl");
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(str3, "authToken");
        AbstractC10379bz0.m10865q(str4, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    URLConnection openConnection = new URL(AbstractC13814x12.m35630p1(str, IOUtils.DIR_SEPARATOR_UNIX) + str2).openConnection();
                    AbstractC10379bz0.m10863o(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) openConnection;
                    try {
                        httpURLConnection2.setRequestMethod("POST");
                        httpURLConnection2.setDoOutput(true);
                        httpURLConnection2.setConnectTimeout(10000);
                        httpURLConnection2.setReadTimeout(15000);
                        httpURLConnection2.setRequestProperty("Content-Type", C3597R5.f29669M);
                        httpURLConnection2.setRequestProperty("Authorization", "Bearer ".concat(str3));
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection2.getOutputStream(), AbstractC6595fw.f45310a);
                        try {
                            outputStreamWriter.write(str4);
                            outputStreamWriter.flush();
                            outputStreamWriter.close();
                            int responseCode = httpURLConnection2.getResponseCode();
                            InterfaceC12674q20 c12182n20 = (200 > responseCode || responseCode >= 300) ? new C12182n20(responseCode) : C12511p20.f54538a;
                            httpURLConnection2.disconnect();
                            return c12182n20;
                        } finally {
                        }
                    } catch (MalformedURLException e) {
                        e = e;
                        httpURLConnection = httpURLConnection2;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Malformed URL.";
                        }
                        C12345o20 c12345o20 = new C12345o20(message);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return c12345o20;
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection = httpURLConnection2;
                        String message2 = th.getMessage();
                        if (message2 == null) {
                            message2 = "HTTP request failed.";
                        }
                        C12019m20 c12019m20 = new C12019m20(message2);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return c12019m20;
                    }
                } catch (MalformedURLException e2) {
                    e = e2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th3;
            }
        } catch (MalformedURLException e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
