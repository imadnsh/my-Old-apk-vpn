package p000;

import android.content.Context;
import android.net.Uri;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.onesignal.common.AndroidUtils;
import org.json.JSONObject;

/* renamed from: Ic1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9091Ic1 {

    /* renamed from: a */
    public final Context f6490a;

    /* renamed from: b */
    public final JSONObject f6491b;

    public C9091Ic1(Context context, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(jSONObject, "fcmPayload");
        this.f6490a = context;
        this.f6491b = jSONObject;
    }

    /* renamed from: a */
    public final Uri m3618a() {
        C9037Hc1.f5877a.getClass();
        Context context = this.f6490a;
        if (!C9037Hc1.m3241a(context)) {
            return null;
        }
        AndroidUtils.f38450a.getClass();
        if (AndroidUtils.m24980b(context, "com.onesignal.suppressLaunchURLs")) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f6491b.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
        if (!jSONObject.has("u")) {
            return null;
        }
        String optString = jSONObject.optString("u");
        if (AbstractC10379bz0.m10859k(optString, "")) {
            return null;
        }
        AbstractC10379bz0.m10862n(optString);
        int length = optString.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = AbstractC10379bz0.m10869u(optString.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return Uri.parse(optString.subSequence(i, length + 1).toString());
    }
}
