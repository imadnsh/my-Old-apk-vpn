package p000;

import android.view.ViewTreeObserver;
import com.applovin.impl.C2618j5;
import com.qmdeve.blurview.base.BaseBlurView;
import com.vungle.ads.internal.C5943f1;

/* renamed from: hm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class ViewTreeObserverOnPreDrawListenerC6715hm implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public final /* synthetic */ int f46583a;

    /* renamed from: b */
    public final /* synthetic */ Object f46584b;

    public /* synthetic */ ViewTreeObserverOnPreDrawListenerC6715hm(Object obj, int i) {
        this.f46583a = i;
        this.f46584b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean lambda$new$4;
        boolean m12729b;
        switch (this.f46583a) {
            case 0:
                lambda$new$4 = ((BaseBlurView) this.f46584b).lambda$new$4();
                return lambda$new$4;
            case 1:
                XA1.m8153a((XA1) this.f46584b);
                return true;
            case 2:
                return C5943f1.m27792d((C5943f1) this.f46584b);
            default:
                m12729b = ((C2618j5) this.f46584b).m12729b();
                return m12729b;
        }
    }
}
