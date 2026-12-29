package p000;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Bi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8724Bi0 implements InterfaceC13266ti0 {

    /* renamed from: z */
    public static final C8670Ai0 f1223z = new C8670Ai0();

    /* renamed from: b */
    public final AbstractC0433GW f1224b;

    /* renamed from: c */
    public final C8397wu f1225c;

    /* renamed from: d */
    public final Rn2 f1226d;

    /* renamed from: e */
    public final Resources f1227e;

    /* renamed from: f */
    public final Rect f1228f;

    /* renamed from: g */
    public Paint f1229g;

    /* renamed from: h */
    public int f1230h;

    /* renamed from: i */
    public int f1231i;

    /* renamed from: j */
    public long f1232j;

    /* renamed from: k */
    public boolean f1233k;

    /* renamed from: l */
    public boolean f1234l;

    /* renamed from: m */
    public boolean f1235m;

    /* renamed from: n */
    public int f1236n;

    /* renamed from: o */
    public int f1237o;

    /* renamed from: p */
    public float f1238p;

    /* renamed from: q */
    public boolean f1239q;

    /* renamed from: r */
    public float f1240r;

    /* renamed from: s */
    public float f1241s;

    /* renamed from: t */
    public float f1242t;

    /* renamed from: u */
    public float f1243u;

    /* renamed from: v */
    public long f1244v;

    /* renamed from: w */
    public long f1245w;

    /* renamed from: x */
    public float f1246x;

    /* renamed from: y */
    public float f1247y;

    public C8724Bi0(AbstractC0433GW abstractC0433GW) {
        C8397wu c8397wu = new C8397wu();
        C8333vu c8333vu = new C8333vu();
        this.f1224b = abstractC0433GW;
        this.f1225c = c8397wu;
        Rn2 rn2 = new Rn2(abstractC0433GW, c8397wu, c8333vu);
        this.f1226d = rn2;
        this.f1227e = abstractC0433GW.getResources();
        this.f1228f = new Rect();
        abstractC0433GW.addView(rn2);
        rn2.setClipBounds(null);
        this.f1232j = 0L;
        View.generateViewId();
        this.f1236n = 3;
        this.f1237o = 0;
        this.f1238p = 1.0f;
        this.f1240r = 1.0f;
        this.f1241s = 1.0f;
        long j = C8604zz.f62149b;
        this.f1244v = j;
        this.f1245w = j;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: A */
    public final void mo718A(float f) {
        this.f1247y = f;
        this.f1226d.setRotation(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: B */
    public final void mo719B(Outline outline, long j) {
        Rn2 rn2 = this.f1226d;
        rn2.f13360e = outline;
        rn2.invalidateOutline();
        if ((this.f1235m || rn2.getClipToOutline()) && outline != null) {
            rn2.setClipToOutline(true);
            if (this.f1235m) {
                this.f1235m = false;
                this.f1233k = true;
            }
        }
        this.f1234l = outline != null;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: C */
    public final void mo720C(InterfaceC8202tu interfaceC8202tu) {
        Rect rect;
        boolean z = this.f1233k;
        Rn2 rn2 = this.f1226d;
        if (z) {
            if ((this.f1235m || rn2.getClipToOutline()) && !this.f1234l) {
                rect = this.f1228f;
                rect.left = 0;
                rect.top = 0;
                rect.right = rn2.getWidth();
                rect.bottom = rn2.getHeight();
            } else {
                rect = null;
            }
            rn2.setClipBounds(rect);
        }
        if (AbstractC6476e8.m29000a(interfaceC8202tu).isHardwareAccelerated()) {
            this.f1224b.m2650a(interfaceC8202tu, rn2, rn2.getDrawingTime());
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: D */
    public final void mo721D(float f) {
        this.f1241s = f;
        this.f1226d.setScaleY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: E */
    public final void mo722E(long j) {
        long j2 = 9223372034707292159L & j;
        Rn2 rn2 = this.f1226d;
        if (j2 != 9205357640488583168L) {
            this.f1239q = false;
            rn2.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            rn2.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                rn2.resetPivot();
                return;
            }
            this.f1239q = true;
            rn2.setPivotX(((int) (this.f1232j >> 32)) / 2.0f);
            rn2.setPivotY(((int) (this.f1232j & 4294967295L)) / 2.0f);
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: F */
    public final void mo723F(float f) {
        this.f1238p = f;
        this.f1226d.setAlpha(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: G */
    public final float mo724G() {
        return this.f1242t;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: H */
    public final float mo725H() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: I */
    public final void mo726I() {
        this.f1226d.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: J */
    public final float mo727J() {
        return this.f1246x;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: K */
    public final void mo728K(int i) {
        this.f1237o = i;
        m732O();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: L */
    public final float mo729L() {
        return this.f1243u;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: M */
    public final float mo730M() {
        return this.f1241s;
    }

    /* renamed from: N */
    public final void m731N(int i) {
        Rn2 rn2 = this.f1226d;
        boolean z = true;
        if (i == 1) {
            rn2.setLayerType(2, this.f1229g);
        } else if (i == 2) {
            rn2.setLayerType(0, this.f1229g);
            z = false;
        } else {
            rn2.setLayerType(0, this.f1229g);
        }
        rn2.setCanUseCompositingLayer$ui_graphics(z);
    }

    /* renamed from: O */
    public final void m732O() {
        int i = this.f1237o;
        if (i != 1 && this.f1236n == 3) {
            m731N(i);
        } else {
            m731N(1);
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: a */
    public final float mo733a() {
        return this.f1238p;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: b */
    public final void mo734b(float f) {
        this.f1242t = f;
        this.f1226d.setTranslationY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: c */
    public final void mo735c(int i) {
        this.f1236n = i;
        Paint paint = this.f1229g;
        if (paint == null) {
            paint = new Paint();
            this.f1229g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(AbstractC13426uh0.m34956U(i)));
        m732O();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: d */
    public final void mo736d() {
        this.f1224b.removeViewInLayout(this.f1226d);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: e */
    public final int mo737e() {
        return this.f1237o;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: f */
    public final AbstractC0262Dz mo738f() {
        return null;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: g */
    public final void mo739g(int i, int i2, long j) {
        boolean m2832a = C9024Gx0.m2832a(this.f1232j, j);
        Rn2 rn2 = this.f1226d;
        if (m2832a) {
            int i3 = this.f1230h;
            if (i3 != i) {
                rn2.offsetLeftAndRight(i - i3);
            }
            int i4 = this.f1231i;
            if (i4 != i2) {
                rn2.offsetTopAndBottom(i2 - i4);
            }
        } else {
            if (this.f1235m || rn2.getClipToOutline()) {
                this.f1233k = true;
            }
            int i5 = (int) (j >> 32);
            int i6 = (int) (4294967295L & j);
            rn2.layout(i, i2, i + i5, i2 + i6);
            this.f1232j = j;
            if (this.f1239q) {
                rn2.setPivotX(i5 / 2.0f);
                rn2.setPivotY(i6 / 2.0f);
            }
        }
        this.f1230h = i;
        this.f1231i = i2;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: h */
    public final float mo740h() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: j */
    public final float mo741j() {
        return this.f1247y;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: k */
    public final long mo742k() {
        return this.f1244v;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: l */
    public final void mo743l() {
        this.f1226d.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: m */
    public final long mo744m() {
        return this.f1245w;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: n */
    public final void mo745n(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1244v = j;
            this.f1226d.setOutlineAmbientShadowColor(AbstractC14007yB2.m36023a0(j));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: o */
    public final void mo746o() {
        Paint paint = this.f1229g;
        if (paint == null) {
            paint = new Paint();
            this.f1229g = paint;
        }
        paint.setColorFilter(null);
        m732O();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: p */
    public final void mo747p(float f) {
        this.f1240r = f;
        this.f1226d.setScaleX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: q */
    public final float mo748q() {
        return this.f1226d.getCameraDistance() / this.f1227e.getDisplayMetrics().densityDpi;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: r */
    public final void mo749r(boolean z) {
        boolean z2 = false;
        this.f1235m = z && !this.f1234l;
        this.f1233k = true;
        if (z && this.f1234l) {
            z2 = true;
        }
        this.f1226d.setClipToOutline(z2);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: s */
    public final void mo750s(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0, C12940ri0 c12940ri0, C8150t7 c8150t7) {
        Rn2 rn2 = this.f1226d;
        ViewParent parent = rn2.getParent();
        AbstractC0433GW abstractC0433GW = this.f1224b;
        if (parent == null) {
            abstractC0433GW.addView(rn2);
        }
        rn2.f13362g = interfaceC2015cR;
        rn2.f13363h = enumC10270bJ0;
        rn2.f13364i = c8150t7;
        rn2.f13365j = c12940ri0;
        if (rn2.isAttachedToWindow()) {
            rn2.setVisibility(4);
            rn2.setVisibility(0);
            try {
                C8397wu c8397wu = this.f1225c;
                C8670Ai0 c8670Ai0 = f1223z;
                C6413d8 c6413d8 = c8397wu.f60008a;
                Canvas canvas = c6413d8.f43164a;
                c6413d8.f43164a = c8670Ai0;
                abstractC0433GW.m2650a(c6413d8, rn2, rn2.getDrawingTime());
                c8397wu.f60008a.f43164a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: t */
    public final void mo751t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1245w = j;
            this.f1226d.setOutlineSpotShadowColor(AbstractC14007yB2.m36023a0(j));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: u */
    public final Matrix mo752u() {
        return this.f1226d.getMatrix();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: v */
    public final void mo753v(float f) {
        this.f1226d.setCameraDistance(f * this.f1227e.getDisplayMetrics().densityDpi);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: w */
    public final void mo754w(float f) {
        this.f1246x = f;
        this.f1226d.setRotationX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: x */
    public final int mo755x() {
        return this.f1236n;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: y */
    public final float mo756y() {
        return this.f1240r;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: z */
    public final void mo757z(float f) {
        this.f1243u = f;
        this.f1226d.setElevation(f);
    }
}
