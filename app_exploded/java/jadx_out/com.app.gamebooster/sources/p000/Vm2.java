package p000;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Surface;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Vm2 {

    /* renamed from: a */
    public final C10790eY0 f16473a;

    /* renamed from: b */
    public final Zm2 f16474b;

    /* renamed from: c */
    public boolean f16475c;

    /* renamed from: f */
    public long f16478f;

    /* renamed from: i */
    public boolean f16481i;

    /* renamed from: d */
    public int f16476d = 0;

    /* renamed from: e */
    public long f16477e = C1848C.TIME_UNSET;

    /* renamed from: g */
    public long f16479g = C1848C.TIME_UNSET;

    /* renamed from: h */
    public long f16480h = C1848C.TIME_UNSET;

    /* renamed from: j */
    public float f16482j = 1.0f;

    /* renamed from: k */
    public Clock f16483k = Clock.DEFAULT;

    public Vm2(Context context, C10790eY0 c10790eY0) {
        this.f16473a = c10790eY0;
        this.f16474b = new Zm2(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0111, code lost:
    
        if (r12 > 100000) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x011e, code lost:
    
        if (r29 >= r33) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0076, code lost:
    
        if ((r9 == 0 ? false : r11.f58866g[(int) ((r9 - 1) % 15)]) != false) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0128 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0129  */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m7746a(long r27, long r29, long r31, long r33, boolean r35, p000.C0098BU r36) {
        /*
            Method dump skipped, instructions count: 615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Vm2.m7746a(long, long, long, long, boolean, BU):int");
    }

    /* renamed from: b */
    public final boolean m7747b(boolean z) {
        if (z && this.f16476d == 3) {
            this.f16480h = C1848C.TIME_UNSET;
            return true;
        }
        if (this.f16480h == C1848C.TIME_UNSET) {
            return false;
        }
        if (this.f16483k.elapsedRealtime() < this.f16480h) {
            return true;
        }
        this.f16480h = C1848C.TIME_UNSET;
        return false;
    }

    /* renamed from: c */
    public final void m7748c(int i) {
        this.f16476d = Math.min(this.f16476d, i);
    }

    /* renamed from: d */
    public final void m7749d() {
        this.f16475c = true;
        this.f16478f = Util.msToUs(this.f16483k.elapsedRealtime());
        Zm2 zm2 = this.f16474b;
        zm2.f19581d = true;
        zm2.f19590m = 0L;
        zm2.f19593p = -1L;
        zm2.f19591n = -1L;
        Xm2 xm2 = zm2.f19579b;
        if (xm2 != null) {
            DisplayManager displayManager = xm2.f17989a;
            ((Ym2) Assertions.checkNotNull(zm2.f19580c)).f18814b.sendEmptyMessage(2);
            displayManager.registerDisplayListener(xm2, Util.createHandlerForCurrentLooper());
            Zm2.m9050a(xm2.f17990b, displayManager.getDisplay(0));
        }
        zm2.m9053d(false);
    }

    /* renamed from: e */
    public final void m7750e() {
        this.f16475c = false;
        this.f16480h = C1848C.TIME_UNSET;
        Zm2 zm2 = this.f16474b;
        zm2.f19581d = false;
        Xm2 xm2 = zm2.f19579b;
        if (xm2 != null) {
            xm2.f17989a.unregisterDisplayListener(xm2);
            ((Ym2) Assertions.checkNotNull(zm2.f19580c)).f18814b.sendEmptyMessage(3);
        }
        zm2.m9051b();
    }

    /* renamed from: f */
    public final void m7751f(float f) {
        Zm2 zm2 = this.f16474b;
        zm2.f19583f = f;
        C13670w80 c13670w80 = zm2.f19578a;
        c13670w80.f59547a.m35085c();
        c13670w80.f59548b.m35085c();
        c13670w80.f59549c = false;
        c13670w80.f59550d = C1848C.TIME_UNSET;
        c13670w80.f59551e = 0;
        zm2.m9052c();
    }

    /* renamed from: g */
    public final void m7752g(Surface surface) {
        Zm2 zm2 = this.f16474b;
        zm2.getClass();
        if (surface instanceof C11978lo1) {
            surface = null;
        }
        if (zm2.f19582e != surface) {
            zm2.m9051b();
            zm2.f19582e = surface;
            zm2.m9053d(true);
        }
        m7748c(1);
    }
}
