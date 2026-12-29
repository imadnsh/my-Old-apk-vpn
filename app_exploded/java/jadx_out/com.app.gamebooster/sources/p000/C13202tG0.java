package p000;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;

/* renamed from: tG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13202tG0 extends AbstractC0000A {
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "enabled":
                ((InterfaceC13528vG0) onLayoutChangeListener).setEnabled(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "statusBarTranslucent":
                ((InterfaceC13528vG0) onLayoutChangeListener).setStatusBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "preserveEdgeToEdge":
                ((InterfaceC13528vG0) onLayoutChangeListener).setPreserveEdgeToEdge(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "navigationBarTranslucent":
                ((InterfaceC13528vG0) onLayoutChangeListener).setNavigationBarTranslucent(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }

    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: Y */
    public final void mo6D(View view, String str, ReadableArray readableArray) {
        str.getClass();
        if (str.equals("synchronizeFocusedInputLayout")) {
            ((InterfaceC13528vG0) ((BaseViewManager) this.f1b)).synchronizeFocusedInputLayout(view);
        }
    }
}
