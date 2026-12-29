package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: xi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13918xi0 implements InterfaceC13266ti0 {

    /* renamed from: z */
    public static final AtomicBoolean f60522z = new AtomicBoolean(true);

    /* renamed from: b */
    public final C8397wu f60523b;

    /* renamed from: c */
    public final C8333vu f60524c;

    /* renamed from: d */
    public final RenderNode f60525d;

    /* renamed from: e */
    public long f60526e;

    /* renamed from: f */
    public Paint f60527f;

    /* renamed from: g */
    public Matrix f60528g;

    /* renamed from: h */
    public boolean f60529h;

    /* renamed from: i */
    public long f60530i;

    /* renamed from: j */
    public int f60531j;

    /* renamed from: k */
    public int f60532k;

    /* renamed from: l */
    public float f60533l;

    /* renamed from: m */
    public boolean f60534m;

    /* renamed from: n */
    public float f60535n;

    /* renamed from: o */
    public float f60536o;

    /* renamed from: p */
    public float f60537p;

    /* renamed from: q */
    public float f60538q;

    /* renamed from: r */
    public long f60539r;

    /* renamed from: s */
    public long f60540s;

    /* renamed from: t */
    public float f60541t;

    /* renamed from: u */
    public float f60542u;

    /* renamed from: v */
    public float f60543v;

    /* renamed from: w */
    public boolean f60544w;

    /* renamed from: x */
    public boolean f60545x;

    /* renamed from: y */
    public boolean f60546y;

    public C13918xi0(AndroidComposeView androidComposeView, C8397wu c8397wu, C8333vu c8333vu) {
        this.f60523b = c8397wu;
        this.f60524c = c8333vu;
        RenderNode create = RenderNode.create("Compose", androidComposeView);
        this.f60525d = create;
        this.f60526e = 0L;
        this.f60530i = 0L;
        if (f60522z.getAndSet(false)) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                QG1.m5997c(create, QG1.m5995a(create));
                QG1.m5998d(create, QG1.m5996b(create));
            }
            PG1.m5577a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        m35829O(0);
        this.f60531j = 0;
        this.f60532k = 3;
        this.f60533l = 1.0f;
        this.f60535n = 1.0f;
        this.f60536o = 1.0f;
        long j = C8604zz.f62149b;
        this.f60539r = j;
        this.f60540s = j;
        this.f60543v = 8.0f;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: A */
    public final void mo718A(float f) {
        this.f60542u = f;
        this.f60525d.setRotation(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: B */
    public final void mo719B(Outline outline, long j) {
        this.f60530i = j;
        this.f60525d.setOutline(outline);
        this.f60529h = outline != null;
        m35828N();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: C */
    public final void mo720C(InterfaceC8202tu interfaceC8202tu) {
        DisplayListCanvas m29000a = AbstractC6476e8.m29000a(interfaceC8202tu);
        AbstractC10379bz0.m10863o(m29000a, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        m29000a.drawRenderNode(this.f60525d);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: D */
    public final void mo721D(float f) {
        this.f60536o = f;
        this.f60525d.setScaleY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: E */
    public final void mo722E(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.f60534m = true;
            this.f60525d.setPivotX(((int) (this.f60526e >> 32)) / 2.0f);
            this.f60525d.setPivotY(((int) (4294967295L & this.f60526e)) / 2.0f);
        } else {
            this.f60534m = false;
            this.f60525d.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.f60525d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: F */
    public final void mo723F(float f) {
        this.f60533l = f;
        this.f60525d.setAlpha(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: G */
    public final float mo724G() {
        return this.f60537p;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: H */
    public final float mo725H() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: I */
    public final void mo726I() {
        this.f60525d.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: J */
    public final float mo727J() {
        return this.f60541t;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: K */
    public final void mo728K(int i) {
        this.f60531j = i;
        m35830P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: L */
    public final float mo729L() {
        return this.f60538q;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: M */
    public final float mo730M() {
        return this.f60536o;
    }

    /* renamed from: N */
    public final void m35828N() {
        boolean z = this.f60544w;
        boolean z2 = false;
        boolean z3 = z && !this.f60529h;
        if (z && this.f60529h) {
            z2 = true;
        }
        if (z3 != this.f60545x) {
            this.f60545x = z3;
            this.f60525d.setClipToBounds(z3);
        }
        if (z2 != this.f60546y) {
            this.f60546y = z2;
            this.f60525d.setClipToOutline(z2);
        }
    }

    /* renamed from: O */
    public final void m35829O(int i) {
        RenderNode renderNode = this.f60525d;
        if (i == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f60527f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f60527f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f60527f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* renamed from: P */
    public final void m35830P() {
        int i = this.f60531j;
        if (i != 1 && this.f60532k == 3) {
            m35829O(i);
        } else {
            m35829O(1);
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: a */
    public final float mo733a() {
        return this.f60533l;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: b */
    public final void mo734b(float f) {
        this.f60537p = f;
        this.f60525d.setTranslationY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: c */
    public final void mo735c(int i) {
        if (this.f60532k == i) {
            return;
        }
        this.f60532k = i;
        Paint paint = this.f60527f;
        if (paint == null) {
            paint = new Paint();
            this.f60527f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(AbstractC13426uh0.m34956U(i)));
        m35830P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: d */
    public final void mo736d() {
        PG1.m5577a(this.f60525d);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: e */
    public final int mo737e() {
        return this.f60531j;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: f */
    public final AbstractC0262Dz mo738f() {
        return null;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: g */
    public final void mo739g(int i, int i2, long j) {
        int i3 = (int) (j >> 32);
        int i4 = (int) (4294967295L & j);
        this.f60525d.setLeftTopRightBottom(i, i2, i + i3, i2 + i4);
        if (C9024Gx0.m2832a(this.f60526e, j)) {
            return;
        }
        if (this.f60534m) {
            this.f60525d.setPivotX(i3 / 2.0f);
            this.f60525d.setPivotY(i4 / 2.0f);
        }
        this.f60526e = j;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: h */
    public final float mo740h() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: i */
    public final boolean mo34735i() {
        return this.f60525d.isValid();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: j */
    public final float mo741j() {
        return this.f60542u;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: k */
    public final long mo742k() {
        return this.f60539r;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: l */
    public final void mo743l() {
        this.f60525d.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: m */
    public final long mo744m() {
        return this.f60540s;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: n */
    public final void mo745n(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f60539r = j;
            QG1.m5997c(this.f60525d, AbstractC14007yB2.m36023a0(j));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: o */
    public final void mo746o() {
        m35830P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: p */
    public final void mo747p(float f) {
        this.f60535n = f;
        this.f60525d.setScaleX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: q */
    public final float mo748q() {
        return this.f60543v;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: r */
    public final void mo749r(boolean z) {
        this.f60544w = z;
        m35828N();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: s */
    public final void mo750s(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0, C12940ri0 c12940ri0, C8150t7 c8150t7) {
        Canvas start = this.f60525d.start(Math.max((int) (this.f60526e >> 32), (int) (this.f60530i >> 32)), Math.max((int) (this.f60526e & 4294967295L), (int) (this.f60530i & 4294967295L)));
        try {
            C6413d8 c6413d8 = this.f60523b.f60008a;
            Canvas canvas = c6413d8.f43164a;
            c6413d8.f43164a = start;
            C8333vu c8333vu = this.f60524c;
            C0495HS c0495hs = c8333vu.f59386b;
            long m2931c0 = H02.m2931c0(this.f60526e);
            C8266uu c8266uu = ((C8333vu) c0495hs.f5795c).f59385a;
            InterfaceC2015cR interfaceC2015cR2 = c8266uu.f58705a;
            EnumC10270bJ0 enumC10270bJ02 = c8266uu.f58706b;
            InterfaceC8202tu m3155B = c0495hs.m3155B();
            long m3158G = c0495hs.m3158G();
            C12940ri0 c12940ri02 = (C12940ri0) c0495hs.f5794b;
            c0495hs.m3170T(interfaceC2015cR);
            c0495hs.m3171U(enumC10270bJ0);
            c0495hs.m3169S(c6413d8);
            c0495hs.m3172V(m2931c0);
            c0495hs.f5794b = c12940ri0;
            c6413d8.mo28761n();
            try {
                c8150t7.invoke(c8333vu);
                c6413d8.mo28755h();
                c0495hs.m3170T(interfaceC2015cR2);
                c0495hs.m3171U(enumC10270bJ02);
                c0495hs.m3169S(m3155B);
                c0495hs.m3172V(m3158G);
                c0495hs.f5794b = c12940ri02;
                c6413d8.f43164a = canvas;
                this.f60525d.end(start);
            } catch (Throwable th) {
                c6413d8.mo28755h();
                C0495HS c0495hs2 = c8333vu.f59386b;
                c0495hs2.m3170T(interfaceC2015cR2);
                c0495hs2.m3171U(enumC10270bJ02);
                c0495hs2.m3169S(m3155B);
                c0495hs2.m3172V(m3158G);
                c0495hs2.f5794b = c12940ri02;
                throw th;
            }
        } catch (Throwable th2) {
            this.f60525d.end(start);
            throw th2;
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: t */
    public final void mo751t(long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f60540s = j;
            QG1.m5998d(this.f60525d, AbstractC14007yB2.m36023a0(j));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: u */
    public final Matrix mo752u() {
        Matrix matrix = this.f60528g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f60528g = matrix;
        }
        this.f60525d.getMatrix(matrix);
        return matrix;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: v */
    public final void mo753v(float f) {
        this.f60543v = f;
        this.f60525d.setCameraDistance(-f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: w */
    public final void mo754w(float f) {
        this.f60541t = f;
        this.f60525d.setRotationX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: x */
    public final int mo755x() {
        return this.f60532k;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: y */
    public final float mo756y() {
        return this.f60535n;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: z */
    public final void mo757z(float f) {
        this.f60538q = f;
        this.f60525d.setElevation(f);
    }
}
