package p000;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: ji0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11633ji0 implements InterfaceC7744nX, InterfaceC8258um, ZF0 {

    /* renamed from: a */
    public final String f50248a;

    /* renamed from: b */
    public final boolean f50249b;

    /* renamed from: c */
    public final AbstractC8526ym f50250c;

    /* renamed from: d */
    public final ST0 f50251d = new ST0((Object) null);

    /* renamed from: e */
    public final ST0 f50252e = new ST0((Object) null);

    /* renamed from: f */
    public final Path f50253f;

    /* renamed from: g */
    public final CI0 f50254g;

    /* renamed from: h */
    public final RectF f50255h;

    /* renamed from: i */
    public final ArrayList f50256i;

    /* renamed from: j */
    public final int f50257j;

    /* renamed from: k */
    public final C11307hi0 f50258k;

    /* renamed from: l */
    public final C0326Ez f50259l;

    /* renamed from: m */
    public final C11307hi0 f50260m;

    /* renamed from: n */
    public final C11307hi0 f50261n;

    /* renamed from: o */
    public C13929xl2 f50262o;

    /* renamed from: p */
    public C13929xl2 f50263p;

    /* renamed from: q */
    public final IU0 f50264q;

    /* renamed from: r */
    public final int f50265r;

    /* renamed from: s */
    public AbstractC8458xm f50266s;

    /* renamed from: t */
    public float f50267t;

    public C11633ji0(IU0 iu0, C13393uU0 c13393uU0, AbstractC8526ym abstractC8526ym, C11470ii0 c11470ii0) {
        Path path = new Path();
        this.f50253f = path;
        this.f50254g = new CI0(1, 0);
        this.f50255h = new RectF();
        this.f50256i = new ArrayList();
        this.f50267t = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f50250c = abstractC8526ym;
        this.f50248a = c11470ii0.f47271g;
        this.f50249b = c11470ii0.f47272h;
        this.f50264q = iu0;
        this.f50257j = c11470ii0.f47265a;
        path.setFillType(c11470ii0.f47266b);
        this.f50265r = (int) (c13393uU0.m34908b() / 32.0f);
        AbstractC8458xm mo5012l0 = c11470ii0.f47267c.mo5012l0();
        this.f50258k = (C11307hi0) mo5012l0;
        mo5012l0.m35837a(this);
        abstractC8526ym.m36208f(mo5012l0);
        AbstractC8458xm mo5012l02 = c11470ii0.f47268d.mo5012l0();
        this.f50259l = (C0326Ez) mo5012l02;
        mo5012l02.m35837a(this);
        abstractC8526ym.m36208f(mo5012l02);
        AbstractC8458xm mo5012l03 = c11470ii0.f47269e.mo5012l0();
        this.f50260m = (C11307hi0) mo5012l03;
        mo5012l03.m35837a(this);
        abstractC8526ym.m36208f(mo5012l03);
        AbstractC8458xm mo5012l04 = c11470ii0.f47270f.mo5012l0();
        this.f50261n = (C11307hi0) mo5012l04;
        mo5012l04.m35837a(this);
        abstractC8526ym.m36208f(mo5012l04);
        if (abstractC8526ym.mo5641l() != null) {
            C13021s90 mo5012l05 = ((C0974Ob) abstractC8526ym.mo5641l().f60442b).mo5012l0();
            this.f50266s = mo5012l05;
            mo5012l05.m35837a(this);
            abstractC8526ym.m36208f(this.f50266s);
        }
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f50264q.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        for (int i = 0; i < list2.size(); i++) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) list2.get(i);
            if (interfaceC0278EE instanceof InterfaceC12298nm1) {
                this.f50256i.add((InterfaceC12298nm1) interfaceC0278EE);
            }
        }
    }

    @Override // p000.YF0
    /* renamed from: c */
    public final void mo2628c(XF0 xf0, int i, ArrayList arrayList, XF0 xf02) {
        AbstractC14135z01.m36264g(xf0, i, arrayList, xf02, this);
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: e */
    public final void mo664e(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f50253f;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f50256i;
            if (i >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((InterfaceC12298nm1) arrayList.get(i)).mo2629d(), matrix);
                i++;
            }
        }
    }

    /* renamed from: f */
    public final int[] m31735f(int[] iArr) {
        C13929xl2 c13929xl2 = this.f50263p;
        if (c13929xl2 != null) {
            Integer[] numArr = (Integer[]) c13929xl2.mo1903e();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    @Override // p000.YF0
    /* renamed from: g */
    public final void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        PointF pointF = NU0.f10166a;
        if (obj == 4) {
            this.f50259l.m35840j(c9076Hw0);
            return;
        }
        ColorFilter colorFilter = NU0.f10160I;
        AbstractC8526ym abstractC8526ym = this.f50250c;
        if (obj == colorFilter) {
            C13929xl2 c13929xl2 = this.f50262o;
            if (c13929xl2 != null) {
                abstractC8526ym.m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f50262o = c13929xl22;
            c13929xl22.m35837a(this);
            abstractC8526ym.m36208f(this.f50262o);
            return;
        }
        if (obj == NU0.f10161J) {
            C13929xl2 c13929xl23 = this.f50263p;
            if (c13929xl23 != null) {
                abstractC8526ym.m36213o(c13929xl23);
            }
            this.f50251d.m6719a();
            this.f50252e.m6719a();
            C13929xl2 c13929xl24 = new C13929xl2(c9076Hw0, null);
            this.f50263p = c13929xl24;
            c13929xl24.m35837a(this);
            abstractC8526ym.m36208f(this.f50263p);
            return;
        }
        if (obj == NU0.f10170e) {
            AbstractC8458xm abstractC8458xm = this.f50266s;
            if (abstractC8458xm != null) {
                abstractC8458xm.m35840j(c9076Hw0);
                return;
            }
            C13929xl2 c13929xl25 = new C13929xl2(c9076Hw0, null);
            this.f50266s = c13929xl25;
            c13929xl25.m35837a(this);
            abstractC8526ym.m36208f(this.f50266s);
        }
    }

    @Override // p000.InterfaceC0278EE
    public final String getName() {
        return this.f50248a;
    }

    @Override // p000.InterfaceC7744nX
    /* renamed from: h */
    public final void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        float[] fArr;
        int[] iArr;
        Shader shader;
        int[] iArr2;
        if (this.f50249b) {
            return;
        }
        Path path = this.f50253f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f50256i;
            if (i2 >= arrayList.size()) {
                break;
            }
            path.addPath(((InterfaceC12298nm1) arrayList.get(i2)).mo2629d(), matrix);
            i2++;
        }
        path.computeBounds(this.f50255h, false);
        int i3 = this.f50257j;
        C11307hi0 c11307hi0 = this.f50258k;
        C11307hi0 c11307hi02 = this.f50261n;
        C11307hi0 c11307hi03 = this.f50260m;
        if (i3 == 1) {
            long m31736i = m31736i();
            ST0 st0 = this.f50251d;
            shader = (LinearGradient) st0.m6720b(m31736i);
            if (shader == null) {
                PointF pointF = (PointF) c11307hi03.mo1903e();
                PointF pointF2 = (PointF) c11307hi02.mo1903e();
                C11144gi0 c11144gi0 = (C11144gi0) c11307hi0.mo1903e();
                int[] m31735f = m31735f(c11144gi0.f45774b);
                float[] fArr2 = c11144gi0.f45773a;
                if (m31735f.length < 2) {
                    int[] iArr3 = {m31735f[0], m31735f[0]};
                    fArr2 = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
                    iArr2 = iArr3;
                } else {
                    iArr2 = m31735f;
                }
                shader = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, iArr2, fArr2, Shader.TileMode.CLAMP);
                st0.m6723e(m31736i, shader);
            }
        } else {
            long m31736i2 = m31736i();
            ST0 st02 = this.f50252e;
            RadialGradient radialGradient = (RadialGradient) st02.m6720b(m31736i2);
            if (radialGradient != null) {
                shader = radialGradient;
            } else {
                PointF pointF3 = (PointF) c11307hi03.mo1903e();
                PointF pointF4 = (PointF) c11307hi02.mo1903e();
                C11144gi0 c11144gi02 = (C11144gi0) c11307hi0.mo1903e();
                int[] m31735f2 = m31735f(c11144gi02.f45774b);
                float[] fArr3 = c11144gi02.f45773a;
                if (m31735f2.length < 2) {
                    iArr = new int[]{m31735f2[0], m31735f2[0]};
                    fArr = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};
                } else {
                    fArr = fArr3;
                    iArr = m31735f2;
                }
                float f = pointF3.x;
                float f2 = pointF3.y;
                float hypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (hypot <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    hypot = 0.001f;
                }
                RadialGradient radialGradient2 = new RadialGradient(f, f2, hypot, iArr, fArr, Shader.TileMode.CLAMP);
                st02.m6723e(m31736i2, radialGradient2);
                shader = radialGradient2;
            }
        }
        shader.setLocalMatrix(matrix);
        CI0 ci0 = this.f50254g;
        ci0.setShader(shader);
        C13929xl2 c13929xl2 = this.f50262o;
        if (c13929xl2 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl2.mo1903e());
        }
        AbstractC8458xm abstractC8458xm = this.f50266s;
        if (abstractC8458xm != null) {
            float floatValue = ((Float) abstractC8458xm.mo1903e()).floatValue();
            if (floatValue == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ci0.setMaskFilter(null);
            } else if (floatValue != this.f50267t) {
                ci0.setMaskFilter(new BlurMaskFilter(floatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f50267t = floatValue;
        }
        float intValue = ((Integer) this.f50259l.mo1903e()).intValue() / 100.0f;
        ci0.setAlpha(AbstractC14135z01.m36260c((int) (i * intValue)));
        if (c0500hx != null) {
            c0500hx.m3221a((int) (intValue * 255.0f), ci0);
        }
        canvas.drawPath(path, ci0);
    }

    /* renamed from: i */
    public final int m31736i() {
        float f = this.f50260m.f60588d;
        float f2 = this.f50265r;
        int round = Math.round(f * f2);
        int round2 = Math.round(this.f50261n.f60588d * f2);
        int round3 = Math.round(this.f50258k.f60588d * f2);
        int i = round != 0 ? IronSourceError.ERROR_NON_EXISTENT_INSTANCE * round : 17;
        if (round2 != 0) {
            i = i * 31 * round2;
        }
        return round3 != 0 ? i * 31 * round3 : i;
    }
}
