package p000;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class RG0 {

    /* renamed from: a */
    public final C13393uU0 f12989a;

    /* renamed from: b */
    public final Object f12990b;

    /* renamed from: c */
    public Object f12991c;

    /* renamed from: d */
    public final Interpolator f12992d;

    /* renamed from: e */
    public final Interpolator f12993e;

    /* renamed from: f */
    public final Interpolator f12994f;

    /* renamed from: g */
    public final float f12995g;

    /* renamed from: h */
    public Float f12996h;

    /* renamed from: i */
    public float f12997i;

    /* renamed from: j */
    public float f12998j;

    /* renamed from: k */
    public int f12999k;

    /* renamed from: l */
    public int f13000l;

    /* renamed from: m */
    public float f13001m;

    /* renamed from: n */
    public float f13002n;

    /* renamed from: o */
    public PointF f13003o;

    /* renamed from: p */
    public PointF f13004p;

    public RG0(C13393uU0 c13393uU0, Object obj, Object obj2, Interpolator interpolator, float f, Float f2) {
        this.f12997i = -3987645.8f;
        this.f12998j = -3987645.8f;
        this.f12999k = 784923401;
        this.f13000l = 784923401;
        this.f13001m = Float.MIN_VALUE;
        this.f13002n = Float.MIN_VALUE;
        this.f13003o = null;
        this.f13004p = null;
        this.f12989a = c13393uU0;
        this.f12990b = obj;
        this.f12991c = obj2;
        this.f12992d = interpolator;
        this.f12993e = null;
        this.f12994f = null;
        this.f12995g = f;
        this.f12996h = f2;
    }

    /* renamed from: a */
    public final float m6318a() {
        if (this.f12989a == null) {
            return 1.0f;
        }
        if (this.f13002n == Float.MIN_VALUE) {
            if (this.f12996h == null) {
                this.f13002n = 1.0f;
            } else {
                this.f13002n = (float) (m6319b() + ((this.f12996h.floatValue() - this.f12995g) / (r1.f58478m - r1.f58477l)));
            }
        }
        return this.f13002n;
    }

    /* renamed from: b */
    public final float m6319b() {
        C13393uU0 c13393uU0 = this.f12989a;
        if (c13393uU0 == null) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (this.f13001m == Float.MIN_VALUE) {
            float f = c13393uU0.f58477l;
            this.f13001m = (this.f12995g - f) / (c13393uU0.f58478m - f);
        }
        return this.f13001m;
    }

    /* renamed from: c */
    public final boolean m6320c() {
        return this.f12992d == null && this.f12993e == null && this.f12994f == null;
    }

    public final String toString() {
        return "Keyframe{startValue=" + this.f12990b + ", endValue=" + this.f12991c + ", startFrame=" + this.f12995g + ", endFrame=" + this.f12996h + ", interpolator=" + this.f12992d + '}';
    }

    public RG0(C13393uU0 c13393uU0, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f) {
        this.f12997i = -3987645.8f;
        this.f12998j = -3987645.8f;
        this.f12999k = 784923401;
        this.f13000l = 784923401;
        this.f13001m = Float.MIN_VALUE;
        this.f13002n = Float.MIN_VALUE;
        this.f13003o = null;
        this.f13004p = null;
        this.f12989a = c13393uU0;
        this.f12990b = obj;
        this.f12991c = obj2;
        this.f12992d = null;
        this.f12993e = interpolator;
        this.f12994f = interpolator2;
        this.f12995g = f;
        this.f12996h = null;
    }

    public RG0(C13393uU0 c13393uU0, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.f12997i = -3987645.8f;
        this.f12998j = -3987645.8f;
        this.f12999k = 784923401;
        this.f13000l = 784923401;
        this.f13001m = Float.MIN_VALUE;
        this.f13002n = Float.MIN_VALUE;
        this.f13003o = null;
        this.f13004p = null;
        this.f12989a = c13393uU0;
        this.f12990b = obj;
        this.f12991c = obj2;
        this.f12992d = interpolator;
        this.f12993e = interpolator2;
        this.f12994f = interpolator3;
        this.f12995g = f;
        this.f12996h = f2;
    }

    public RG0(Object obj) {
        this.f12997i = -3987645.8f;
        this.f12998j = -3987645.8f;
        this.f12999k = 784923401;
        this.f13000l = 784923401;
        this.f13001m = Float.MIN_VALUE;
        this.f13002n = Float.MIN_VALUE;
        this.f13003o = null;
        this.f13004p = null;
        this.f12989a = null;
        this.f12990b = obj;
        this.f12991c = obj;
        this.f12992d = null;
        this.f12993e = null;
        this.f12994f = null;
        this.f12995g = Float.MIN_VALUE;
        this.f12996h = Float.valueOf(Float.MAX_VALUE);
    }

    public RG0(C11144gi0 c11144gi0, C11144gi0 c11144gi02) {
        this.f12997i = -3987645.8f;
        this.f12998j = -3987645.8f;
        this.f12999k = 784923401;
        this.f13000l = 784923401;
        this.f13001m = Float.MIN_VALUE;
        this.f13002n = Float.MIN_VALUE;
        this.f13003o = null;
        this.f13004p = null;
        this.f12989a = null;
        this.f12990b = c11144gi0;
        this.f12991c = c11144gi02;
        this.f12992d = null;
        this.f12993e = null;
        this.f12994f = null;
        this.f12995g = Float.MIN_VALUE;
        this.f12996h = Float.valueOf(Float.MAX_VALUE);
    }
}
