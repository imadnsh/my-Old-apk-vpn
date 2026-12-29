package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DV1 extends AbstractC0000A {
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        switch (str) {
            case "opaque":
                ((EV1) onLayoutChangeListener).setOpaque(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "androidWarmup":
                ((EV1) onLayoutChangeListener).setAndroidWarmup(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "pointerEvents":
                ((EV1) onLayoutChangeListener).setPointerEvents(view, (String) obj);
                break;
            case "highBitDepth":
                ((EV1) onLayoutChangeListener).setHighBitDepth(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "debug":
                ((EV1) onLayoutChangeListener).setDebug(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case "colorSpace":
                ((EV1) onLayoutChangeListener).setColorSpace(view, obj == null ? null : (String) obj);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }
}
