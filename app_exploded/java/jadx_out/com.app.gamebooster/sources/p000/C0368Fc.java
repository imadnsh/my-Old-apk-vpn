package p000;

import android.graphics.drawable.Drawable;

/* renamed from: Fc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0368Fc implements Drawable.Callback {

    /* renamed from: a */
    public final /* synthetic */ C0568Ic f4392a;

    public C0368Fc(C0568Ic c0568Ic) {
        this.f4392a = c0568Ic;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.f4392a.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.f4392a.scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.f4392a.unscheduleSelf(runnable);
    }
}
