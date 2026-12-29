package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;

/* renamed from: Qh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9533Qh1 extends AbstractC0000A {
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        str.getClass();
        if (str.equals("visible")) {
            ((InterfaceC9641Sh1) ((BaseViewManager) this.f1b)).setVisible(view, obj == null ? false : ((Boolean) obj).booleanValue());
        } else {
            super.mo9R(view, str, obj);
        }
    }
}
