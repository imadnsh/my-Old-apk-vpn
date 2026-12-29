package p000;

import android.graphics.Matrix;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: am2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10179am2 extends AbstractC10342bm2 {

    /* renamed from: a */
    public final Matrix f20319a;

    /* renamed from: b */
    public final ArrayList f20320b;

    /* renamed from: c */
    public float f20321c;

    /* renamed from: d */
    public float f20322d;

    /* renamed from: e */
    public float f20323e;

    /* renamed from: f */
    public float f20324f;

    /* renamed from: g */
    public float f20325g;

    /* renamed from: h */
    public float f20326h;

    /* renamed from: i */
    public float f20327i;

    /* renamed from: j */
    public final Matrix f20328j;

    /* renamed from: k */
    public String f20329k;

    public C10179am2() {
        this.f20319a = new Matrix();
        this.f20320b = new ArrayList();
        this.f20321c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20322d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20323e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20324f = 1.0f;
        this.f20325g = 1.0f;
        this.f20326h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20327i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20328j = new Matrix();
        this.f20329k = null;
    }

    @Override // p000.AbstractC10342bm2
    /* renamed from: a */
    public final boolean mo9048a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f20320b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((AbstractC10342bm2) arrayList.get(i)).mo9048a()) {
                return true;
            }
            i++;
        }
    }

    @Override // p000.AbstractC10342bm2
    /* renamed from: b */
    public final boolean mo9049b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.f20320b;
            if (i >= arrayList.size()) {
                return z;
            }
            z |= ((AbstractC10342bm2) arrayList.get(i)).mo9049b(iArr);
            i++;
        }
    }

    /* renamed from: c */
    public final void m9366c() {
        Matrix matrix = this.f20328j;
        matrix.reset();
        matrix.postTranslate(-this.f20322d, -this.f20323e);
        matrix.postScale(this.f20324f, this.f20325g);
        matrix.postRotate(this.f20321c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        matrix.postTranslate(this.f20326h + this.f20322d, this.f20327i + this.f20323e);
    }

    public String getGroupName() {
        return this.f20329k;
    }

    public Matrix getLocalMatrix() {
        return this.f20328j;
    }

    public float getPivotX() {
        return this.f20322d;
    }

    public float getPivotY() {
        return this.f20323e;
    }

    public float getRotation() {
        return this.f20321c;
    }

    public float getScaleX() {
        return this.f20324f;
    }

    public float getScaleY() {
        return this.f20325g;
    }

    public float getTranslateX() {
        return this.f20326h;
    }

    public float getTranslateY() {
        return this.f20327i;
    }

    public void setPivotX(float f) {
        if (f != this.f20322d) {
            this.f20322d = f;
            m9366c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.f20323e) {
            this.f20323e = f;
            m9366c();
        }
    }

    public void setRotation(float f) {
        if (f != this.f20321c) {
            this.f20321c = f;
            m9366c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f20324f) {
            this.f20324f = f;
            m9366c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.f20325g) {
            this.f20325g = f;
            m9366c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f20326h) {
            this.f20326h = f;
            m9366c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f20327i) {
            this.f20327i = f;
            m9366c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C10179am2(C10179am2 c10179am2, C1969bi c1969bi) {
        Yl2 yl2;
        this.f20319a = new Matrix();
        this.f20320b = new ArrayList();
        this.f20321c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20322d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20323e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20324f = 1.0f;
        this.f20325g = 1.0f;
        this.f20326h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f20327i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Matrix matrix = new Matrix();
        this.f20328j = matrix;
        this.f20329k = null;
        this.f20321c = c10179am2.f20321c;
        this.f20322d = c10179am2.f20322d;
        this.f20323e = c10179am2.f20323e;
        this.f20324f = c10179am2.f20324f;
        this.f20325g = c10179am2.f20325g;
        this.f20326h = c10179am2.f20326h;
        this.f20327i = c10179am2.f20327i;
        String str = c10179am2.f20329k;
        this.f20329k = str;
        if (str != null) {
            c1969bi.put(str, this);
        }
        matrix.set(c10179am2.f20328j);
        ArrayList arrayList = c10179am2.f20320b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C10179am2) {
                this.f20320b.add(new C10179am2((C10179am2) obj, c1969bi));
            } else {
                if (obj instanceof Zl2) {
                    Zl2 zl2 = (Zl2) obj;
                    Zl2 zl22 = new Zl2(zl2);
                    zl22.f19565e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    zl22.f19567g = 1.0f;
                    zl22.f19568h = 1.0f;
                    zl22.f19569i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    zl22.f19570j = 1.0f;
                    zl22.f19571k = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    zl22.f19572l = Paint.Cap.BUTT;
                    zl22.f19573m = Paint.Join.MITER;
                    zl22.f19574n = 4.0f;
                    zl22.f19564d = zl2.f19564d;
                    zl22.f19565e = zl2.f19565e;
                    zl22.f19567g = zl2.f19567g;
                    zl22.f19566f = zl2.f19566f;
                    zl22.f22769c = zl2.f22769c;
                    zl22.f19568h = zl2.f19568h;
                    zl22.f19569i = zl2.f19569i;
                    zl22.f19570j = zl2.f19570j;
                    zl22.f19571k = zl2.f19571k;
                    zl22.f19572l = zl2.f19572l;
                    zl22.f19573m = zl2.f19573m;
                    zl22.f19574n = zl2.f19574n;
                    yl2 = zl22;
                } else if (obj instanceof Yl2) {
                    yl2 = new Yl2((Yl2) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f20320b.add(yl2);
                Object obj2 = yl2.f22768b;
                if (obj2 != null) {
                    c1969bi.put(obj2, yl2);
                }
            }
        }
    }
}
