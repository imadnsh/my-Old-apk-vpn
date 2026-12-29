package p000;

import android.util.TypedValue;
import android.view.View;
import com.reactnativegooglesignin.RNGoogleSigninButtonViewManager;

/* renamed from: Dw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ViewOnClickListenerC8861Dw1 implements View.OnClickListener {

    /* renamed from: a */
    public final /* synthetic */ int f3023a;

    public /* synthetic */ ViewOnClickListenerC8861Dw1(int i) {
        this.f3023a = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3023a) {
            case 0:
                TypedValue typedValue = C8915Ew1.f3833u;
                break;
            default:
                RNGoogleSigninButtonViewManager.lambda$static$0(view);
                break;
        }
    }
}
