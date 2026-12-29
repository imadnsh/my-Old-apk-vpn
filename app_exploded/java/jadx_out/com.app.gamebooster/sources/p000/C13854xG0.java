package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: xG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13854xG0 extends AbstractC0000A {
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "showOnSwipeUp":
                ((InterfaceC14016yG0) onLayoutChangeListener).setShowOnSwipeUp(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "offset":
                ((InterfaceC14016yG0) onLayoutChangeListener).setOffset(view, obj == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : ((Double) obj).doubleValue());
                break;
            case "textInputNativeID":
                ((InterfaceC14016yG0) onLayoutChangeListener).setTextInputNativeID(view, obj == null ? null : (String) obj);
                break;
            case "enableSwipeToDismiss":
                ((InterfaceC14016yG0) onLayoutChangeListener).setEnableSwipeToDismiss(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "interpolator":
                ((InterfaceC14016yG0) onLayoutChangeListener).setInterpolator(view, (String) obj);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }
}
