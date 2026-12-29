package com.horcrux.svg;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0028AQ;
import p000.C1127Qq;
import p000.CK1;

/* renamed from: com.horcrux.svg.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3134k extends AbstractC0028AQ {

    /* renamed from: h */
    public static final float[] f27542h = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};

    /* renamed from: a */
    public CK1 f27543a;

    /* renamed from: b */
    public CK1 f27544b;

    /* renamed from: c */
    public CK1 f27545c;

    /* renamed from: d */
    public CK1 f27546d;

    /* renamed from: e */
    public ReadableArray f27547e;

    /* renamed from: f */
    public int f27548f;

    /* renamed from: g */
    public Matrix f27549g;

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1127Qq c1127Qq = new C1127Qq(1, new CK1[]{this.f27543a, this.f27544b, this.f27545c, this.f27546d}, this.f27548f);
            c1127Qq.f12703c = this.f27547e;
            Matrix matrix = this.f27549g;
            if (matrix != null) {
                c1127Qq.f12706f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.f27548f == 2) {
                c1127Qq.f12707g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1127Qq, this.mName);
        }
    }
}
