package p000;

import android.webkit.ValueCallback;
import com.applovin.impl.C2852x4;
import com.facebook.react.bridge.Callback;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Cc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C8766Cc0 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ int f2088a;

    /* renamed from: b */
    public final /* synthetic */ Object f2089b;

    public /* synthetic */ C8766Cc0(Object obj, int i) {
        this.f2088a = i;
        this.f2089b = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i = this.f2088a;
        Object obj2 = this.f2089b;
        switch (i) {
            case 0:
                ((Callback) obj2).invoke((Boolean) obj);
                break;
            case 1:
                Vr2 vr2 = (Vr2) obj2;
                String str = (String) obj;
                int i2 = Vr2.f16518r;
                AbstractC10379bz0.m10865q(vr2, "this$0");
                if (str == null || AbstractC13814x12.m35599K0(str) || str.equals("null")) {
                    PS0.m5640g("calculateHeightAndShowWebViewAfterNewActivity: empty/null page metadata from WebView; skipping height update", null);
                    break;
                } else {
                    try {
                        LV1.m4384h0(new C10524cs2(vr2, vr2.m7760f(vr2.f16520b, new JSONObject(str)), null), true);
                        break;
                    } catch (JSONException e) {
                        PS0.m5640g("calculateHeightAndShowWebViewAfterNewActivity: could not parse page metadata; snippet=" + Vr2.m7756c(str), e);
                        return;
                    }
                }
                break;
            default:
                ((C2852x4) obj2).m15676b((String) obj);
                break;
        }
    }
}
