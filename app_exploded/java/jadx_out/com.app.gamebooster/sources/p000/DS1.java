package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DS1 implements BS1 {

    /* renamed from: a */
    public Uv2 f2678a = new UJ1();

    /* renamed from: b */
    public Uv2 f2679b = new UJ1();

    /* renamed from: c */
    public Uv2 f2680c = new UJ1();

    /* renamed from: d */
    public Uv2 f2681d = new UJ1();

    /* renamed from: e */
    public InterfaceC0149CG f2682e = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: f */
    public InterfaceC0149CG f2683f = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: g */
    public InterfaceC0149CG f2684g = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: h */
    public InterfaceC0149CG f2685h = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: i */
    public C6505eZ f2686i;

    /* renamed from: j */
    public C6505eZ f2687j;

    /* renamed from: k */
    public C6505eZ f2688k;

    /* renamed from: l */
    public C6505eZ f2689l;

    public DS1() {
        int i = 0;
        this.f2686i = new C6505eZ(i);
        this.f2687j = new C6505eZ(i);
        this.f2688k = new C6505eZ(i);
        this.f2689l = new C6505eZ(i);
    }

    /* renamed from: e */
    public static CS1 m1514e(Context context, int i, int i2) {
        return m1515f(context, i, i2, new C8340w(0));
    }

    /* renamed from: f */
    public static CS1 m1515f(Context context, int i, int i2, C8340w c8340w) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i2, true);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC9615Rv1.f13473F);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            InterfaceC0149CG m1517h = m1517h(obtainStyledAttributes, 5, c8340w);
            InterfaceC0149CG m1517h2 = m1517h(obtainStyledAttributes, 8, m1517h);
            InterfaceC0149CG m1517h3 = m1517h(obtainStyledAttributes, 9, m1517h);
            InterfaceC0149CG m1517h4 = m1517h(obtainStyledAttributes, 7, m1517h);
            InterfaceC0149CG m1517h5 = m1517h(obtainStyledAttributes, 6, m1517h);
            CS1 cs1 = new CS1();
            Uv2 m8937p = AbstractC1676ZI.m8937p(i4);
            cs1.f1900a = m8937p;
            CS1.m1189b(m8937p);
            cs1.f1904e = m1517h2;
            Uv2 m8937p2 = AbstractC1676ZI.m8937p(i5);
            cs1.f1901b = m8937p2;
            CS1.m1189b(m8937p2);
            cs1.f1905f = m1517h3;
            Uv2 m8937p3 = AbstractC1676ZI.m8937p(i6);
            cs1.f1902c = m8937p3;
            CS1.m1189b(m8937p3);
            cs1.f1906g = m1517h4;
            Uv2 m8937p4 = AbstractC1676ZI.m8937p(i7);
            cs1.f1903d = m8937p4;
            CS1.m1189b(m8937p4);
            cs1.f1907h = m1517h5;
            return cs1;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: g */
    public static CS1 m1516g(Context context, AttributeSet attributeSet, int i, int i2) {
        C8340w c8340w = new C8340w(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13502w, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return m1515f(context, resourceId, resourceId2, c8340w);
    }

    /* renamed from: h */
    public static InterfaceC0149CG m1517h(TypedArray typedArray, int i, InterfaceC0149CG interfaceC0149CG) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue != null) {
            int i2 = peekValue.type;
            if (i2 == 5) {
                return new C8340w(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new C12387oG1(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0149CG;
    }

    @Override // p000.BS1
    /* renamed from: a */
    public final DS1 mo629a(float f) {
        CS1 m1519k = m1519k();
        m1519k.f1904e = new C8340w(f);
        m1519k.f1905f = new C8340w(f);
        m1519k.f1906g = new C8340w(f);
        m1519k.f1907h = new C8340w(f);
        return m1519k.m1190a();
    }

    @Override // p000.BS1
    /* renamed from: b */
    public final DS1 mo630b(int[] iArr) {
        return this;
    }

    @Override // p000.BS1
    /* renamed from: c */
    public final DS1 mo631c() {
        return this;
    }

    @Override // p000.BS1
    /* renamed from: d */
    public final DS1 mo632d(C12387oG1 c12387oG1) {
        CS1 m1519k = m1519k();
        m1519k.f1904e = c12387oG1;
        m1519k.f1905f = c12387oG1;
        m1519k.f1906g = c12387oG1;
        m1519k.f1907h = c12387oG1;
        return m1519k.m1190a();
    }

    /* renamed from: i */
    public final boolean m1518i(RectF rectF) {
        boolean z = this.f2689l.getClass().equals(C6505eZ.class) && this.f2687j.getClass().equals(C6505eZ.class) && this.f2686i.getClass().equals(C6505eZ.class) && this.f2688k.getClass().equals(C6505eZ.class);
        float mo1136a = this.f2682e.mo1136a(rectF);
        return z && ((this.f2683f.mo1136a(rectF) > mo1136a ? 1 : (this.f2683f.mo1136a(rectF) == mo1136a ? 0 : -1)) == 0 && (this.f2685h.mo1136a(rectF) > mo1136a ? 1 : (this.f2685h.mo1136a(rectF) == mo1136a ? 0 : -1)) == 0 && (this.f2684g.mo1136a(rectF) > mo1136a ? 1 : (this.f2684g.mo1136a(rectF) == mo1136a ? 0 : -1)) == 0) && (this.f2679b instanceof UJ1) && (this.f2678a instanceof UJ1) && (this.f2680c instanceof UJ1) && (this.f2681d instanceof UJ1);
    }

    @Override // p000.BS1
    /* renamed from: j */
    public final boolean mo633j() {
        return false;
    }

    /* renamed from: k */
    public final CS1 m1519k() {
        CS1 cs1 = new CS1();
        cs1.f1900a = this.f2678a;
        cs1.f1901b = this.f2679b;
        cs1.f1902c = this.f2680c;
        cs1.f1903d = this.f2681d;
        cs1.f1904e = this.f2682e;
        cs1.f1905f = this.f2683f;
        cs1.f1906g = this.f2684g;
        cs1.f1907h = this.f2685h;
        cs1.f1908i = this.f2686i;
        cs1.f1909j = this.f2687j;
        cs1.f1910k = this.f2688k;
        cs1.f1911l = this.f2689l;
        return cs1;
    }

    public final String toString() {
        return C5126m4.j.f36037d + this.f2682e + ", " + this.f2683f + ", " + this.f2684g + ", " + this.f2685h + C5126m4.j.f36039e;
    }
}
