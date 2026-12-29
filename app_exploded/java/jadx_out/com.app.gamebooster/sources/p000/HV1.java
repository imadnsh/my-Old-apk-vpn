package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HV1 extends AbstractC0000A {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        BaseViewManager baseViewManager = (BaseViewManager) this.f1b;
        str.getClass();
        if (str.equals(C5126m4.i.f35950W)) {
            ((IV1) baseViewManager).setTransparent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
        } else if (str.equals("contextId")) {
            ((IV1) baseViewManager).setContextId(view, obj != null ? ((Double) obj).intValue() : 0);
        } else {
            super.mo9R(view, str, obj);
        }
    }
}
