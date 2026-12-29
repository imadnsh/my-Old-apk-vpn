package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;

/* renamed from: sp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13126sp2 extends AbstractC0000A {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        if (str.equals("renderState")) {
            ((InterfaceC13289tp2) baseViewManager).setRenderState(view, obj != null ? ((Double) obj).intValue() : 0);
        } else if (str.equals("initialHidden")) {
            ((InterfaceC13289tp2) baseViewManager).setInitialHidden(view, obj != null ? ((Boolean) obj).booleanValue() : false);
        } else {
            super.mo9R(view, str, obj);
        }
    }
}
