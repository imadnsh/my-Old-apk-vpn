package com.horcrux.svg;

import android.graphics.Matrix;
import com.unity3d.services.UnityAdsConstants;
import p000.C1127Qq;
import p000.CK1;

/* renamed from: com.horcrux.svg.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3137n extends C3130g {

    /* renamed from: s */
    public static final float[] f27569s = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};

    /* renamed from: f */
    public CK1 f27570f;

    /* renamed from: g */
    public CK1 f27571g;

    /* renamed from: h */
    public CK1 f27572h;

    /* renamed from: i */
    public CK1 f27573i;

    /* renamed from: j */
    public int f27574j;

    /* renamed from: k */
    public int f27575k;

    /* renamed from: l */
    public float f27576l;

    /* renamed from: m */
    public float f27577m;

    /* renamed from: n */
    public float f27578n;

    /* renamed from: o */
    public float f27579o;

    /* renamed from: p */
    public String f27580p;

    /* renamed from: q */
    public int f27581q;

    /* renamed from: r */
    public Matrix f27582r;

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1127Qq c1127Qq = new C1127Qq(3, new CK1[]{this.f27570f, this.f27571g, this.f27572h, this.f27573i}, this.f27574j);
            c1127Qq.f12705e = this.f27575k == 1;
            c1127Qq.f12708h = this;
            Matrix matrix = this.f27582r;
            if (matrix != null) {
                c1127Qq.f12706f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.f27574j == 2 || this.f27575k == 2) {
                c1127Qq.f12707g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1127Qq, this.mName);
        }
    }
}
