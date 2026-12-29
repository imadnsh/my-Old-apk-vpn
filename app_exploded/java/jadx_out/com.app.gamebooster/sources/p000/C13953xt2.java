package p000;

import android.graphics.Insets;
import android.view.WindowInsetsAnimationController;

/* renamed from: xt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13953xt2 {

    /* renamed from: a */
    public final Q22 f60727a;

    public C13953xt2(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f60727a = new Q22(windowInsetsAnimationController);
    }

    /* renamed from: a */
    public final void m35891a(boolean z) {
        ((WindowInsetsAnimationController) this.f60727a.f12171a).finish(z);
    }

    /* renamed from: b */
    public final C9670Sw0 m35892b() {
        Insets currentInsets;
        currentInsets = ((WindowInsetsAnimationController) this.f60727a.f12171a).getCurrentInsets();
        return C9670Sw0.m6814d(currentInsets);
    }
}
