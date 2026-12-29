package io.sentry.android.core;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.internal.util.InterfaceC6991o;
import io.sentry.profilemeasurements.C7267b;
import java.util.concurrent.ConcurrentLinkedDeque;
import p000.C7465jM;

/* renamed from: io.sentry.android.core.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7024u implements InterfaceC6991o {

    /* renamed from: a */
    public final /* synthetic */ int f48235a;

    /* renamed from: b */
    public float f48236b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: c */
    public final /* synthetic */ Object f48237c;

    public /* synthetic */ C7024u(Object obj, int i) {
        this.f48235a = i;
        this.f48237c = obj;
    }

    @Override // io.sentry.android.core.internal.util.InterfaceC6991o
    /* renamed from: c */
    public final void mo30732c(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
        switch (this.f48235a) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                System.nanoTime();
                long j5 = currentTimeMillis * C1848C.MICROS_PER_SECOND;
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() + (j2 - System.nanoTime());
                C7028w c7028w = (C7028w) this.f48237c;
                long j6 = elapsedRealtimeNanos - c7028w.f48248a;
                if (j6 >= 0) {
                    if (z2) {
                        c7028w.f48257j.addLast(new C7267b(Long.valueOf(j6), Long.valueOf(j3), j5));
                    } else if (z) {
                        c7028w.f48256i.addLast(new C7267b(Long.valueOf(j6), Long.valueOf(j3), j5));
                    }
                    if (f != this.f48236b) {
                        this.f48236b = f;
                        c7028w.f48255h.addLast(new C7267b(Long.valueOf(j6), Float.valueOf(f), j5));
                        break;
                    }
                }
                break;
            default:
                long currentTimeMillis2 = System.currentTimeMillis();
                System.nanoTime();
                long j7 = currentTimeMillis2 * C1848C.MICROS_PER_SECOND;
                long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() + (j2 - System.nanoTime());
                C7465jM c7465jM = (C7465jM) this.f48237c;
                long j8 = elapsedRealtimeNanos2 - c7465jM.f49953a;
                if (j8 >= 0) {
                    if (z2) {
                        ((ConcurrentLinkedDeque) c7465jM.f49959g).addLast(new C7267b(Long.valueOf(j8), Long.valueOf(j3), j7));
                    } else if (z) {
                        ((ConcurrentLinkedDeque) c7465jM.f49958f).addLast(new C7267b(Long.valueOf(j8), Long.valueOf(j3), j7));
                    }
                    if (f != this.f48236b) {
                        this.f48236b = f;
                        ((ConcurrentLinkedDeque) c7465jM.f49960h).addLast(new C7267b(Long.valueOf(j8), Float.valueOf(f), j7));
                        break;
                    }
                }
                break;
        }
    }
}
