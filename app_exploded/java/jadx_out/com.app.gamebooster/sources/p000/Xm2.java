package p000;

import android.hardware.display.DisplayManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Xm2 implements DisplayManager.DisplayListener {

    /* renamed from: a */
    public final DisplayManager f17989a;

    /* renamed from: b */
    public final /* synthetic */ Zm2 f17990b;

    public Xm2(Zm2 zm2, DisplayManager displayManager) {
        this.f17990b = zm2;
        this.f17989a = displayManager;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            Zm2.m9050a(this.f17990b, this.f17989a.getDisplay(0));
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
