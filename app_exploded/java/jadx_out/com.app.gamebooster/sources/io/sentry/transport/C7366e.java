package io.sentry.transport;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adjust.sdk.Constants;
import com.ironsource.C3597R5;
import com.safedk.android.utils.C5672n;
import io.sentry.C6852R2;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.config.AbstractC7152a;
import io.sentry.internal.debugmeta.C7213c;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC8323vk;

/* renamed from: io.sentry.transport.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7366e {

    /* renamed from: e */
    public static final Charset f49365e = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final Proxy f49366a;

    /* renamed from: b */
    public final C7213c f49367b;

    /* renamed from: c */
    public final SentryAndroidOptions f49368c;

    /* renamed from: d */
    public final C7377p f49369d;

    public C7366e(SentryAndroidOptions sentryAndroidOptions, C7213c c7213c, C7377p c7377p) {
        Proxy proxy;
        this.f49367b = c7213c;
        this.f49368c = sentryAndroidOptions;
        this.f49369d = c7377p;
        C6852R2 proxy2 = sentryAndroidOptions.getProxy();
        if (proxy2 != null) {
            String str = proxy2.f47524b;
            try {
                proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxy2.f47523a, Integer.parseInt(str)));
            } catch (NumberFormatException e) {
                this.f49368c.getLogger().mo30503d(EnumC7361t2.ERROR, e, AbstractC8323vk.m35203n("Failed to parse Sentry Proxy port: ", str, ". Proxy is ignored"), new Object[0]);
            }
            this.f49366a = proxy;
            if (proxy != null || sentryAndroidOptions.getProxy() == null) {
            }
            String str2 = sentryAndroidOptions.getProxy().f47525c;
            String str3 = sentryAndroidOptions.getProxy().f47526d;
            String str4 = sentryAndroidOptions.getProxy().f47523a;
            if (str2 == null || str3 == null) {
                return;
            }
            Authenticator.setDefault(new C7373l(str2, str3, str4));
            return;
        }
        proxy = null;
        this.f49366a = proxy;
        if (proxy != null) {
        }
    }

    /* renamed from: a */
    public static void m31250a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* renamed from: b */
    public static String m31251b(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f49365e));
                try {
                    StringBuilder sb = new StringBuilder();
                    boolean z = true;
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (!z) {
                            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                        }
                        sb.append(readLine);
                        z = false;
                    }
                    String sb2 = sb.toString();
                    bufferedReader.close();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                    return sb2;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    /* renamed from: c */
    public final AbstractC7152a m31252c(HttpURLConnection httpURLConnection) {
        SentryAndroidOptions sentryAndroidOptions = this.f49368c;
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                m31254e(httpURLConnection, responseCode);
                if (responseCode == 200) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Envelope sent successfully.", new Object[0]);
                    return C7380s.f49389c;
                }
                if (responseCode == 413) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Envelope was discarded by the server because it was too large. Consider reducing the size of events, breadcrumbs, or attachments. You can use the `SentryOptions.onOversizedEvent` callback to customize how oversized events are handled.", new Object[0]);
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Request failed, API returned %s", Integer.valueOf(responseCode));
                }
                if (sentryAndroidOptions.isDebug()) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "%s", m31251b(httpURLConnection));
                }
                return new C7379r(responseCode);
            } catch (IOException e) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, e, "Error reading and logging the response stream", new Object[0]);
                m31250a(httpURLConnection);
                return new C7379r(-1);
            }
        } finally {
            m31250a(httpURLConnection);
        }
    }

    /* renamed from: d */
    public final AbstractC7152a m31253d(C7213c c7213c) {
        SentryAndroidOptions sentryAndroidOptions = this.f49368c;
        sentryAndroidOptions.getSocketTagger().mo30889b();
        C7213c c7213c2 = this.f49367b;
        URL url = (URL) c7213c2.f48805b;
        Proxy proxy = this.f49366a;
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
        for (Map.Entry entry : ((HashMap) c7213c2.f48806c).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty(C5672n.f41222c, C3597R5.f29669M);
        httpURLConnection.setRequestProperty("Connection", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE);
        httpURLConnection.setConnectTimeout(sentryAndroidOptions.getConnectionTimeoutMillis());
        httpURLConnection.setReadTimeout(sentryAndroidOptions.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = sentryAndroidOptions.getSslSocketFactory();
        if ((httpURLConnection instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnection.connect();
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    sentryAndroidOptions.getSerializer().mo30579b(c7213c, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            try {
            } finally {
            }
        }
        return m31252c(httpURLConnection);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31254e(java.net.HttpURLConnection r24, int r25) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.transport.C7366e.m31254e(java.net.HttpURLConnection, int):void");
    }
}
