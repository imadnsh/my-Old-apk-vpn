package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* renamed from: tg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13260tg0 extends Drawable implements InterfaceC14074yg0, Animatable {

    /* renamed from: a */
    public final C0505Hc f57889a;

    /* renamed from: b */
    public boolean f57890b;

    /* renamed from: c */
    public boolean f57891c;

    /* renamed from: d */
    public boolean f57892d;

    /* renamed from: f */
    public int f57894f;

    /* renamed from: h */
    public boolean f57896h;

    /* renamed from: i */
    public Paint f57897i;

    /* renamed from: j */
    public Rect f57898j;

    /* renamed from: e */
    public boolean f57893e = true;

    /* renamed from: g */
    public final int f57895g = -1;

    public C13260tg0(C0505Hc c0505Hc) {
        this.f57889a = c0505Hc;
    }

    /* renamed from: a */
    public final void m34679a() {
        H02.m2939n(!this.f57892d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        C8666Ag0 c8666Ag0 = (C8666Ag0) this.f57889a.f5867b;
        if (c8666Ag0.f417a.f2741l.f1200c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f57890b) {
            return;
        }
        this.f57890b = true;
        ArrayList arrayList = c8666Ag0.f419c;
        if (c8666Ag0.f426j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean isEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (isEmpty && !c8666Ag0.f422f) {
            c8666Ag0.f422f = true;
            c8666Ag0.f426j = false;
            c8666Ag0.m264a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f57892d) {
            return;
        }
        if (this.f57896h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f57898j == null) {
                this.f57898j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f57898j);
            this.f57896h = false;
        }
        C8666Ag0 c8666Ag0 = (C8666Ag0) this.f57889a.f5867b;
        C13912xg0 c13912xg0 = c8666Ag0.f425i;
        Bitmap bitmap = c13912xg0 != null ? c13912xg0.f60517g : c8666Ag0.f428l;
        if (this.f57898j == null) {
            this.f57898j = new Rect();
        }
        Rect rect = this.f57898j;
        if (this.f57897i == null) {
            this.f57897i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f57897i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f57889a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((C8666Ag0) this.f57889a.f5867b).f432p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((C8666Ag0) this.f57889a.f5867b).f431o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f57890b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f57896h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.f57897i == null) {
            this.f57897i = new Paint(2);
        }
        this.f57897i.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f57897i == null) {
            this.f57897i = new Paint(2);
        }
        this.f57897i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        H02.m2939n(!this.f57892d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f57893e = z;
        if (!z) {
            this.f57890b = false;
            C8666Ag0 c8666Ag0 = (C8666Ag0) this.f57889a.f5867b;
            ArrayList arrayList = c8666Ag0.f419c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                c8666Ag0.f422f = false;
            }
        } else if (this.f57891c) {
            m34679a();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f57891c = true;
        this.f57894f = 0;
        if (this.f57893e) {
            m34679a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f57891c = false;
        this.f57890b = false;
        C8666Ag0 c8666Ag0 = (C8666Ag0) this.f57889a.f5867b;
        ArrayList arrayList = c8666Ag0.f419c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            c8666Ag0.f422f = false;
        }
    }
}
