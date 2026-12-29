package p000;

import com.ironsource.C3335Cc;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* renamed from: vD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13523vD1 {

    /* renamed from: a */
    public final Dh2 f58915a;

    /* renamed from: b */
    public final Request f58916b;

    /* renamed from: c */
    public OkHttpClient f58917c;

    /* renamed from: d */
    public Call f58918d;

    /* renamed from: e */
    public O02 f58919e;

    /* renamed from: f */
    public String f58920f;

    public C13523vD1(Request request, Dh2 dh2) {
        TimeUnit.SECONDS.toMillis(3L);
        if (C3335Cc.f28222a.equals(request.method())) {
            this.f58916b = request;
            this.f58915a = dh2;
        } else {
            throw new IllegalArgumentException("Request must be GET: " + request.method());
        }
    }

    /* renamed from: a */
    public static void m35098a(C13523vD1 c13523vD1) {
        Dh2 dh2 = c13523vD1.f58915a;
        if (!Thread.currentThread().isInterrupted() && !c13523vD1.f58918d.getCanceled()) {
            dh2.getClass();
        }
        dh2.getClass();
        Call call = c13523vD1.f58918d;
        if (call == null || call.getCanceled()) {
            return;
        }
        c13523vD1.f58918d.cancel();
    }
}
