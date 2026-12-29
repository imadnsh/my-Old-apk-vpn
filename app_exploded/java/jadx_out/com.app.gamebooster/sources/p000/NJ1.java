package p000;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NJ1 extends Drawable {

    /* renamed from: a */
    public float f10050a;

    /* renamed from: b */
    public final Paint f10051b;

    /* renamed from: c */
    public final RectF f10052c;

    /* renamed from: d */
    public final Rect f10053d;

    /* renamed from: e */
    public float f10054e;

    /* renamed from: h */
    public ColorStateList f10057h;

    /* renamed from: i */
    public PorterDuffColorFilter f10058i;

    /* renamed from: j */
    public ColorStateList f10059j;

    /* renamed from: f */
    public boolean f10055f = false;

    /* renamed from: g */
    public boolean f10056g = true;

    /* renamed from: k */
    public PorterDuff.Mode f10060k = PorterDuff.Mode.SRC_IN;

    public NJ1(ColorStateList colorStateList, float f) {
        this.f10050a = f;
        Paint paint = new Paint(5);
        this.f10051b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f10057h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f10057h.getDefaultColor()));
        this.f10052c = new RectF();
        this.f10053d = new Rect();
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m4929a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public final void m4930b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f = rect.left;
        float f2 = rect.top;
        float f3 = rect.right;
        float f4 = rect.bottom;
        RectF rectF = this.f10052c;
        rectF.set(f, f2, f3, f4);
        Rect rect2 = this.f10053d;
        rect2.set(rect);
        if (this.f10055f) {
            rect2.inset((int) Math.ceil(OJ1.m5193a(this.f10054e, this.f10050a, this.f10056g)), (int) Math.ceil(OJ1.m5194b(this.f10054e, this.f10050a, this.f10056g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        PorterDuffColorFilter porterDuffColorFilter = this.f10058i;
        Paint paint = this.f10051b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z = false;
        } else {
            paint.setColorFilter(this.f10058i);
            z = true;
        }
        RectF rectF = this.f10052c;
        float f = this.f10050a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f10053d, this.f10050a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f10059j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f10057h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m4930b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f10057h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f10051b;
        boolean z = colorForState != paint.getColor();
        if (z) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f10059j;
        if (colorStateList2 == null || (mode = this.f10060k) == null) {
            return z;
        }
        this.f10058i = m4929a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f10051b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f10051b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f10059j = colorStateList;
        this.f10058i = m4929a(colorStateList, this.f10060k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f10060k = mode;
        this.f10058i = m4929a(this.f10059j, mode);
        invalidateSelf();
    }
}
