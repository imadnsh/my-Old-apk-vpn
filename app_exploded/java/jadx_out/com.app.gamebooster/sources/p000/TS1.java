package p000;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TS1 extends VS1 {

    /* renamed from: h */
    public static final RectF f14718h = new RectF();

    /* renamed from: b */
    public final float f14719b;

    /* renamed from: c */
    public final float f14720c;

    /* renamed from: d */
    public final float f14721d;

    /* renamed from: e */
    public final float f14722e;

    /* renamed from: f */
    public float f14723f;

    /* renamed from: g */
    public float f14724g;

    public TS1(float f, float f2, float f3, float f4) {
        this.f14719b = f;
        this.f14720c = f2;
        this.f14721d = f3;
        this.f14722e = f4;
    }

    @Override // p000.VS1
    /* renamed from: a */
    public final void mo7003a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16263a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f = this.f14721d;
        float f2 = this.f14722e;
        RectF rectF = f14718h;
        rectF.set(this.f14719b, this.f14720c, f, f2);
        path.arcTo(rectF, this.f14723f, this.f14724g, false);
        path.transform(matrix);
    }
}
