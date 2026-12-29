package p000;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: da1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10632da1 {

    /* renamed from: a */
    public final JSONObject f43451a;

    /* renamed from: b */
    public final H91 f43452b;

    /* renamed from: c */
    public boolean f43453c;

    /* renamed from: d */
    public boolean f43454d;

    /* renamed from: e */
    public Long f43455e;

    public C10632da1(H91 h91, JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(h91, "inNotification");
        AbstractC10379bz0.m10865q(jSONObject, "jsonPayload");
        this.f43451a = jSONObject;
        if (h91.f5511c == 0) {
            h91.f5511c = new SecureRandom().nextInt();
        }
        this.f43452b = h91;
    }

    /* renamed from: a */
    public final int m28834a() {
        H91 h91 = this.f43452b;
        AbstractC10379bz0.m10862n(h91);
        return h91.f5511c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* renamed from: b */
    public final String m28835b() {
        C13243ta1.f57823a.getClass();
        JSONObject jSONObject = this.f43451a;
        String str = 0;
        str = 0;
        str = 0;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.getString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
                if (jSONObject2.has("i")) {
                    str = jSONObject2.optString("i", null);
                } else {
                    PS0.m5634a("Not a OneSignal formatted FCM message. No 'i' field in custom.", null);
                }
            } catch (JSONException unused) {
                PS0.m5634a("Not a OneSignal formatted FCM message. No 'custom' field in the JSONObject.", str);
            }
        }
        return str == 0 ? "" : str;
    }

    public final String toString() {
        return "NotificationGenerationJob{jsonPayload=" + this.f43451a + ", isRestoring=" + this.f43453c + ", isNotificationToDisplay=" + this.f43454d + ", shownTimeStamp=" + this.f43455e + ", overriddenBodyFromExtender=null, overriddenTitleFromExtender=null, overriddenSound=null, overriddenFlags=null, orgSound=null, notification=" + this.f43452b + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C10632da1(JSONObject jSONObject, InterfaceC11817kp0 interfaceC11817kp0) {
        this(new H91(jSONObject, interfaceC11817kp0), jSONObject);
        AbstractC10379bz0.m10865q(jSONObject, "jsonPayload");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
    }
}
