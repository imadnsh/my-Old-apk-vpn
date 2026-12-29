package p000;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.backends.okhttp3.OkHttpNetworkFetcherException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: Hd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C9039Hd1 extends Cg2 {

    /* renamed from: g */
    public final OkHttpClient f5914g;

    /* renamed from: h */
    public final ExecutorService f5915h;

    /* renamed from: i */
    public final CacheControl f5916i;

    public C9039Hd1(OkHttpClient okHttpClient) {
        ExecutorService executorService = okHttpClient.dispatcher().executorService();
        AbstractC10379bz0.m10864p(executorService, "executorService(...)");
        this.f5914g = okHttpClient;
        this.f5915h = executorService;
        this.f5916i = new CacheControl.Builder().noStore().build();
    }

    /* renamed from: t0 */
    public static final void m3242t0(C9039Hd1 c9039Hd1, Call call, Exception exc, C9568Qz0 c9568Qz0) {
        if (!call.getCanceled()) {
            c9568Qz0.m6151x(exc);
            return;
        }
        AbstractC0535I5 abstractC0535I5 = (AbstractC0535I5) c9568Qz0.f12837a;
        abstractC0535I5.m3421g().mo3612f((InterfaceC13623vs1) abstractC0535I5.f6184e, "NetworkFetchProducer");
        ((AbstractC7491jm) abstractC0535I5.f6181b).m31766c();
    }

    /* renamed from: u0 */
    public static final IOException m3243u0(C9039Hd1 c9039Hd1, String str, Response response) {
        Response networkResponse = response.networkResponse();
        if (networkResponse != null) {
            networkResponse.code();
        }
        Response networkResponse2 = response.networkResponse();
        if (networkResponse2 != null) {
            networkResponse2.headers();
        }
        return new IOException(str, new OkHttpNetworkFetcherException());
    }

    @Override // p000.Cg2
    /* renamed from: H */
    public final AbstractC0535I5 mo1355H(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
        AbstractC10379bz0.m10865q(interfaceC13623vs1, "context");
        return new C8985Gd1(abstractC7491jm, interfaceC13623vs1);
    }

    @Override // p000.Cg2
    /* renamed from: P */
    public final Map mo1357P(AbstractC0535I5 abstractC0535I5, int i) {
        C8985Gd1 c8985Gd1 = (C8985Gd1) abstractC0535I5;
        AbstractC10379bz0.m10865q(c8985Gd1, "fetchState");
        return AbstractC10949fW0.m29437j0(new Pair("queue_time", String.valueOf(c8985Gd1.f5151h - c8985Gd1.f5150g)), new Pair("fetch_time", String.valueOf(c8985Gd1.f5152i - c8985Gd1.f5151h)), new Pair("total_time", String.valueOf(c8985Gd1.f5152i - c8985Gd1.f5150g)), new Pair("image_size", String.valueOf(i)));
    }

    @Override // p000.Cg2
    /* renamed from: f0 */
    public final void mo1358f0(AbstractC0535I5 abstractC0535I5) {
        C8985Gd1 c8985Gd1 = (C8985Gd1) abstractC0535I5;
        AbstractC10379bz0.m10865q(c8985Gd1, "fetchState");
        c8985Gd1.f5152i = SystemClock.elapsedRealtime();
    }

    @Override // p000.Cg2
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public void mo1356K(C8985Gd1 c8985Gd1, C9568Qz0 c9568Qz0) {
        AbstractC10379bz0.m10865q(c8985Gd1, "fetchState");
        c8985Gd1.f5150g = SystemClock.elapsedRealtime();
        InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) c8985Gd1.f6184e;
        Uri uri = ((C0249Dm) interfaceC13623vs1).f2887a.f6636b;
        AbstractC10379bz0.m10864p(uri, "getUri(...)");
        try {
            Request.Builder builder = new Request.Builder().url(uri.toString()).get();
            CacheControl cacheControl = this.f5916i;
            if (cacheControl != null) {
                builder.cacheControl(cacheControl);
            }
            C8464xs c8464xs = ((C0249Dm) interfaceC13623vs1).f2887a.f6644j;
            if (c8464xs != null) {
                C13497v42 c13497v42 = C8464xs.f60699c;
                builder.addHeader("Range", String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{TA1.m6946d(c8464xs.f60700a), TA1.m6946d(c8464xs.f60701b)}, 2)));
            }
            Request build = builder.build();
            AbstractC10379bz0.m10864p(build, "build(...)");
            m3245w0(c8985Gd1, c9568Qz0, build);
        } catch (Exception e) {
            c9568Qz0.m6151x(e);
        }
    }

    /* renamed from: w0 */
    public final void m3245w0(C8985Gd1 c8985Gd1, C9568Qz0 c9568Qz0, Request request) {
        AbstractC10379bz0.m10865q(c8985Gd1, "fetchState");
        AbstractC10379bz0.m10865q(request, "request");
        Call newCall = this.f5914g.newCall(request);
        ((C0249Dm) ((InterfaceC13623vs1) c8985Gd1.f6184e)).m1589a(new C8784Cl0(2, newCall, this));
        newCall.enqueue(new C7473jU(c8985Gd1, this, c9568Qz0, 25));
    }
}
