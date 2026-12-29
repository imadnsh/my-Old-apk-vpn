package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: Ec0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C8874Ec0 extends Drawable implements Drawable.Callback, Cd2, Bd2, InterfaceC1035PW {

    /* renamed from: a */
    public Drawable f3524a;

    /* renamed from: b */
    public final C10168aj0 f3525b = new C10168aj0();

    /* renamed from: c */
    public Cd2 f3526c;

    static {
        new Matrix();
    }

    public C8874Ec0(Drawable drawable) {
        this.f3524a = drawable;
        QF0.m5963Q(drawable, this, this);
    }

    @Override // p000.Cd2
    /* renamed from: b */
    public void mo1269b(Matrix matrix) {
        m1920t(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // p000.InterfaceC1035PW
    /* renamed from: e */
    public final Drawable mo1918e(Drawable drawable) {
        return mo1921u(drawable);
    }

    @Override // p000.Bd2
    /* renamed from: f */
    public final void mo707f(Cd2 cd2) {
        this.f3526c = cd2;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f3524a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f3524a;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f3524a;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // p000.Cd2
    /* renamed from: o */
    public final void mo1270o(RectF rectF) {
        Cd2 cd2 = this.f3526c;
        if (cd2 != null) {
            cd2.mo1270o(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.onLevelChange(i) : drawable.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3524a;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Override // p000.InterfaceC1035PW
    /* renamed from: q */
    public final Drawable mo1919q() {
        return this.f3524a;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f3525b.f20288a = i;
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C10168aj0 c10168aj0 = this.f3525b;
        c10168aj0.f20292e = colorFilter;
        c10168aj0.f20289b = colorFilter != null;
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.f3525b.f20290c = z ? 1 : 0;
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.f3525b.f20291d = z ? 1 : 0;
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setFilterBitmap(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        Drawable drawable = this.f3524a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f3524a;
        return drawable == null ? visible : drawable.setVisible(z, z2);
    }

    /* renamed from: t */
    public final void m1920t(Matrix matrix) {
        Cd2 cd2 = this.f3526c;
        if (cd2 != null) {
            cd2.mo1269b(matrix);
        } else {
            matrix.reset();
        }
    }

    /* renamed from: u */
    public Drawable mo1921u(Drawable drawable) {
        C10168aj0 c10168aj0;
        Drawable drawable2 = this.f3524a;
        QF0.m5963Q(drawable2, null, null);
        QF0.m5963Q(drawable, null, null);
        if (drawable != null && (c10168aj0 = this.f3525b) != null) {
            c10168aj0.m9349a(drawable);
        }
        QF0.m5989u(drawable, this);
        QF0.m5963Q(drawable, this, this);
        this.f3524a = drawable;
        invalidateSelf();
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
