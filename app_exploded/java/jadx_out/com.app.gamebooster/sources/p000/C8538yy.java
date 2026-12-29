package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;

/* renamed from: yy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8538yy extends AbstractC0000A {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public final void mo9R(View view, String str, Object obj) {
        View.OnLayoutChangeListener onLayoutChangeListener = (BaseViewManager) this.f1b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1329494383:
                if (str.equals("contentInsetTop")) {
                    c = 0;
                    break;
                }
                break;
            case -158272496:
                if (str.equals("applyWorkaroundForContentInsetHitTestBug")) {
                    c = 1;
                    break;
                }
                break;
            case 706149231:
                if (str.equals("contentInsetBottom")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                ((InterfaceC0064Ay) onLayoutChangeListener).setContentInsetTop(view, obj != null ? ((Double) obj).doubleValue() : Double.NaN);
                break;
            case 1:
                ((InterfaceC0064Ay) onLayoutChangeListener).setApplyWorkaroundForContentInsetHitTestBug(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((InterfaceC0064Ay) onLayoutChangeListener).setContentInsetBottom(view, obj != null ? ((Double) obj).doubleValue() : Double.NaN);
                break;
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }
}
