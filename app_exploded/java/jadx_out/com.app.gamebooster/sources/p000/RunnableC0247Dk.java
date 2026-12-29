package p000;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.SystemClock;

/* renamed from: Dk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0247Dk extends C8874Ec0 implements Runnable {

    /* renamed from: d */
    public int f2866d;

    /* renamed from: e */
    public boolean f2867e;

    /* renamed from: f */
    public float f2868f;

    /* renamed from: g */
    public boolean f2869g;

    @Override // p000.C8874Ec0, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int save = canvas.save();
        Rect bounds = getBounds();
        int i = bounds.right - bounds.left;
        int i2 = bounds.bottom - bounds.top;
        float f = this.f2868f;
        if (!this.f2867e) {
            f = 360.0f - f;
        }
        canvas.rotate(f, (i / 2) + r3, (i2 / 2) + r1);
        super.draw(canvas);
        canvas.restoreToCount(save);
        if (this.f2869g) {
            return;
        }
        this.f2869g = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2869g = false;
        this.f2868f += (int) ((20.0f / this.f2866d) * 360.0f);
        invalidateSelf();
    }
}
