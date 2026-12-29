package p000;

import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class St2 implements WindowInsetsAnimationControlListener {

    /* renamed from: a */
    public C13953xt2 f14216a = null;

    /* renamed from: b */
    public final /* synthetic */ C11406iG0 f14217b;

    public St2(C11406iG0 c11406iG0) {
        this.f14217b = c11406iG0;
    }

    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) {
        this.f14217b.f47018a.m31459B();
    }

    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) {
        C13953xt2 c13953xt2 = this.f14216a;
        C11406iG0 c11406iG0 = this.f14217b;
        c11406iG0.getClass();
        AbstractC10379bz0.m10865q(c13953xt2, "controller");
        c11406iG0.f47018a.m31459B();
    }

    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        C13953xt2 c13953xt2 = new C13953xt2(windowInsetsAnimationController);
        this.f14216a = c13953xt2;
        C11406iG0 c11406iG0 = this.f14217b;
        c11406iG0.getClass();
        C11569jG0 c11569jG0 = c11406iG0.f47018a;
        c11569jG0.f49898c = null;
        c11569jG0.f49897b = c13953xt2;
        Function1 function1 = (Function1) c11569jG0.f49899d;
        if (function1 != null) {
            function1.invoke(c13953xt2);
        }
        c11569jG0.f49899d = null;
    }
}
