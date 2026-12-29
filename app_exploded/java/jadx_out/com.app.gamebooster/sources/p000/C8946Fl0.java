package p000;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* renamed from: Fl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8946Fl0 implements InterfaceC8493yJ {

    /* renamed from: a */
    public final C8776Ch0 f4501a;

    /* renamed from: b */
    public final int f4502b;

    /* renamed from: c */
    public HttpURLConnection f4503c;

    /* renamed from: d */
    public InputStream f4504d;

    /* renamed from: e */
    public volatile boolean f4505e;

    public C8946Fl0(C8776Ch0 c8776Ch0, int i) {
        this.f4501a = c8776Ch0;
        this.f4502b = i;
    }

    /* renamed from: c */
    public static int m2369c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: a */
    public final Class mo2370a() {
        return InputStream.class;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: b */
    public final void mo2371b() {
        InputStream inputStream = this.f4504d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f4503c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f4503c = null;
    }

    @Override // p000.InterfaceC8493yJ
    public final void cancel() {
        this.f4505e = true;
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: d */
    public final void mo2372d(EnumC10359bs1 enumC10359bs1, InterfaceC8429xJ interfaceC8429xJ) {
        C8776Ch0 c8776Ch0 = this.f4501a;
        int i = AbstractC13715wS0.f59737b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                interfaceC8429xJ.mo4095f(m2374f(c8776Ch0.m1360b(), 0, null, c8776Ch0.f2143b.mo4473a()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
                }
            } catch (IOException e) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e);
                }
                interfaceC8429xJ.mo4094c(e);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
                }
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + AbstractC13715wS0.m35396a(elapsedRealtimeNanos));
            }
            throw th;
        }
    }

    @Override // p000.InterfaceC8493yJ
    /* renamed from: e */
    public final int mo2373e() {
        return 2;
    }

    /* renamed from: f */
    public final InputStream m2374f(URL url, int i, URL url2, Map map) {
        if (i >= 5) {
            throw new HttpException(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i2 = this.f4502b;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f4503c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f4504d = this.f4503c.getInputStream();
                if (this.f4505e) {
                    return null;
                }
                int m2369c = m2369c(this.f4503c);
                int i3 = m2369c / 100;
                if (i3 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f4503c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f4504d = new C1475WE(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.f4504d = httpURLConnection2.getInputStream();
                        }
                        return this.f4504d;
                    } catch (IOException e) {
                        throw new HttpException(m2369c(httpURLConnection2), e, "Failed to obtain InputStream");
                    }
                }
                if (i3 != 3) {
                    if (m2369c == -1) {
                        throw new HttpException(m2369c, null, "Http request failed");
                    }
                    try {
                        throw new HttpException(m2369c, null, this.f4503c.getResponseMessage());
                    } catch (IOException e2) {
                        throw new HttpException(m2369c, e2, "Failed to get a response message");
                    }
                }
                String headerField = this.f4503c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new HttpException(m2369c, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    mo2371b();
                    return m2374f(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new HttpException(m2369c, e3, AbstractC8323vk.m35202m("Bad redirect url: ", headerField));
                }
            } catch (IOException e4) {
                throw new HttpException(m2369c(this.f4503c), e4, "Failed to connect or obtain data");
            }
        } catch (IOException e5) {
            throw new HttpException(0, e5, "URL.openConnection threw");
        }
    }
}
