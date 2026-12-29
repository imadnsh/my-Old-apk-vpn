package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemClock;
import com.google.android.gms.internal.playcore_hsdp.zzf;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: sB2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13029sB2 implements InterfaceC12706qC2 {

    /* renamed from: a */
    public final Context f56792a;

    /* renamed from: b */
    public final GB2 f56793b;

    /* renamed from: c */
    public final ConcurrentHashMap f56794c = new ConcurrentHashMap();

    /* renamed from: d */
    public BinderC12048mB2 f56795d;

    public C13029sB2(Context context, Intent intent) {
        this.f56792a = context;
        if (!zzf.zza(context)) {
            throw new IllegalStateException("HSDP service is not available.");
        }
        this.f56793b = new GB2(context.getApplicationContext(), "HsdpService", intent, new C13750wg1());
    }

    /* renamed from: b */
    public static void m34137b(C13029sB2 c13029sB2, String str, int i, Runnable runnable) {
        ((Handler) c13029sB2.f56793b.f4824a.zza()).post(new RunnableC12211nB2(c13029sB2, str, i, runnable, 1));
    }

    /* renamed from: a */
    public final void m34138a(String str, String str2, IBinder iBinder, int i, int i2, boolean z, InterfaceC12786ql0 interfaceC12786ql0) {
        C13844xB2 c13844xB2 = (C13844xB2) this.f56794c.putIfAbsent(str, new C13844xB2(str, interfaceC12786ql0));
        if (c13844xB2 != null) {
            c13844xB2.f60207b = interfaceC12786ql0;
        }
        Bundle bundle = new Bundle();
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i);
        bundle.putInt("clientWindowHeightPx", i2);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        bundle.putBoolean("autoTrigger", z);
        this.f56793b.m2505a(new RunnableC0863Mu(6, this, str, str2, bundle, false));
    }
}
