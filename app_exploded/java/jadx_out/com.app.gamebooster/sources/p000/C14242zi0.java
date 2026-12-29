package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: zi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14242zi0 implements InterfaceC13266ti0 {

    /* renamed from: b */
    public final C8397wu f61950b;

    /* renamed from: c */
    public final C8333vu f61951c;

    /* renamed from: d */
    public final RenderNode f61952d;

    /* renamed from: e */
    public long f61953e;

    /* renamed from: f */
    public Paint f61954f;

    /* renamed from: g */
    public Matrix f61955g;

    /* renamed from: h */
    public boolean f61956h;

    /* renamed from: i */
    public float f61957i;

    /* renamed from: j */
    public int f61958j;

    /* renamed from: k */
    public float f61959k;

    /* renamed from: l */
    public float f61960l;

    /* renamed from: m */
    public float f61961m;

    /* renamed from: n */
    public float f61962n;

    /* renamed from: o */
    public long f61963o;

    /* renamed from: p */
    public long f61964p;

    /* renamed from: q */
    public float f61965q;

    /* renamed from: r */
    public float f61966r;

    /* renamed from: s */
    public float f61967s;

    /* renamed from: t */
    public boolean f61968t;

    /* renamed from: u */
    public boolean f61969u;

    /* renamed from: v */
    public boolean f61970v;

    /* renamed from: w */
    public int f61971w;

    public C14242zi0() {
        C8397wu c8397wu = new C8397wu();
        C8333vu c8333vu = new C8333vu();
        this.f61950b = c8397wu;
        this.f61951c = c8333vu;
        RenderNode m36176c = AbstractC14080yi0.m36176c();
        this.f61952d = m36176c;
        this.f61953e = 0L;
        m36176c.setClipToBounds(false);
        m36345O(m36176c, 0);
        this.f61957i = 1.0f;
        this.f61958j = 3;
        this.f61959k = 1.0f;
        this.f61960l = 1.0f;
        long j = C8604zz.f62149b;
        this.f61963o = j;
        this.f61964p = j;
        this.f61967s = 8.0f;
        this.f61971w = 0;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: A */
    public final void mo718A(float f) {
        this.f61966r = f;
        this.f61952d.setRotationZ(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: B */
    public final void mo719B(Outline outline, long j) {
        this.f61952d.setOutline(outline);
        this.f61956h = outline != null;
        m36344N();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: C */
    public final void mo720C(InterfaceC8202tu interfaceC8202tu) {
        AbstractC6476e8.m29000a(interfaceC8202tu).drawRenderNode(this.f61952d);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: D */
    public final void mo721D(float f) {
        this.f61960l = f;
        this.f61952d.setScaleY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: E */
    public final void mo722E(long j) {
        if ((9223372034707292159L & j) == 9205357640488583168L) {
            this.f61952d.resetPivot();
        } else {
            this.f61952d.setPivotX(Float.intBitsToFloat((int) (j >> 32)));
            this.f61952d.setPivotY(Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: F */
    public final void mo723F(float f) {
        this.f61957i = f;
        this.f61952d.setAlpha(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: G */
    public final float mo724G() {
        return this.f61961m;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: H */
    public final float mo725H() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: I */
    public final void mo726I() {
        this.f61952d.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: J */
    public final float mo727J() {
        return this.f61965q;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: K */
    public final void mo728K(int i) {
        this.f61971w = i;
        m36346P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: L */
    public final float mo729L() {
        return this.f61962n;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: M */
    public final float mo730M() {
        return this.f61960l;
    }

    /* renamed from: N */
    public final void m36344N() {
        boolean z = this.f61968t;
        boolean z2 = false;
        boolean z3 = z && !this.f61956h;
        if (z && this.f61956h) {
            z2 = true;
        }
        if (z3 != this.f61969u) {
            this.f61969u = z3;
            this.f61952d.setClipToBounds(z3);
        }
        if (z2 != this.f61970v) {
            this.f61970v = z2;
            this.f61952d.setClipToOutline(z2);
        }
    }

    /* renamed from: O */
    public final void m36345O(RenderNode renderNode, int i) {
        if (i == 1) {
            renderNode.setUseCompositingLayer(true, this.f61954f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i == 2) {
            renderNode.setUseCompositingLayer(false, this.f61954f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f61954f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    /* renamed from: P */
    public final void m36346P() {
        int i = this.f61971w;
        if (i != 1 && this.f61958j == 3) {
            m36345O(this.f61952d, i);
        } else {
            m36345O(this.f61952d, 1);
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: a */
    public final float mo733a() {
        return this.f61957i;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: b */
    public final void mo734b(float f) {
        this.f61961m = f;
        this.f61952d.setTranslationY(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: c */
    public final void mo735c(int i) {
        this.f61958j = i;
        Paint paint = this.f61954f;
        if (paint == null) {
            paint = new Paint();
            this.f61954f = paint;
        }
        paint.setBlendMode(AbstractC13426uh0.m34955T(i));
        m36346P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: d */
    public final void mo736d() {
        this.f61952d.discardDisplayList();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: e */
    public final int mo737e() {
        return this.f61971w;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: f */
    public final AbstractC0262Dz mo738f() {
        return null;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: g */
    public final void mo739g(int i, int i2, long j) {
        this.f61952d.setPosition(i, i2, ((int) (j >> 32)) + i, ((int) (4294967295L & j)) + i2);
        this.f61953e = H02.m2931c0(j);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: h */
    public final float mo740h() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: i */
    public final boolean mo34735i() {
        boolean hasDisplayList;
        hasDisplayList = this.f61952d.hasDisplayList();
        return hasDisplayList;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: j */
    public final float mo741j() {
        return this.f61966r;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: k */
    public final long mo742k() {
        return this.f61963o;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: l */
    public final void mo743l() {
        this.f61952d.setRotationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: m */
    public final long mo744m() {
        return this.f61964p;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: n */
    public final void mo745n(long j) {
        this.f61963o = j;
        this.f61952d.setAmbientShadowColor(AbstractC14007yB2.m36023a0(j));
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: o */
    public final void mo746o() {
        Paint paint = this.f61954f;
        if (paint == null) {
            paint = new Paint();
            this.f61954f = paint;
        }
        paint.setColorFilter(null);
        m36346P();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: p */
    public final void mo747p(float f) {
        this.f61959k = f;
        this.f61952d.setScaleX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: q */
    public final float mo748q() {
        return this.f61967s;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: r */
    public final void mo749r(boolean z) {
        this.f61968t = z;
        m36344N();
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: s */
    public final void mo750s(InterfaceC2015cR interfaceC2015cR, EnumC10270bJ0 enumC10270bJ0, C12940ri0 c12940ri0, C8150t7 c8150t7) {
        RecordingCanvas beginRecording;
        C8333vu c8333vu = this.f61951c;
        beginRecording = this.f61952d.beginRecording();
        try {
            C8397wu c8397wu = this.f61950b;
            C6413d8 c6413d8 = c8397wu.f60008a;
            Canvas canvas = c6413d8.f43164a;
            c6413d8.f43164a = beginRecording;
            C0495HS c0495hs = c8333vu.f59386b;
            c0495hs.m3170T(interfaceC2015cR);
            c0495hs.m3171U(enumC10270bJ0);
            c0495hs.f5794b = c12940ri0;
            c0495hs.m3172V(this.f61953e);
            c0495hs.m3169S(c6413d8);
            c8150t7.invoke(c8333vu);
            c8397wu.f60008a.f43164a = canvas;
        } finally {
            this.f61952d.endRecording();
        }
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: t */
    public final void mo751t(long j) {
        this.f61964p = j;
        this.f61952d.setSpotShadowColor(AbstractC14007yB2.m36023a0(j));
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: u */
    public final Matrix mo752u() {
        Matrix matrix = this.f61955g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f61955g = matrix;
        }
        this.f61952d.getMatrix(matrix);
        return matrix;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: v */
    public final void mo753v(float f) {
        this.f61967s = f;
        this.f61952d.setCameraDistance(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: w */
    public final void mo754w(float f) {
        this.f61965q = f;
        this.f61952d.setRotationX(f);
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: x */
    public final int mo755x() {
        return this.f61958j;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: y */
    public final float mo756y() {
        return this.f61959k;
    }

    @Override // p000.InterfaceC13266ti0
    /* renamed from: z */
    public final void mo757z(float f) {
        this.f61962n = f;
        this.f61952d.setElevation(f);
    }
}
