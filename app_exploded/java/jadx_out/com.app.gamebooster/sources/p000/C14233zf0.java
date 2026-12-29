package p000;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import org.json.JSONObject;

/* renamed from: zf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14233zf0 {

    /* renamed from: a */
    public static final C14233zf0 f61923a = new C14233zf0();

    private C14233zf0() {
    }

    /* renamed from: a */
    public static C14071yf0 m36340a(Activity activity, JSONObject jSONObject) {
        Intent m24986h;
        AbstractC10379bz0.m10865q(activity, "context");
        C9091Ic1 c9091Ic1 = new C9091Ic1(activity, jSONObject);
        Uri m3618a = c9091Ic1.m3618a();
        if (m3618a == null) {
            m24986h = null;
        } else {
            AndroidUtils.f38450a.getClass();
            m24986h = AndroidUtils.m24986h(m3618a);
        }
        C9037Hc1.f5877a.getClass();
        return new C14071yf0(activity, m24986h, C9037Hc1.m3241a(c9091Ic1.f6490a) && c9091Ic1.m3618a() == null);
    }
}
