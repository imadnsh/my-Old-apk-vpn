package p000;

import com.adjust.sdk.OnAdidReadListener;
import com.facebook.react.bridge.Callback;

/* renamed from: p6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7868p6 implements OnAdidReadListener {

    /* renamed from: a */
    public final /* synthetic */ int f54589a;

    /* renamed from: b */
    public final /* synthetic */ Callback f54590b;

    public /* synthetic */ C7868p6(int i, Callback callback) {
        this.f54589a = i;
        this.f54590b = callback;
    }

    @Override // com.adjust.sdk.OnAdidReadListener
    public final void onAdidRead(String str) {
        switch (this.f54589a) {
            case 0:
                Callback callback = this.f54590b;
                if (callback != null) {
                    if (str == null) {
                        str = null;
                    }
                    callback.invoke(str);
                    break;
                }
                break;
            default:
                Callback callback2 = this.f54590b;
                if (callback2 != null) {
                    if (str == null) {
                        str = null;
                    }
                    callback2.invoke(str);
                    break;
                }
                break;
        }
    }
}
