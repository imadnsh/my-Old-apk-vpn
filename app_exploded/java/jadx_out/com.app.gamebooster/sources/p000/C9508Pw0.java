package p000;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Pw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9508Pw0 extends Drawable {

    /* renamed from: a */
    public final Context f12048a;

    /* renamed from: b */
    public final int f12049b;

    /* renamed from: c */
    public final float f12050c;

    /* renamed from: d */
    public final float f12051d;

    /* renamed from: e */
    public final float f12052e;

    /* renamed from: f */
    public final float f12053f;

    /* renamed from: g */
    public C13132sr2 f12054g;

    /* renamed from: h */
    public C0316Ep f12055h;

    /* renamed from: i */
    public final Paint f12056i;

    public C9508Pw0(Context context, int i, float f, float f2, float f3, float f4, C13132sr2 c13132sr2, C0316Ep c0316Ep) {
        this.f12048a = context;
        this.f12049b = i;
        this.f12050c = f;
        this.f12051d = f2;
        this.f12052e = f3;
        this.f12053f = f4;
        this.f12054g = c13132sr2;
        this.f12055h = c0316Ep;
        Paint paint = new Paint();
        paint.setColor(i);
        float m34703X = AbstractC13263th0.m34703X(f3 * 0.5f);
        float f5 = m34703X > 0.5f ? (m34703X - 0.5f) / 0.57735f : 0.0f;
        if (f5 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            paint.setMaskFilter(new BlurMaskFilter(f5, BlurMaskFilter.Blur.NORMAL));
        }
        this.f12056i = paint;
    }

    /* renamed from: a */
    public static float m5772a(float f, Float f2) {
        float floatValue = f - (f2 != null ? f2.floatValue() : 0.0f);
        return floatValue < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : floatValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00bb  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r18) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9508Pw0.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        int alpha = this.f12056i.getAlpha();
        if (alpha == 255) {
            return -1;
        }
        return (1 > alpha || alpha >= 255) ? -2 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f12056i.setAlpha(C10987fk0.m29576l0((Color.alpha(this.f12049b) / 255.0f) * (i / 255.0f) * 255.0f));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f12056i.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
