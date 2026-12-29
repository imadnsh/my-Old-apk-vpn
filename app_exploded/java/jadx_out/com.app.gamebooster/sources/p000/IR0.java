package p000;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IR0 extends Dialog {

    /* renamed from: a */
    public final /* synthetic */ int f6360a = 1;

    /* renamed from: b */
    public final Object f6361b;

    public IR0(View view, Activity activity) {
        super(activity, 2132017925);
        this.f6361b = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i = this.f6360a;
        Object obj = this.f6361b;
        switch (i) {
            case 0:
                super.onCreate(bundle);
                Window window = getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(-16777216));
                }
                View view = (View) obj;
                if (view != null) {
                    C0367Fb c0367Fb = new C0367Fb(new C0546IG(17, (byte) 0), 2);
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12631pn2.m33424m(view, c0367Fb);
                    return;
                }
                return;
            default:
                Window window2 = getWindow();
                if (window2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                window2.setBackgroundDrawable(new ColorDrawable(-16777216));
                QE1 qe1 = (QE1) ((C1320Ts) obj).f15041e;
                if (qe1 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C8513yZ c8513yZ = new C8513yZ(1);
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(qe1, c8513yZ);
                return;
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        switch (this.f6360a) {
            case 1:
                C1320Ts c1320Ts = (C1320Ts) this.f6361b;
                AbstractC10379bz0.m10865q(keyEvent, "event");
                if (i != 82) {
                    if (((CU1) c1320Ts.f15039c).m1211e(i, getCurrentFocus())) {
                        ((InterfaceC0096BS) c1320Ts.f15038b).mo622u();
                    }
                    break;
                } else {
                    ((InterfaceC0096BS) c1320Ts.f15038b).mo625x();
                    break;
                }
        }
        return super.onKeyUp(i, keyEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IR0(Activity activity, C1320Ts c1320Ts) {
        super(activity, 2132017926);
        this.f6361b = c1320Ts;
    }
}
