package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: rc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8036rc extends Drawable implements Animatable, InterfaceC1558XW {

    /* renamed from: p */
    public static final TA1 f56232p = new TA1(12);

    /* renamed from: a */
    public final C1303Tc f56233a;

    /* renamed from: b */
    public final C8069rw f56234b;

    /* renamed from: c */
    public volatile boolean f56235c;

    /* renamed from: d */
    public long f56236d;

    /* renamed from: e */
    public long f56237e;

    /* renamed from: f */
    public long f56238f;

    /* renamed from: g */
    public int f56239g;

    /* renamed from: h */
    public long f56240h;

    /* renamed from: i */
    public long f56241i;

    /* renamed from: j */
    public int f56242j;

    /* renamed from: l */
    public int f56244l;

    /* renamed from: n */
    public C10168aj0 f56246n;

    /* renamed from: k */
    public final long f56243k = 8;

    /* renamed from: m */
    public volatile TA1 f56245m = f56232p;

    /* renamed from: o */
    public final RunnableC1464W3 f56247o = new RunnableC1464W3(this, 5);

    public C8036rc(C1303Tc c1303Tc) {
        this.f56233a = c1303Tc;
        this.f56234b = new C8069rw(c1303Tc);
    }

    @Override // p000.InterfaceC1558XW
    /* renamed from: a */
    public final void mo8220a() {
        C1303Tc c1303Tc = this.f56233a;
        if (c1303Tc != null) {
            c1303Tc.f14837a.m33962a();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        long j;
        C8097sN c8097sN;
        InterfaceC8593zo interfaceC8593zo;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.f56233a == null || this.f56234b == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long max = this.f56235c ? uptimeMillis - this.f56236d : (long) Math.max(this.f56237e, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        C8069rw c8069rw = this.f56234b;
        AbstractC10379bz0.m10862n(c8069rw);
        C1303Tc c1303Tc = (C1303Tc) c8069rw.f56560c;
        long m33999f = c8069rw.m33999f();
        int i = 0;
        if (m33999f == 0) {
            long j2 = 0;
            while (true) {
                j2 += c1303Tc.m7032b(i);
                int i2 = i + 1;
                if (0 < j2) {
                    break;
                } else {
                    i = i2;
                }
            }
        } else if (c1303Tc.m7033c() != 0 && max / m33999f >= c1303Tc.m7033c()) {
            i = -1;
        } else {
            long j3 = 0;
            while (true) {
                j3 += c1303Tc.m7032b(i);
                int i3 = i + 1;
                if (max % m33999f < j3) {
                    break;
                } else {
                    i = i3;
                }
            }
        }
        if (i == -1) {
            C1303Tc c1303Tc2 = this.f56233a;
            AbstractC10379bz0.m10862n(c1303Tc2);
            i = c1303Tc2.m7031a() - 1;
            this.f56245m.getClass();
            this.f56235c = false;
        } else if (i == 0 && this.f56239g != -1 && uptimeMillis >= this.f56238f) {
            this.f56245m.getClass();
        }
        C1303Tc c1303Tc3 = this.f56233a;
        AbstractC10379bz0.m10862n(c1303Tc3);
        c1303Tc3.f14841e = c1303Tc3.f14838b.now();
        C8061ro c8061ro = c1303Tc3.f14837a;
        boolean m33964c = c8061ro.m33964c(canvas, i, 0);
        if (!c8061ro.f56462e && (c8097sN = c8061ro.f56464g) != null && (interfaceC8593zo = c8061ro.f56463f) != null) {
            interfaceC8593zo.mo6446c(c8097sN, c8061ro.f56459b, c8061ro, i);
        }
        boolean z = m33964c;
        c1303Tc3.m7034d();
        if (z) {
            this.f56245m.getClass();
            this.f56239g = i;
        }
        if (!z) {
            this.f56244l++;
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35066l(C8036rc.class, "Dropped a frame. Count: %s", Integer.valueOf(this.f56244l));
            }
        }
        long uptimeMillis2 = SystemClock.uptimeMillis();
        if (this.f56235c) {
            C8069rw c8069rw2 = this.f56234b;
            AbstractC10379bz0.m10862n(c8069rw2);
            long j4 = uptimeMillis2 - this.f56236d;
            C1303Tc c1303Tc4 = (C1303Tc) c8069rw2.f56560c;
            long m33999f2 = c8069rw2.m33999f();
            long j5 = 0;
            if (m33999f2 != 0 && (c1303Tc4.m7033c() == 0 || j4 / m33999f2 < c1303Tc4.m7033c())) {
                long j6 = j4 % m33999f2;
                int m7031a = c1303Tc4.m7031a();
                for (int i4 = 0; i4 < m7031a && j5 <= j6; i4++) {
                    j5 += c1303Tc4.m7032b(i4);
                }
                j = j4 + (j5 - j6);
            } else {
                j = -1;
            }
            if (j != -1) {
                long j7 = this.f56236d + j + this.f56243k;
                this.f56238f = j7;
                scheduleSelf(this.f56247o, j7);
            } else {
                this.f56245m.getClass();
                this.f56235c = false;
            }
        }
        this.f56237e = max;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        C1303Tc c1303Tc = this.f56233a;
        return c1303Tc != null ? c1303Tc.f14837a.f56469l : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        C1303Tc c1303Tc = this.f56233a;
        return c1303Tc != null ? c1303Tc.f14837a.f56468k : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f56235c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "bounds");
        super.onBoundsChange(rect);
        C1303Tc c1303Tc = this.f56233a;
        if (c1303Tc != null) {
            C8061ro c8061ro = c1303Tc.f14837a;
            c8061ro.f56467j = rect;
            C8112sc c8112sc = c8061ro.f56461d;
            C8183tc c8183tc = (C8183tc) c8112sc.f57089c;
            if (!C8183tc.m34662a(c8183tc.f57843c, rect).equals(c8183tc.f57844d)) {
                c8183tc = new C8183tc(c8183tc.f57841a, c8183tc.f57842b, rect, c8183tc.f57848h);
            }
            if (c8183tc != ((C8183tc) c8112sc.f57089c)) {
                c8112sc.f57089c = c8183tc;
                c8112sc.f57090d = new C12273ne0(c8183tc, c8112sc.f57087a, (C13132sr2) c8112sc.f57091e);
            }
            c8061ro.m33965d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        if (this.f56235c) {
            return false;
        }
        long j = i;
        if (this.f56237e == j) {
            return false;
        }
        this.f56237e = j;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f56246n == null) {
            this.f56246n = new C10168aj0();
        }
        C10168aj0 c10168aj0 = this.f56246n;
        AbstractC10379bz0.m10862n(c10168aj0);
        c10168aj0.f20288a = i;
        C1303Tc c1303Tc = this.f56233a;
        if (c1303Tc != null) {
            c1303Tc.f14837a.f56466i.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f56246n == null) {
            this.f56246n = new C10168aj0();
        }
        C10168aj0 c10168aj0 = this.f56246n;
        AbstractC10379bz0.m10862n(c10168aj0);
        c10168aj0.f20292e = colorFilter;
        c10168aj0.f20289b = colorFilter != null;
        C1303Tc c1303Tc = this.f56233a;
        if (c1303Tc != null) {
            c1303Tc.f14837a.f56466i.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        C1303Tc c1303Tc;
        if (this.f56235c || (c1303Tc = this.f56233a) == null || c1303Tc.m7031a() <= 1) {
            return;
        }
        this.f56235c = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = uptimeMillis - this.f56240h;
        this.f56236d = j;
        this.f56238f = j;
        this.f56237e = uptimeMillis - this.f56241i;
        this.f56239g = this.f56242j;
        invalidateSelf();
        this.f56245m.getClass();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f56235c) {
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f56240h = uptimeMillis - this.f56236d;
            this.f56241i = uptimeMillis - this.f56237e;
            this.f56242j = this.f56239g;
            this.f56235c = false;
            this.f56236d = 0L;
            this.f56238f = 0L;
            this.f56237e = -1L;
            this.f56239g = -1;
            unscheduleSelf(this.f56247o);
            this.f56245m.getClass();
        }
    }
}
