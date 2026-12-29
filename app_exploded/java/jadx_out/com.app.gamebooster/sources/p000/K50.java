package p000;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K50 extends Drawable implements Drawable.Callback, Cd2, Bd2 {

    /* renamed from: a */
    public Cd2 f7608a;

    /* renamed from: c */
    public final Drawable[] f7610c;

    /* renamed from: d */
    public final InterfaceC1035PW[] f7611d;

    /* renamed from: i */
    public final Drawable[] f7616i;

    /* renamed from: j */
    public final int f7617j;

    /* renamed from: k */
    public int f7618k;

    /* renamed from: l */
    public int f7619l;

    /* renamed from: m */
    public long f7620m;

    /* renamed from: n */
    public final int[] f7621n;

    /* renamed from: o */
    public final int[] f7622o;

    /* renamed from: p */
    public int f7623p;

    /* renamed from: q */
    public final boolean[] f7624q;

    /* renamed from: r */
    public int f7625r;

    /* renamed from: s */
    public boolean f7626s;

    /* renamed from: t */
    public final boolean f7627t;

    /* renamed from: b */
    public final C10168aj0 f7609b = new C10168aj0();

    /* renamed from: e */
    public final Rect f7612e = new Rect();

    /* renamed from: f */
    public boolean f7613f = false;

    /* renamed from: g */
    public boolean f7614g = false;

    /* renamed from: h */
    public boolean f7615h = false;

    public K50(Drawable[] drawableArr) {
        Drawable[] drawableArr2;
        this.f7610c = drawableArr;
        int i = 0;
        while (true) {
            drawableArr2 = this.f7610c;
            if (i >= drawableArr2.length) {
                break;
            }
            QF0.m5963Q(drawableArr2[i], this, this);
            i++;
        }
        this.f7611d = new InterfaceC1035PW[drawableArr2.length];
        this.f7627t = true;
        if (!(drawableArr.length >= 1)) {
            throw new IllegalStateException("At least one layer required!");
        }
        this.f7616i = drawableArr;
        int[] iArr = new int[drawableArr.length];
        this.f7621n = iArr;
        int[] iArr2 = new int[drawableArr.length];
        this.f7622o = iArr2;
        this.f7623p = 255;
        boolean[] zArr = new boolean[drawableArr.length];
        this.f7624q = zArr;
        this.f7625r = 0;
        this.f7617j = 2;
        this.f7618k = 2;
        Arrays.fill(iArr, 0);
        iArr[0] = 255;
        Arrays.fill(iArr2, 0);
        iArr2[0] = 255;
        Arrays.fill(zArr, false);
        zArr[0] = true;
    }

    /* renamed from: a */
    public final void m3959a() {
        this.f7625r--;
        invalidateSelf();
    }

    @Override // p000.Cd2
    /* renamed from: b */
    public final void mo1269b(Matrix matrix) {
        Cd2 cd2 = this.f7608a;
        if (cd2 != null) {
            cd2.mo1269b(matrix);
        } else {
            matrix.reset();
        }
    }

    /* renamed from: c */
    public final void m3960c() {
        this.f7618k = 2;
        for (int i = 0; i < this.f7616i.length; i++) {
            this.f7622o[i] = this.f7624q[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    /* renamed from: d */
    public final Drawable m3961d(int i) {
        AbstractC8978Ga2.m2702k(Boolean.valueOf(i >= 0));
        Drawable[] drawableArr = this.f7610c;
        AbstractC8978Ga2.m2702k(Boolean.valueOf(i < drawableArr.length));
        return drawableArr[i];
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean m3963g;
        int i;
        int i2 = this.f7618k;
        Drawable[] drawableArr = this.f7616i;
        int[] iArr = this.f7622o;
        if (i2 == 0) {
            System.arraycopy(iArr, 0, this.f7621n, 0, drawableArr.length);
            this.f7620m = SystemClock.uptimeMillis();
            m3963g = m3963g(this.f7619l == 0 ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            if (!this.f7626s && (i = this.f7617j) >= 0) {
                boolean[] zArr = this.f7624q;
                if (i < zArr.length && zArr[i]) {
                    this.f7626s = true;
                }
            }
            this.f7618k = m3963g ? 2 : 1;
        } else if (i2 != 1) {
            m3963g = true;
        } else {
            AbstractC8978Ga2.m2710o(this.f7619l > 0);
            m3963g = m3963g((SystemClock.uptimeMillis() - this.f7620m) / this.f7619l);
            this.f7618k = m3963g ? 2 : 1;
        }
        for (int i3 = 0; i3 < drawableArr.length; i3++) {
            Drawable drawable = drawableArr[i3];
            int ceil = (int) Math.ceil((iArr[i3] * this.f7623p) / 255.0d);
            if (drawable != null && ceil > 0) {
                this.f7625r++;
                if (this.f7627t) {
                    drawable.mutate();
                }
                drawable.setAlpha(ceil);
                this.f7625r--;
                drawable.draw(canvas);
            }
        }
        if (!m3963g) {
            invalidateSelf();
        } else if (this.f7626s) {
            this.f7626s = false;
        }
    }

    /* renamed from: e */
    public final Drawable m3962e(int i, Drawable drawable) {
        C10168aj0 c10168aj0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException();
        }
        Drawable[] drawableArr = this.f7610c;
        if (!(i < drawableArr.length)) {
            throw new IllegalArgumentException();
        }
        Drawable drawable2 = drawableArr[i];
        if (drawable != drawable2) {
            if (drawable != null && this.f7615h) {
                drawable.mutate();
            }
            QF0.m5963Q(drawableArr[i], null, null);
            QF0.m5963Q(drawable, null, null);
            if (drawable != null && (c10168aj0 = this.f7609b) != null) {
                c10168aj0.m9349a(drawable);
            }
            QF0.m5989u(drawable, this);
            QF0.m5963Q(drawable, this, this);
            this.f7614g = false;
            drawableArr[i] = drawable;
            invalidateSelf();
        }
        return drawable2;
    }

    @Override // p000.Bd2
    /* renamed from: f */
    public final void mo707f(Cd2 cd2) {
        this.f7608a = cd2;
    }

    /* renamed from: g */
    public final boolean m3963g(float f) {
        boolean z = true;
        for (int i = 0; i < this.f7616i.length; i++) {
            boolean z2 = this.f7624q[i];
            int i2 = (int) (((z2 ? 1 : -1) * 255 * f) + this.f7621n[i]);
            int[] iArr = this.f7622o;
            iArr[i] = i2;
            if (i2 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            if (z2 && iArr[i] < 255) {
                z = false;
            }
            if (!z2 && iArr[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f7623p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        int i = 0;
        int i2 = -1;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                i2 = Math.max(i2, drawable.getIntrinsicHeight());
            }
            i++;
        }
        if (i2 > 0) {
            return i2;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        int i = 0;
        int i2 = -1;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                break;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                i2 = Math.max(i2, drawable.getIntrinsicWidth());
            }
            i++;
        }
        if (i2 > 0) {
            return i2;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable[] drawableArr = this.f7610c;
        if (drawableArr.length == 0) {
            return -2;
        }
        int i = -1;
        for (int i2 = 1; i2 < drawableArr.length; i2++) {
            Drawable drawable = drawableArr[i2];
            if (drawable != null) {
                i = Drawable.resolveOpacity(i, drawable.getOpacity());
            }
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i = 0;
        rect.left = 0;
        rect.top = 0;
        rect.right = 0;
        rect.bottom = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return true;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                Rect rect2 = this.f7612e;
                drawable.getPadding(rect2);
                rect.left = Math.max(rect.left, rect2.left);
                rect.top = Math.max(rect.top, rect2.top);
                rect.right = Math.max(rect.right, rect2.right);
                rect.bottom = Math.max(rect.bottom, rect2.bottom);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f7625r == 0) {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        if (!this.f7614g) {
            this.f7613f = false;
            int i = 0;
            while (true) {
                Drawable[] drawableArr = this.f7610c;
                boolean z = true;
                if (i >= drawableArr.length) {
                    break;
                }
                Drawable drawable = drawableArr[i];
                boolean z2 = this.f7613f;
                if (drawable == null || !drawable.isStateful()) {
                    z = false;
                }
                this.f7613f = z2 | z;
                i++;
            }
            this.f7614g = true;
        }
        return this.f7613f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                this.f7615h = true;
                return this;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.mutate();
            }
            i++;
        }
    }

    @Override // p000.Cd2
    /* renamed from: o */
    public final void mo1270o(RectF rectF) {
        Cd2 cd2 = this.f7608a;
        if (cd2 != null) {
            cd2.mo1270o(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setBounds(rect);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        int i2 = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i2 >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i2];
            if (drawable != null && drawable.setLevel(i)) {
                z = true;
            }
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return z;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null && drawable.setState(iArr)) {
                z = true;
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f7623p != i) {
            this.f7623p = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        C10168aj0 c10168aj0 = this.f7609b;
        c10168aj0.f20292e = colorFilter;
        int i = 0;
        c10168aj0.f20289b = colorFilter != null;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z) {
        this.f7609b.f20290c = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setDither(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z) {
        this.f7609b.f20291d = z ? 1 : 0;
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setFilterBitmap(z);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f2) {
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setHotspot(f, f2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        int i = 0;
        while (true) {
            Drawable[] drawableArr = this.f7610c;
            if (i >= drawableArr.length) {
                return visible;
            }
            Drawable drawable = drawableArr[i];
            if (drawable != null) {
                drawable.setVisible(z, z2);
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
