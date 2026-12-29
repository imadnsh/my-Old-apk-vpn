package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: WO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1485WO implements WP0 {

    /* renamed from: a */
    public final C1091QM f16917a;

    /* renamed from: b */
    public final long f16918b;

    /* renamed from: c */
    public final long f16919c;

    /* renamed from: d */
    public final long f16920d;

    /* renamed from: e */
    public final long f16921e;

    /* renamed from: f */
    public final int f16922f;

    /* renamed from: g */
    public final long f16923g;

    /* renamed from: h */
    public final HashMap f16924h;

    /* renamed from: i */
    public long f16925i;

    public C1485WO() {
        C1091QM c1091qm = new C1091QM();
        m7921a(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL, "bufferForPlaybackMs", 0, "0");
        m7921a(5000, "bufferForPlaybackAfterRebufferMs", 0, "0");
        m7921a(50000, "minBufferMs", UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL, "bufferForPlaybackMs");
        m7921a(50000, "minBufferMs", 5000, "bufferForPlaybackAfterRebufferMs");
        m7921a(50000, "maxBufferMs", 50000, "minBufferMs");
        m7921a(0, "backBufferDurationMs", 0, "0");
        this.f16917a = c1091qm;
        long j = 50000;
        this.f16918b = Util.msToUs(j);
        this.f16919c = Util.msToUs(j);
        this.f16920d = Util.msToUs(UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL);
        this.f16921e = Util.msToUs(5000);
        this.f16922f = -1;
        this.f16923g = Util.msToUs(0);
        this.f16924h = new HashMap();
        this.f16925i = -1L;
    }

    /* renamed from: a */
    public static void m7921a(int i, String str, int i2, String str2) {
        Assertions.checkArgument(i >= i2, str + " cannot be less than " + str2);
    }

    /* renamed from: b */
    public final int m7922b() {
        Iterator it = this.f16924h.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((C1416VO) it.next()).f16232b;
        }
        return i;
    }

    /* renamed from: c */
    public final boolean m7923c(VP0 vp0) {
        int i;
        long j = this.f16919c;
        C1416VO c1416vo = (C1416VO) Assertions.checkNotNull((C1416VO) this.f16924h.get(vp0.f16236a));
        C1091QM c1091qm = this.f16917a;
        synchronized (c1091qm) {
            i = c1091qm.f12422d * c1091qm.f12420b;
        }
        boolean z = i >= m7922b();
        long j2 = this.f16918b;
        float f = vp0.f16238c;
        if (f > 1.0f) {
            j2 = Math.min(Util.getMediaDurationForPlayoutDuration(j2, f), j);
        }
        long max = Math.max(j2, 500000L);
        long j3 = vp0.f16237b;
        if (j3 < max) {
            c1416vo.f16231a = !z;
            if (z && j3 < 500000) {
                Log.m10132w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j3 >= j || z) {
            c1416vo.f16231a = false;
        }
        return c1416vo.f16231a;
    }

    /* renamed from: d */
    public final void m7924d() {
        if (!this.f16924h.isEmpty()) {
            this.f16917a.m6006a(m7922b());
            return;
        }
        C1091QM c1091qm = this.f16917a;
        synchronized (c1091qm) {
            if (c1091qm.f12419a) {
                c1091qm.m6006a(0);
            }
        }
    }
}
