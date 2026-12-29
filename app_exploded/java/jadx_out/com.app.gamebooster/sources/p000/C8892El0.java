package p000;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.safedk.android.internal.C5651d;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* renamed from: El0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8892El0 extends Cg2 {

    /* renamed from: g */
    public final int f3682g;

    /* renamed from: h */
    public final ExecutorService f3683h;

    /* renamed from: i */
    public final RealtimeSinceBootClock f3684i;

    public C8892El0(int i) {
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.get();
        this.f3683h = Executors.newFixedThreadPool(3);
        this.f3684i = realtimeSinceBootClock;
        this.f3682g = i;
    }

    @Override // p000.Cg2
    /* renamed from: H */
    public final AbstractC0535I5 mo1355H(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        return new C8838Dl0(abstractC7491jm, interfaceC13623vs1);
    }

    @Override // p000.Cg2
    /* renamed from: K */
    public final void mo1356K(AbstractC0535I5 abstractC0535I5, C9568Qz0 c9568Qz0) {
        C8838Dl0 c8838Dl0 = (C8838Dl0) abstractC0535I5;
        c8838Dl0.f2879g = this.f3684i.now();
        Future<?> submit = this.f3683h.submit(new RunnableC8478y4(this, c8838Dl0, c9568Qz0, 4));
        ((C0249Dm) ((InterfaceC13623vs1) c8838Dl0.f6184e)).m1589a(new C8784Cl0(0, submit, c9568Qz0));
    }

    @Override // p000.Cg2
    /* renamed from: P */
    public final Map mo1357P(AbstractC0535I5 abstractC0535I5, int i) {
        C8838Dl0 c8838Dl0 = (C8838Dl0) abstractC0535I5;
        HashMap hashMap = new HashMap(4);
        hashMap.put("queue_time", Long.toString(c8838Dl0.f2880h - c8838Dl0.f2879g));
        hashMap.put("fetch_time", Long.toString(c8838Dl0.f2881i - c8838Dl0.f2880h));
        hashMap.put("total_time", Long.toString(c8838Dl0.f2881i - c8838Dl0.f2879g));
        hashMap.put("image_size", Integer.toString(i));
        return hashMap;
    }

    @Override // p000.Cg2
    /* renamed from: f0 */
    public final void mo1358f0(AbstractC0535I5 abstractC0535I5) {
        ((C8838Dl0) abstractC0535I5).f2881i = this.f3684i.now();
    }

    /* renamed from: t0 */
    public final HttpURLConnection m1968t0(Uri uri, int i) {
        URL url;
        String format;
        Uri uri2 = Ck2.f2204a;
        if (uri == null) {
            url = null;
        } else {
            try {
                url = new URL(uri.toString());
            } catch (MalformedURLException e) {
                throw new RuntimeException(e);
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f3682g);
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            return httpURLConnection;
        }
        if (responseCode != 307 && responseCode != 308) {
            switch (responseCode) {
                case C5651d.f40912a /* 300 */:
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    httpURLConnection.disconnect();
                    throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
            }
        }
        String headerField = httpURLConnection.getHeaderField("Location");
        httpURLConnection.disconnect();
        Uri parse = headerField != null ? Uri.parse(headerField) : null;
        String scheme = uri.getScheme();
        if (i > 0 && parse != null && !C90.m1112y(parse.getScheme(), scheme)) {
            return m1968t0(parse, i - 1);
        }
        if (i == 0) {
            String uri3 = uri.toString();
            Locale.getDefault();
            format = "URL " + uri3 + " follows too many redirects";
        } else {
            format = String.format(Locale.getDefault(), "URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode));
        }
        throw new IOException(format);
    }
}
