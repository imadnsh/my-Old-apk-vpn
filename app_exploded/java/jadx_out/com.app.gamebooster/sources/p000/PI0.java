package p000;

import android.view.View;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PI0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ int f11466a;

    /* renamed from: b */
    public final /* synthetic */ Object f11467b;

    public /* synthetic */ PI0(Object obj, int i) {
        this.f11466a = i;
        this.f11467b = obj;
    }

    /* renamed from: a */
    private final void m5587a(Animation animation) {
    }

    /* renamed from: b */
    private final void m5588b(Animation animation) {
    }

    /* renamed from: c */
    private final void m5589c(Animation animation) {
    }

    /* renamed from: d */
    private final void m5590d(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        InterfaceC11049g42 interfaceC11049g42;
        switch (this.f11466a) {
            case 0:
                AbstractC10379bz0.m10865q(animation, "anim");
                ((C1306Te) ((RI0) this.f11467b)).m7048i();
                break;
            case 1:
                AbstractC10379bz0.m10865q(animation, "animation");
                C10116aN1 fragment$react_native_screens_release = ((C12073mN1) this.f11467b).getFragment$react_native_screens_release();
                fragment$react_native_screens_release.m6351k(true);
                View view = fragment$react_native_screens_release.getView();
                ViewParent parent = view != null ? view.getParent() : null;
                if (parent instanceof WM1) {
                    WM1 wm1 = (WM1) parent;
                    if (!wm1.f16885n) {
                        wm1.m7912k();
                    }
                }
                DM1 screen = fragment$react_native_screens_release.getScreen();
                if (screen.f2618q) {
                    screen.f2618q = false;
                    DM1.m1503b(screen);
                    break;
                }
                break;
            case 2:
                C12213nC1 c12213nC1 = (C12213nC1) this.f11467b;
                if (!c12213nC1.f46879c) {
                    c12213nC1.m30177l();
                    break;
                } else {
                    c12213nC1.f46902z.setAlpha(255);
                    c12213nC1.f46902z.start();
                    if (c12213nC1.f46871E && (interfaceC11049g42 = c12213nC1.f46878b) != null) {
                        C8585zg c8585zg = (C8585zg) interfaceC11049g42;
                        SwipeRefreshLayoutManager.addEventEmitters$lambda$0((S92) c8585zg.f61926b, (C12213nC1) c8585zg.f61927c);
                    }
                    c12213nC1.f46890n = c12213nC1.f46896t.getTop();
                    break;
                }
                break;
            default:
                AbstractC11375i42 abstractC11375i42 = (AbstractC11375i42) this.f11467b;
                C10396c42 c10396c42 = new C10396c42(abstractC11375i42, 1);
                abstractC11375i42.f46868B = c10396c42;
                c10396c42.setDuration(150L);
                C0801Lw c0801Lw = abstractC11375i42.f46896t;
                c0801Lw.f9026a = null;
                c0801Lw.clearAnimation();
                abstractC11375i42.f46896t.startAnimation(abstractC11375i42.f46868B);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        String str;
        switch (this.f11466a) {
            case 0:
                str = "anim";
                break;
            case 1:
                str = "animation";
                break;
            case 2:
            default:
                return;
        }
        AbstractC10379bz0.m10865q(animation, str);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.f11466a) {
            case 0:
                AbstractC10379bz0.m10865q(animation, "anim");
                break;
            case 1:
                AbstractC10379bz0.m10865q(animation, "animation");
                ((C12073mN1) this.f11467b).getFragment$react_native_screens_release().m6351k(false);
                break;
        }
    }
}
