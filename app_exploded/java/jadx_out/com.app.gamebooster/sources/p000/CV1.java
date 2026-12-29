package p000;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class CV1 extends TC1 {

    /* renamed from: a */
    public View f1950a;

    /* renamed from: b */
    public boolean f1951b;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EnumC9441Op1 pointerEvents = getPointerEvents();
        EnumC9441Op1.f11158a.getClass();
        if (C13916xh1.m35821a(pointerEvents)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public final void m1216i(boolean z) {
        GV1 gv1;
        removeView(this.f1950a);
        if (z) {
            FV1 fv1 = new FV1(getContext());
            fv1.f4285a = this;
            fv1.getHolder().addCallback(fv1);
            gv1 = fv1;
        } else {
            gv1 = new GV1(getContext(), this);
        }
        this.f1950a = gv1;
        addView(gv1);
        if (getWidth() > 0 || getHeight() > 0) {
            this.f1950a.layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f1950a.layout(0, 0, i3 - i, i4 - i2);
    }

    public abstract void registerView(int i);

    public abstract void setDebugMode(boolean z);

    public void setHighBitDepth(boolean z) {
        if (this.f1951b == z) {
            return;
        }
        this.f1951b = z;
        if (this.f1950a instanceof FV1) {
            m1216i(true);
        }
    }

    public void setOpaque(boolean z) {
        if (z && (this.f1950a instanceof GV1)) {
            m1216i(true);
        } else {
            if (z || !(this.f1950a instanceof FV1)) {
                return;
            }
            m1216i(false);
        }
    }

    public abstract void surfaceDestroyed();

    public abstract void unregisterView();
}
