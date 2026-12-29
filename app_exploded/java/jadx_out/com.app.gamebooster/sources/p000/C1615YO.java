package p000;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import org.apache.commons.p027io.IOUtils;

/* renamed from: YO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1615YO implements Closeable {

    /* renamed from: a */
    public final HttpURLConnection f18518a;

    public C1615YO(HttpURLConnection httpURLConnection) {
        this.f18518a = httpURLConnection;
    }

    /* renamed from: e */
    public static String m8596e(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public final String m8597c() {
        HttpURLConnection httpURLConnection = this.f18518a;
        boolean z = false;
        try {
            try {
                if (httpURLConnection.getResponseCode() / 100 == 2) {
                    z = true;
                }
            } catch (NullPointerException e) {
                e = e;
                AS0.m178c("get error failed ", e);
                return e.getMessage();
            }
        } catch (IOException unused) {
        }
        if (z) {
            return null;
        }
        try {
            return "Unable to fetch " + httpURLConnection.getURL() + ". Failed with " + httpURLConnection.getResponseCode() + IOUtils.LINE_SEPARATOR_UNIX + m8596e(httpURLConnection);
        } catch (IOException e2) {
            e = e2;
            AS0.m178c("get error failed ", e);
            return e.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f18518a.disconnect();
    }
}
