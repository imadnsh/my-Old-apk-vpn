package p000;

import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.OnAttributionReadListener;
import com.facebook.react.bridge.Callback;

/* renamed from: o6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7783o6 implements OnAttributionReadListener {

    /* renamed from: a */
    public final /* synthetic */ int f53742a;

    /* renamed from: b */
    public final /* synthetic */ Callback f53743b;

    public /* synthetic */ C7783o6(int i, Callback callback) {
        this.f53742a = i;
        this.f53743b = callback;
    }

    @Override // com.adjust.sdk.OnAttributionReadListener
    public final void onAttributionRead(AdjustAttribution adjustAttribution) {
        switch (this.f53742a) {
            case 0:
                Callback callback = this.f53743b;
                if (callback != null) {
                    callback.invoke(C90.m1095k(adjustAttribution));
                    break;
                }
                break;
            default:
                Callback callback2 = this.f53743b;
                if (callback2 != null) {
                    if (adjustAttribution != null) {
                        callback2.invoke(C90.m1095k(adjustAttribution));
                        break;
                    } else {
                        callback2.invoke(null);
                        break;
                    }
                }
                break;
        }
    }
}
