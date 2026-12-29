package p000;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: Kg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9207Kg1 extends C8874Ec0 {

    /* renamed from: d */
    public final Matrix f8105d;

    /* renamed from: e */
    public final int f8106e;

    /* renamed from: f */
    public final int f8107f;

    /* renamed from: g */
    public final Matrix f8108g;

    /* renamed from: h */
    public final RectF f8109h;

    public C9207Kg1(BitmapDrawable bitmapDrawable, int i, int i2) {
        super(bitmapDrawable);
        this.f8105d = new Matrix();
        this.f8106e = i - (i % 90);
        this.f8107f = (i2 < 0 || i2 > 8) ? 0 : i2;
        this.f8108g = new Matrix();
        this.f8109h = new RectF();
    }

    @Override // p000.C8874Ec0, p000.Cd2
    /* renamed from: b */
    public final void mo1269b(Matrix matrix) {
        AbstractC10379bz0.m10865q(matrix, "transform");
        m1920t(matrix);
        Matrix matrix2 = this.f8105d;
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this.f8106e <= 0 && ((i = this.f8107f) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.concat(this.f8105d);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = this.f8107f;
        return (i == 5 || i == 7 || this.f8106e % 180 != 0) ? super.getIntrinsicWidth() : super.getIntrinsicHeight();
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = this.f8107f;
        return (i == 5 || i == 7 || this.f8106e % 180 != 0) ? super.getIntrinsicHeight() : super.getIntrinsicWidth();
    }

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "bounds");
        Drawable drawable = this.f3524a;
        if (drawable == null) {
            return;
        }
        int i = this.f8107f;
        int i2 = this.f8106e;
        if (i2 <= 0 && (i == 0 || i == 1)) {
            drawable.setBounds(rect);
            return;
        }
        Matrix matrix = this.f8105d;
        if (i == 2) {
            matrix.setScale(-1.0f, 1.0f);
        } else if (i == 7) {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(-1.0f, 1.0f);
        } else if (i == 4) {
            matrix.setScale(1.0f, -1.0f);
        } else if (i != 5) {
            matrix.setRotate(i2, rect.centerX(), rect.centerY());
        } else {
            matrix.setRotate(270.0f, rect.centerX(), rect.centerY());
            matrix.postScale(1.0f, -1.0f);
        }
        Matrix matrix2 = this.f8108g;
        matrix2.reset();
        matrix.invert(matrix2);
        RectF rectF = this.f8109h;
        rectF.set(rect);
        matrix2.mapRect(rectF);
        drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }
}
