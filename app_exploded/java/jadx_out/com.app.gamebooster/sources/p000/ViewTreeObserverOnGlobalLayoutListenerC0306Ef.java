package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ef */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0306Ef implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    public final /* synthetic */ int f3554a;

    /* renamed from: b */
    public final /* synthetic */ Object f3555b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0306Ef(Object obj, int i) {
        this.f3554a = i;
        this.f3555b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f3554a) {
            case 0:
                C0913Nf c0913Nf = (C0913Nf) this.f3555b;
                if (!c0913Nf.getInternalPopup().mo2748a()) {
                    c0913Nf.f10363f.mo2756j(c0913Nf.getTextDirection(), c0913Nf.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c0913Nf.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    break;
                }
                break;
            case 1:
                C0717Kf c0717Kf = (C0717Kf) this.f3555b;
                C0913Nf c0913Nf2 = c0717Kf.f8097G;
                c0717Kf.getClass();
                if (!c0913Nf2.isAttachedToWindow() || !c0913Nf2.getGlobalVisibleRect(c0717Kf.f8095E)) {
                    c0717Kf.dismiss();
                    break;
                } else {
                    c0717Kf.m4157r();
                    c0717Kf.show();
                    break;
                }
                break;
            case 2:
                ViewOnKeyListenerC0995Ou viewOnKeyListenerC0995Ou = (ViewOnKeyListenerC0995Ou) this.f3555b;
                ArrayList arrayList = viewOnKeyListenerC0995Ou.f11218i;
                if (viewOnKeyListenerC0995Ou.mo1908a() && arrayList.size() > 0 && !((C0929Nu) arrayList.get(0)).f10526a.f56144y) {
                    View view = viewOnKeyListenerC0995Ou.f11225p;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((C0929Nu) it.next()).f10526a.show();
                        }
                        break;
                    } else {
                        viewOnKeyListenerC0995Ou.dismiss();
                        break;
                    }
                }
                break;
            default:
                EZ1 ez1 = (EZ1) this.f3555b;
                GZ0 gz0 = ez1.f3478i;
                if (ez1.mo1908a() && !gz0.f56144y) {
                    View view2 = ez1.f3483n;
                    if (view2 != null && view2.isShown()) {
                        gz0.show();
                        break;
                    } else {
                        ez1.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
