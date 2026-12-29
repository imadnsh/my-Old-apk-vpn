package p000;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: ZD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1671ZD {

    /* renamed from: a */
    public final ConstraintLayout f19093a;

    /* renamed from: b */
    public int f19094b;

    /* renamed from: c */
    public int f19095c;

    /* renamed from: d */
    public int f19096d;

    /* renamed from: e */
    public int f19097e;

    /* renamed from: f */
    public int f19098f;

    /* renamed from: g */
    public int f19099g;

    /* renamed from: h */
    public final /* synthetic */ ConstraintLayout f19100h;

    public C1671ZD(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f19100h = constraintLayout;
        this.f19093a = constraintLayout2;
    }

    /* renamed from: a */
    public static boolean m8859a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    /* renamed from: b */
    public final void m8860b(C7662mE c7662mE, C1574Xm c1574Xm) {
        int makeMeasureSpec;
        int makeMeasureSpec2;
        int max;
        boolean z;
        int measuredWidth;
        int baseline;
        int i;
        if (c7662mE == null) {
            return;
        }
        C1150RD c1150rd = c7662mE.f52220K;
        C1150RD c1150rd2 = c7662mE.f52218I;
        if (c7662mE.f52249g0 == 8) {
            c1574Xm.f17981e = 0;
            c1574Xm.f17982f = 0;
            c1574Xm.f17983g = 0;
            return;
        }
        if (c7662mE.f52229T == null) {
            return;
        }
        DT1 dt1 = ConstraintLayout.f20783p;
        int i2 = c1574Xm.f17977a;
        int i3 = c1574Xm.f17978b;
        int i4 = c1574Xm.f17979c;
        int i5 = c1574Xm.f17980d;
        int i6 = this.f19094b + this.f19095c;
        int i7 = this.f19096d;
        View view = c7662mE.f52247f0;
        int m4582A = AbstractC0804Lz.m4582A(i2);
        if (m4582A == 0) {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (m4582A == 1) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f19098f, i7, -2);
        } else if (m4582A == 2) {
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f19098f, i7, -2);
            boolean z2 = c7662mE.f52269r == 1;
            int i8 = c1574Xm.f17986j;
            if (i8 == 1 || i8 == 2) {
                boolean z3 = view.getMeasuredHeight() == c7662mE.m32427k();
                if (c1574Xm.f17986j == 2 || !z2 || ((z2 && z3) || c7662mE.mo7993A())) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c7662mE.m32431q(), 1073741824);
                }
            }
        } else if (m4582A != 3) {
            makeMeasureSpec = 0;
        } else {
            int i9 = this.f19098f;
            int i10 = c1150rd2 != null ? c1150rd2.f12953g : 0;
            if (c1150rd != null) {
                i10 += c1150rd.f12953g;
            }
            makeMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i7 + i10, -1);
        }
        int m4582A2 = AbstractC0804Lz.m4582A(i3);
        if (m4582A2 == 0) {
            makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (m4582A2 == 1) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f19099g, i6, -2);
        } else if (m4582A2 == 2) {
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f19099g, i6, -2);
            boolean z4 = c7662mE.f52270s == 1;
            int i11 = c1574Xm.f17986j;
            if (i11 == 1 || i11 == 2) {
                boolean z5 = view.getMeasuredWidth() == c7662mE.m32431q();
                if (c1574Xm.f17986j == 2 || !z4 || ((z4 && z5) || c7662mE.mo7994B())) {
                    makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c7662mE.m32427k(), 1073741824);
                }
            }
        } else if (m4582A2 != 3) {
            makeMeasureSpec2 = 0;
        } else {
            int i12 = this.f19099g;
            int i13 = c1150rd2 != null ? c7662mE.f52219J.f12953g : 0;
            if (c1150rd != null) {
                i13 += c7662mE.f52221L.f12953g;
            }
            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i6 + i13, -1);
        }
        C7725nE c7725nE = (C7725nE) c7662mE.f52229T;
        ConstraintLayout constraintLayout = this.f19100h;
        if (c7725nE != null && IK1.m3475X(constraintLayout.f20792i, 256) && view.getMeasuredWidth() == c7662mE.m32431q() && view.getMeasuredWidth() < c7725nE.m32431q() && view.getMeasuredHeight() == c7662mE.m32427k() && view.getMeasuredHeight() < c7725nE.m32427k() && view.getBaseline() == c7662mE.f52237a0 && !c7662mE.m32440z() && m8859a(c7662mE.f52216G, makeMeasureSpec, c7662mE.m32431q()) && m8859a(c7662mE.f52217H, makeMeasureSpec2, c7662mE.m32427k())) {
            c1574Xm.f17981e = c7662mE.m32431q();
            c1574Xm.f17982f = c7662mE.m32427k();
            c1574Xm.f17983g = c7662mE.f52237a0;
            return;
        }
        boolean z6 = i2 == 3;
        boolean z7 = i3 == 3;
        boolean z8 = i3 == 4 || i3 == 1;
        boolean z9 = i2 == 4 || i2 == 1;
        boolean z10 = z6 && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z11 = z7 && c7662mE.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (view == null) {
            return;
        }
        C1603YD c1603yd = (C1603YD) view.getLayoutParams();
        int i14 = c1574Xm.f17986j;
        if (i14 != 1 && i14 != 2 && z6 && c7662mE.f52269r == 0 && z7 && c7662mE.f52270s == 0) {
            z = false;
            measuredWidth = 0;
            baseline = 0;
            i = -1;
            max = 0;
        } else {
            if ((view instanceof AbstractC12637pp2) && (c7662mE instanceof C14161z90)) {
                ((AbstractC12637pp2) view).mo9549j((C14161z90) c7662mE, makeMeasureSpec, makeMeasureSpec2);
            } else {
                view.measure(makeMeasureSpec, makeMeasureSpec2);
            }
            c7662mE.f52216G = makeMeasureSpec;
            c7662mE.f52217H = makeMeasureSpec2;
            c7662mE.f52248g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i15 = c7662mE.f52272u;
            int max2 = i15 > 0 ? Math.max(i15, measuredWidth2) : measuredWidth2;
            int i16 = c7662mE.f52273v;
            if (i16 > 0) {
                max2 = Math.min(i16, max2);
            }
            int i17 = c7662mE.f52275x;
            max = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = makeMeasureSpec2;
            int i19 = c7662mE.f52276y;
            if (i19 > 0) {
                max = Math.min(i19, max);
            }
            if (!IK1.m3475X(constraintLayout.f20792i, 1)) {
                if (z10 && z8) {
                    max2 = (int) ((max * c7662mE.f52232W) + 0.5f);
                } else if (z11 && z9) {
                    max = (int) ((max2 / c7662mE.f52232W) + 0.5f);
                }
            }
            if (measuredWidth2 == max2 && measuredHeight == max) {
                baseline = baseline2;
                measuredWidth = max2;
                z = false;
            } else {
                if (measuredWidth2 != max2) {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max2, 1073741824);
                }
                int makeMeasureSpec3 = measuredHeight != max ? View.MeasureSpec.makeMeasureSpec(max, 1073741824) : i18;
                view.measure(makeMeasureSpec, makeMeasureSpec3);
                c7662mE.f52216G = makeMeasureSpec;
                c7662mE.f52217H = makeMeasureSpec3;
                z = false;
                c7662mE.f52248g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                max = measuredHeight2;
            }
            i = -1;
        }
        boolean z12 = baseline != i ? true : z;
        c1574Xm.f17985i = (measuredWidth == c1574Xm.f17979c && max == c1574Xm.f17980d) ? z : true;
        boolean z13 = c1603yd.f18381c0 ? true : z12;
        if (z13 && baseline != -1 && c7662mE.f52237a0 != baseline) {
            c1574Xm.f17985i = true;
        }
        c1574Xm.f17981e = measuredWidth;
        c1574Xm.f17982f = max;
        c1574Xm.f17984h = z13;
        c1574Xm.f17983g = baseline;
    }
}
