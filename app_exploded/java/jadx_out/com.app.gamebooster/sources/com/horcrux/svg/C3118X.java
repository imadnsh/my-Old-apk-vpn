package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import p000.Cg2;

/* renamed from: com.horcrux.svg.X */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3118X extends C3130g {

    /* renamed from: f */
    public float f27471f;

    /* renamed from: g */
    public float f27472g;

    /* renamed from: h */
    public float f27473h;

    /* renamed from: i */
    public float f27474i;

    /* renamed from: j */
    public String f27475j;

    /* renamed from: k */
    public int f27476k;

    @Override // com.horcrux.svg.C3130g, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public final void draw(Canvas canvas, Paint paint, float f) {
        saveDefinition();
    }

    /* renamed from: q */
    public final void m16824q(Canvas canvas, Paint paint, float f, float f2, float f3) {
        if (this.f27475j != null) {
            float f4 = this.f27471f;
            float f5 = this.mScale;
            float f6 = this.f27472g;
            canvas.concat(Cg2.m1306V(new RectF(f4 * f5, f6 * f5, (f4 + this.f27473h) * f5, (f6 + this.f27474i) * f5), new RectF(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, f3), this.f27475j, this.f27476k));
            super.draw(canvas, paint, f);
        }
    }
}
