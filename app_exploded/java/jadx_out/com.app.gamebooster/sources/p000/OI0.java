package p000;

import android.util.SparseArray;
import android.view.animation.Animation;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OI0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ QI0 f10808a;

    /* renamed from: b */
    public final /* synthetic */ int f10809b;

    public OI0(QI0 qi0, int i) {
        this.f10808a = qi0;
        this.f10809b = i;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        SparseArray sparseArray;
        AbstractC10379bz0.m10865q(animation, "animation");
        sparseArray = this.f10808a.layoutHandlers;
        sparseArray.remove(this.f10809b);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        SparseArray sparseArray;
        AbstractC10379bz0.m10865q(animation, "animation");
        sparseArray = this.f10808a.layoutHandlers;
        sparseArray.put(this.f10809b, (InterfaceC10760eJ0) animation);
    }
}
