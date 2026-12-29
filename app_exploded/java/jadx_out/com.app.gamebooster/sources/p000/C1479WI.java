package p000;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: WI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1479WI extends PW0 {

    /* renamed from: q */
    public final RectF f16834q;

    public C1479WI(DS1 ds1, RectF rectF) {
        super(ds1);
        this.f16834q = rectF;
    }

    @Override // p000.PW0, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C1544XI c1544xi = new C1544XI(this);
        c1544xi.f17557H = this;
        c1544xi.invalidateSelf();
        return c1544xi;
    }

    public C1479WI(C1479WI c1479wi) {
        super(c1479wi);
        this.f16834q = c1479wi.f16834q;
    }
}
