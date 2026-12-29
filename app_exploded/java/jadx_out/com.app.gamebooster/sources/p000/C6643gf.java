package p000;

import android.window.OnBackInvokedCallback;
import com.ironsource.sdk.controller.ControllerActivity;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;
import com.vungle.ads.internal.p022ui.AbstractActivityC6310l;

/* renamed from: gf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6643gf implements OnBackInvokedCallback {

    /* renamed from: a */
    public final /* synthetic */ int f45725a;

    /* renamed from: b */
    public final /* synthetic */ Object f45726b;

    public /* synthetic */ C6643gf(Object obj, int i) {
        this.f45725a = i;
        this.f45726b = obj;
    }

    public final void onBackInvoked() {
        switch (this.f45725a) {
            case 0:
                ((LayoutInflaterFactory2C7823of) this.f45726b).m33036E();
                break;
            case 1:
                ((ControllerActivity) this.f45726b).m23735f();
                break;
            case 2:
                EmbeddedBrowserActivity.m27682a((EmbeddedBrowserActivity) this.f45726b);
                break;
            case 3:
                ((Runnable) this.f45726b).run();
                break;
            default:
                AbstractActivityC6310l.m28418b((AbstractActivityC6310l) this.f45726b);
                break;
        }
    }
}
