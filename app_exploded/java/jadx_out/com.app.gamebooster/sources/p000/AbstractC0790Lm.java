package p000;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: Lm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0790Lm implements InterfaceC8258um, ZF0, InterfaceC7744nX {

    /* renamed from: e */
    public final IU0 f8930e;

    /* renamed from: f */
    public final AbstractC8526ym f8931f;

    /* renamed from: h */
    public final float[] f8933h;

    /* renamed from: i */
    public final CI0 f8934i;

    /* renamed from: j */
    public final C13021s90 f8935j;

    /* renamed from: k */
    public final C0326Ez f8936k;

    /* renamed from: l */
    public final ArrayList f8937l;

    /* renamed from: m */
    public final C13021s90 f8938m;

    /* renamed from: n */
    public C13929xl2 f8939n;

    /* renamed from: o */
    public AbstractC8458xm f8940o;

    /* renamed from: p */
    public float f8941p;

    /* renamed from: a */
    public final PathMeasure f8926a = new PathMeasure();

    /* renamed from: b */
    public final Path f8927b = new Path();

    /* renamed from: c */
    public final Path f8928c = new Path();

    /* renamed from: d */
    public final RectF f8929d = new RectF();

    /* renamed from: g */
    public final ArrayList f8932g = new ArrayList();

    public AbstractC0790Lm(IU0 iu0, AbstractC8526ym abstractC8526ym, Paint.Cap cap, Paint.Join join, float f, C0909Nb c0909Nb, C0974Ob c0974Ob, ArrayList arrayList, C0974Ob c0974Ob2) {
        CI0 ci0 = new CI0(1, 0);
        this.f8934i = ci0;
        this.f8941p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f8930e = iu0;
        this.f8931f = abstractC8526ym;
        ci0.setStyle(Paint.Style.STROKE);
        ci0.setStrokeCap(cap);
        ci0.setStrokeJoin(join);
        ci0.setStrokeMiter(f);
        this.f8936k = (C0326Ez) c0909Nb.mo5012l0();
        this.f8935j = c0974Ob.mo5012l0();
        if (c0974Ob2 == null) {
            this.f8938m = null;
        } else {
            this.f8938m = c0974Ob2.mo5012l0();
        }
        this.f8937l = new ArrayList(arrayList.size());
        this.f8933h = new float[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            this.f8937l.add(((C0974Ob) arrayList.get(i)).mo5012l0());
        }
        abstractC8526ym.m36208f(this.f8936k);
        abstractC8526ym.m36208f(this.f8935j);
        for (int i2 = 0; i2 < this.f8937l.size(); i2++) {
            abstractC8526ym.m36208f((AbstractC8458xm) this.f8937l.get(i2));
        }
        C13021s90 c13021s90 = this.f8938m;
        if (c13021s90 != null) {
            abstractC8526ym.m36208f(c13021s90);
        }
        this.f8936k.m35837a(this);
        this.f8935j.m35837a(this);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ((AbstractC8458xm) this.f8937l.get(i3)).m35837a(this);
        }
        C13021s90 c13021s902 = this.f8938m;
        if (c13021s902 != null) {
            c13021s902.m35837a(this);
        }
        if (abstractC8526ym.mo5641l() != null) {
            C13021s90 mo5012l0 = ((C0974Ob) abstractC8526ym.mo5641l().f60442b).mo5012l0();
            this.f8940o = mo5012l0;
            mo5012l0.m35837a(this);
            abstractC8526ym.m36208f(this.f8940o);
        }
    }

    @Override // p000.InterfaceC8258um
    /* renamed from: a */
    public final void mo1932a() {
        this.f8930e.invalidateSelf();
    }

    @Override // p000.InterfaceC0278EE
    /* renamed from: b */
    public final void mo1844b(List list, List list2) {
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        C0724Km c0724Km = null;
        Se2 se2 = null;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            InterfaceC0278EE interfaceC0278EE = (InterfaceC0278EE) arrayList2.get(size);
            if (interfaceC0278EE instanceof Se2) {
                Se2 se22 = (Se2) interfaceC0278EE;
                if (se22.f14047c == 2) {
                    se2 = se22;
                }
            }
        }
        if (se2 != null) {
            se2.m6765c(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f8932g;
            if (size2 < 0) {
                break;
            }
            InterfaceC0278EE interfaceC0278EE2 = (InterfaceC0278EE) list2.get(size2);
            if (interfaceC0278EE2 instanceof Se2) {
                Se2 se23 = (Se2) interfaceC0278EE2;
                if (se23.f14047c == 2) {
                    if (c0724Km != null) {
                        arrayList.add(c0724Km);
                    }
                    C0724Km c0724Km2 = new C0724Km(se23);
                    se23.m6765c(this);
                    c0724Km = c0724Km2;
                }
            }
            if (interfaceC0278EE2 instanceof InterfaceC12298nm1) {
                if (c0724Km == null) {
                    c0724Km = new C0724Km(se2);
                }
                c0724Km.f8188a.add((InterfaceC12298nm1) interfaceC0278EE2);
            }
        }
        if (c0724Km != null) {
            arrayList.add(c0724Km);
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
        Path path = this.f8927b;
        path.reset();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8932g;
            if (i >= arrayList.size()) {
                RectF rectF2 = this.f8929d;
                path.computeBounds(rectF2, false);
                float m34135l = this.f8935j.m34135l() / 2.0f;
                rectF2.set(rectF2.left - m34135l, rectF2.top - m34135l, rectF2.right + m34135l, rectF2.bottom + m34135l);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            }
            C0724Km c0724Km = (C0724Km) arrayList.get(i);
            for (int i2 = 0; i2 < c0724Km.f8188a.size(); i2++) {
                path.addPath(((InterfaceC12298nm1) c0724Km.f8188a.get(i2)).mo2629d(), matrix);
            }
            i++;
        }
    }

    /* renamed from: g */
    public void mo665g(C9076Hw0 c9076Hw0, Object obj) {
        PointF pointF = NU0.f10166a;
        if (obj == 4) {
            this.f8936k.m35840j(c9076Hw0);
            return;
        }
        if (obj == NU0.f10182q) {
            this.f8935j.m35840j(c9076Hw0);
            return;
        }
        ColorFilter colorFilter = NU0.f10160I;
        AbstractC8526ym abstractC8526ym = this.f8931f;
        if (obj == colorFilter) {
            C13929xl2 c13929xl2 = this.f8939n;
            if (c13929xl2 != null) {
                abstractC8526ym.m36213o(c13929xl2);
            }
            C13929xl2 c13929xl22 = new C13929xl2(c9076Hw0, null);
            this.f8939n = c13929xl22;
            c13929xl22.m35837a(this);
            abstractC8526ym.m36208f(this.f8939n);
            return;
        }
        if (obj == NU0.f10170e) {
            AbstractC8458xm abstractC8458xm = this.f8940o;
            if (abstractC8458xm != null) {
                abstractC8458xm.m35840j(c9076Hw0);
                return;
            }
            C13929xl2 c13929xl23 = new C13929xl2(c9076Hw0, null);
            this.f8940o = c13929xl23;
            c13929xl23.m35837a(this);
            abstractC8526ym.m36208f(this.f8940o);
        }
    }

    /* renamed from: h */
    public void mo2476h(Canvas canvas, Matrix matrix, int i, C0500HX c0500hx) {
        int i2;
        BlurMaskFilter blurMaskFilter;
        float[] fArr;
        AbstractC0790Lm abstractC0790Lm = this;
        float[] fArr2 = (float[]) AbstractC11644jl2.f50355e.get();
        boolean z = false;
        fArr2[0] = 0.0f;
        int i3 = 1;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            return;
        }
        float f = 100.0f;
        float intValue = ((Integer) abstractC0790Lm.f8936k.mo1903e()).intValue() / 100.0f;
        int m36260c = AbstractC14135z01.m36260c((int) (i * intValue));
        CI0 ci0 = abstractC0790Lm.f8934i;
        ci0.setAlpha(m36260c);
        ci0.setStrokeWidth(abstractC0790Lm.f8935j.m34135l());
        if (ci0.getStrokeWidth() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        ArrayList arrayList = abstractC0790Lm.f8937l;
        if (!arrayList.isEmpty()) {
            int i4 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = abstractC0790Lm.f8933h;
                if (i4 >= size) {
                    break;
                }
                float floatValue = ((Float) ((AbstractC8458xm) arrayList.get(i4)).mo1903e()).floatValue();
                fArr[i4] = floatValue;
                if (i4 % 2 == 0) {
                    if (floatValue < 1.0f) {
                        fArr[i4] = 1.0f;
                    }
                } else if (floatValue < 0.1f) {
                    fArr[i4] = 0.1f;
                }
                i4++;
            }
            C13021s90 c13021s90 = abstractC0790Lm.f8938m;
            ci0.setPathEffect(new DashPathEffect(fArr, c13021s90 == null ? 0.0f : ((Float) c13021s90.mo1903e()).floatValue()));
        }
        C13929xl2 c13929xl2 = abstractC0790Lm.f8939n;
        if (c13929xl2 != null) {
            ci0.setColorFilter((ColorFilter) c13929xl2.mo1903e());
        }
        AbstractC8458xm abstractC8458xm = abstractC0790Lm.f8940o;
        if (abstractC8458xm != null) {
            float floatValue2 = ((Float) abstractC8458xm.mo1903e()).floatValue();
            if (floatValue2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ci0.setMaskFilter(null);
            } else if (floatValue2 != abstractC0790Lm.f8941p) {
                AbstractC8526ym abstractC8526ym = abstractC0790Lm.f8931f;
                if (abstractC8526ym.f61383A == floatValue2) {
                    blurMaskFilter = abstractC8526ym.f61384B;
                } else {
                    BlurMaskFilter blurMaskFilter2 = new BlurMaskFilter(floatValue2 / 2.0f, BlurMaskFilter.Blur.NORMAL);
                    abstractC8526ym.f61384B = blurMaskFilter2;
                    abstractC8526ym.f61383A = floatValue2;
                    blurMaskFilter = blurMaskFilter2;
                }
                ci0.setMaskFilter(blurMaskFilter);
            }
            abstractC0790Lm.f8941p = floatValue2;
        }
        if (c0500hx != null) {
            c0500hx.m3221a((int) (intValue * 255.0f), ci0);
        }
        canvas.save();
        canvas.concat(matrix);
        int i5 = 0;
        while (true) {
            ArrayList arrayList2 = abstractC0790Lm.f8932g;
            if (i5 >= arrayList2.size()) {
                canvas.restore();
                return;
            }
            C0724Km c0724Km = (C0724Km) arrayList2.get(i5);
            Se2 se2 = c0724Km.f8189b;
            ArrayList arrayList3 = c0724Km.f8188a;
            Path path = abstractC0790Lm.f8927b;
            if (se2 != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i3; size2 >= 0; size2--) {
                    path.addPath(((InterfaceC12298nm1) arrayList3.get(size2)).mo2629d());
                }
                float floatValue3 = ((Float) se2.f14048d.mo1903e()).floatValue() / f;
                float floatValue4 = ((Float) se2.f14049e.mo1903e()).floatValue() / f;
                float floatValue5 = ((Float) se2.f14050f.mo1903e()).floatValue() / 360.0f;
                if (floatValue3 >= 0.01f || floatValue4 <= 0.99f) {
                    PathMeasure pathMeasure = abstractC0790Lm.f8926a;
                    pathMeasure.setPath(path, z);
                    float length = pathMeasure.getLength();
                    while (pathMeasure.nextContour()) {
                        length += pathMeasure.getLength();
                    }
                    float f2 = floatValue5 * length;
                    float f3 = (floatValue3 * length) + f2;
                    float min = Math.min((floatValue4 * length) + f2, (f3 + length) - 1.0f);
                    int size3 = arrayList3.size() - i3;
                    float f4 = 0.0f;
                    while (size3 >= 0) {
                        int i6 = i3;
                        Path mo2629d = ((InterfaceC12298nm1) arrayList3.get(size3)).mo2629d();
                        Path path2 = abstractC0790Lm.f8928c;
                        path2.set(mo2629d);
                        pathMeasure.setPath(path2, z);
                        float length2 = pathMeasure.getLength();
                        if (min > length) {
                            float f5 = min - length;
                            if (f5 < f4 + length2 && f4 < f5) {
                                AbstractC11644jl2.m31759a(path2, f3 > length ? (f3 - length) / length2 : 0.0f, Math.min(f5 / length2, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                canvas.drawPath(path2, ci0);
                                f4 += length2;
                                size3--;
                                abstractC0790Lm = this;
                                i3 = i6;
                                z = false;
                            }
                        }
                        float f6 = f4 + length2;
                        if (f6 >= f3 && f4 <= min) {
                            if (f6 > min || f3 >= f4) {
                                AbstractC11644jl2.m31759a(path2, f3 < f4 ? 0.0f : (f3 - f4) / length2, min > f6 ? 1.0f : (min - f4) / length2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                                canvas.drawPath(path2, ci0);
                            } else {
                                canvas.drawPath(path2, ci0);
                            }
                        }
                        f4 += length2;
                        size3--;
                        abstractC0790Lm = this;
                        i3 = i6;
                        z = false;
                    }
                } else {
                    canvas.drawPath(path, ci0);
                }
                i2 = i3;
            } else {
                i2 = i3;
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((InterfaceC12298nm1) arrayList3.get(size4)).mo2629d());
                }
                canvas.drawPath(path, ci0);
            }
            i5++;
            abstractC0790Lm = this;
            i3 = i2;
            z = false;
            f = 100.0f;
        }
    }
}
