package p000;

import android.graphics.Color;
import android.graphics.Matrix;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: HX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0500HX {

    /* renamed from: a */
    public float f5831a;

    /* renamed from: b */
    public float f5832b;

    /* renamed from: c */
    public float f5833c;

    /* renamed from: d */
    public int f5834d;

    /* renamed from: e */
    public float[] f5835e = null;

    public C0500HX(C0500HX c0500hx) {
        this.f5831a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f5832b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f5833c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f5834d = 0;
        this.f5831a = c0500hx.f5831a;
        this.f5832b = c0500hx.f5832b;
        this.f5833c = c0500hx.f5833c;
        this.f5834d = c0500hx.f5834d;
    }

    /* renamed from: a */
    public final void m3221a(int i, CI0 ci0) {
        int alpha = Color.alpha(this.f5834d);
        int m36260c = AbstractC14135z01.m36260c(i);
        Matrix matrix = AbstractC11644jl2.f50351a;
        int i2 = (int) ((((alpha / 255.0f) * m36260c) / 255.0f) * 255.0f);
        if (i2 <= 0) {
            ci0.clearShadowLayer();
        } else {
            ci0.setShadowLayer(Math.max(this.f5831a, Float.MIN_VALUE), this.f5832b, this.f5833c, Color.argb(i2, Color.red(this.f5834d), Color.green(this.f5834d), Color.blue(this.f5834d)));
        }
    }

    /* renamed from: b */
    public final void m3222b(int i) {
        this.f5834d = Color.argb(Math.round((AbstractC14135z01.m36260c(i) * Color.alpha(this.f5834d)) / 255.0f), Color.red(this.f5834d), Color.green(this.f5834d), Color.blue(this.f5834d));
    }

    /* renamed from: c */
    public final void m3223c(Matrix matrix) {
        if (this.f5835e == null) {
            this.f5835e = new float[2];
        }
        float[] fArr = this.f5835e;
        fArr[0] = this.f5832b;
        fArr[1] = this.f5833c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f5835e;
        this.f5832b = fArr2[0];
        this.f5833c = fArr2[1];
        this.f5831a = matrix.mapRadius(this.f5831a);
    }
}
