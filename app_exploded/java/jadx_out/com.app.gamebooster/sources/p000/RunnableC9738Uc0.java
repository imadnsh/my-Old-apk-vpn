package p000;

import androidx.fragment.app.AbstractComponentCallbacksC1822o;

/* renamed from: Uc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC9738Uc0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15595a;

    /* renamed from: b */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f15596b;

    public /* synthetic */ RunnableC9738Uc0(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, int i) {
        this.f15595a = i;
        this.f15596b = abstractComponentCallbacksC1822o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15595a) {
            case 0:
                this.f15596b.startPostponedEnterTransition();
                break;
            default:
                this.f15596b.callStartTransitionListener(false);
                break;
        }
    }
}
