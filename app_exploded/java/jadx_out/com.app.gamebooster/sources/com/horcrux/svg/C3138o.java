package com.horcrux.svg;

import android.graphics.Matrix;
import com.facebook.react.bridge.ReadableArray;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0028AQ;
import p000.C1127Qq;
import p000.CK1;

/* renamed from: com.horcrux.svg.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3138o extends AbstractC0028AQ {

    /* renamed from: j */
    public static final float[] f27583j = {1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f};

    /* renamed from: a */
    public CK1 f27584a;

    /* renamed from: b */
    public CK1 f27585b;

    /* renamed from: c */
    public CK1 f27586c;

    /* renamed from: d */
    public CK1 f27587d;

    /* renamed from: e */
    public CK1 f27588e;

    /* renamed from: f */
    public CK1 f27589f;

    /* renamed from: g */
    public ReadableArray f27590g;

    /* renamed from: h */
    public int f27591h;

    /* renamed from: i */
    public Matrix f27592i;

    @Override // com.horcrux.svg.VirtualView
    public final void saveDefinition() {
        if (this.mName != null) {
            C1127Qq c1127Qq = new C1127Qq(2, new CK1[]{this.f27584a, this.f27585b, this.f27586c, this.f27587d, this.f27588e, this.f27589f}, this.f27591h);
            c1127Qq.f12703c = this.f27590g;
            Matrix matrix = this.f27592i;
            if (matrix != null) {
                c1127Qq.f12706f = matrix;
            }
            SvgView svgView = getSvgView();
            if (this.f27591h == 2) {
                c1127Qq.f12707g = svgView.getCanvasBounds();
            }
            svgView.defineBrush(c1127Qq, this.mName);
        }
    }
}
