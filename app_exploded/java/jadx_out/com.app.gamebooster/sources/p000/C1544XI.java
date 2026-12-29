package p000;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: XI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1544XI extends RW0 {

    /* renamed from: I */
    public static final /* synthetic */ int f17556I = 0;

    /* renamed from: H */
    public C1479WI f17557H;

    @Override // p000.RW0
    /* renamed from: f */
    public final void mo6406f(Canvas canvas) {
        if (this.f17557H.f16834q.isEmpty()) {
            super.mo6406f(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f17557H.f16834q);
        super.mo6406f(canvas);
        canvas.restore();
    }

    @Override // p000.RW0, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f17557H = new C1479WI(this.f17557H);
        return this;
    }

    /* renamed from: w */
    public final void m8185w(float f, float f2, float f3, float f4) {
        RectF rectF = this.f17557H.f16834q;
        if (f == rectF.left && f2 == rectF.top && f3 == rectF.right && f4 == rectF.bottom) {
            return;
        }
        rectF.set(f, f2, f3, f4);
        invalidateSelf();
    }
}
