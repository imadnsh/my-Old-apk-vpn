package p000;

import android.view.View;
import com.facebook.react.uimanager.BaseViewManager;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RK1 extends AbstractC0000A {

    /* renamed from: c */
    public final /* synthetic */ int f13053c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RK1(BaseViewManager baseViewManager, int i) {
        super(baseViewManager);
        this.f13053c = i;
    }

    @Override // p000.AbstractC0000A, p000.Un2
    /* renamed from: R */
    public void mo9R(View view, String str, Object obj) {
        switch (this.f13053c) {
            case 1:
                str.getClass();
                if (!str.equals("name")) {
                    super.mo9R(view, str, obj);
                    break;
                } else {
                    ((Qi2) ((BaseViewManager) this.f1b)).setName(view, obj == null ? "" : (String) obj);
                    break;
                }
            default:
                super.mo9R(view, str, obj);
                break;
        }
    }
}
