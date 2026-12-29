package p000;

import android.os.Build;
import android.view.View;
import java.util.List;

/* renamed from: Xw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC9940Xw0 extends AbstractC12320nt2 implements Runnable, InterfaceC9255Ld1, View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final Xt2 f18130a;

    /* renamed from: b */
    public boolean f18131b;

    /* renamed from: c */
    public boolean f18132c;

    /* renamed from: d */
    public Qt2 f18133d;

    public RunnableC9940Xw0(Xt2 xt2) {
        super(!xt2.f18093t ? 1 : 0);
        this.f18130a = xt2;
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        this.f18133d = qt2;
        Xt2 xt2 = this.f18130a;
        Fl2 fl2 = xt2.f18091r;
        Mt2 mt2 = qt2.f12764a;
        fl2.m2380f(AbstractC10693du2.m28941h(mt2.mo2445g(8)));
        if (this.f18131b) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f18132c) {
            xt2.f18092s.m2380f(AbstractC10693du2.m28941h(mt2.mo2445g(8)));
            Xt2.m8291b(xt2, qt2);
        }
        return xt2.f18093t ? Qt2.f12763b : qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final void onEnd(C13464ut2 c13464ut2) {
        this.f18131b = false;
        this.f18132c = false;
        Qt2 qt2 = this.f18133d;
        if (c13464ut2.f58704a.mo34462b() > 0 && qt2 != null) {
            Mt2 mt2 = qt2.f12764a;
            Xt2 xt2 = this.f18130a;
            xt2.f18092s.m2380f(AbstractC10693du2.m28941h(mt2.mo2445g(8)));
            xt2.f18091r.m2380f(AbstractC10693du2.m28941h(mt2.mo2445g(8)));
            Xt2.m8291b(xt2, qt2);
        }
        this.f18133d = null;
    }

    @Override // p000.AbstractC12320nt2
    public final void onPrepare(C13464ut2 c13464ut2) {
        this.f18131b = true;
        this.f18132c = true;
        super.onPrepare(c13464ut2);
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        Xt2 xt2 = this.f18130a;
        Xt2.m8291b(xt2, qt2);
        return xt2.f18093t ? Qt2.f12763b : qt2;
    }

    @Override // p000.AbstractC12320nt2
    public final C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        this.f18131b = false;
        return c12157mt2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18131b) {
            this.f18131b = false;
            this.f18132c = false;
            Qt2 qt2 = this.f18133d;
            if (qt2 != null) {
                Xt2 xt2 = this.f18130a;
                xt2.f18092s.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2445g(8)));
                Xt2.m8291b(xt2, qt2);
                this.f18133d = null;
            }
        }
    }
}
