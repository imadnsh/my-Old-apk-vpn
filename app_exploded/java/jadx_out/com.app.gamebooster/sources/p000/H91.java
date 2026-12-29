package p000;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.google.firebase.messaging.Constants;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class H91 implements InterfaceC13281tn0 {

    /* renamed from: A */
    public final String f5508A;

    /* renamed from: a */
    public final Uq2 f5509a;

    /* renamed from: b */
    public final List f5510b;

    /* renamed from: c */
    public int f5511c;

    /* renamed from: d */
    public final String f5512d;

    /* renamed from: e */
    public final String f5513e;

    /* renamed from: f */
    public final String f5514f;

    /* renamed from: g */
    public final String f5515g;

    /* renamed from: h */
    public final String f5516h;

    /* renamed from: i */
    public final JSONObject f5517i;

    /* renamed from: j */
    public final String f5518j;

    /* renamed from: k */
    public final String f5519k;

    /* renamed from: l */
    public final String f5520l;

    /* renamed from: m */
    public final String f5521m;

    /* renamed from: n */
    public final String f5522n;

    /* renamed from: o */
    public final String f5523o;

    /* renamed from: p */
    public final String f5524p;

    /* renamed from: q */
    public final int f5525q;

    /* renamed from: r */
    public final String f5526r;

    /* renamed from: s */
    public final String f5527s;

    /* renamed from: t */
    public ArrayList f5528t;

    /* renamed from: u */
    public final String f5529u;

    /* renamed from: v */
    public final C8525yl f5530v;

    /* renamed from: w */
    public final String f5531w;

    /* renamed from: x */
    public final int f5532x;

    /* renamed from: y */
    public final long f5533y;

    /* renamed from: z */
    public final int f5534z;

    /* renamed from: H91$a */
    public static final class C0474a implements InterfaceC9648Sl0 {

        /* renamed from: a */
        public final String f5535a;

        /* renamed from: b */
        public final String f5536b;

        /* renamed from: c */
        public final String f5537c;

        public C0474a() {
            this(null, null, null, 7, null);
        }

        public C0474a(String str, String str2, String str3) {
            this.f5535a = str;
            this.f5536b = str2;
            this.f5537c = str3;
        }

        public /* synthetic */ C0474a(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H91(JSONObject jSONObject, InterfaceC11817kp0 interfaceC11817kp0) {
        this(null, jSONObject, 0, interfaceC11817kp0);
        AbstractC10379bz0.m10865q(jSONObject, HandleInvocationsFromAdViewer.KEY_PAYLOAD);
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
    }

    /* renamed from: a */
    public final void m3007a() {
        JSONObject jSONObject = this.f5517i;
        if (jSONObject == null || !jSONObject.has("actionButtons")) {
            return;
        }
        JSONObject jSONObject2 = this.f5517i;
        AbstractC10379bz0.m10862n(jSONObject2);
        JSONArray jSONArray = jSONObject2.getJSONArray("actionButtons");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject3 = jSONArray.getJSONObject(i);
            AbstractC10379bz0.m10862n(jSONObject3);
            arrayList.add(new C0474a(LV1.m4380f0("id", jSONObject3), LV1.m4380f0("text", jSONObject3), LV1.m4380f0(C5126m4.i.f35933K0, jSONObject3)));
        }
        this.f5528t = arrayList;
        JSONObject jSONObject4 = this.f5517i;
        AbstractC10379bz0.m10862n(jSONObject4);
        jSONObject4.remove("actionId");
        JSONObject jSONObject5 = this.f5517i;
        AbstractC10379bz0.m10862n(jSONObject5);
        jSONObject5.remove("actionButtons");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSNotification{notificationExtender=null, groupedNotifications=");
        sb.append(this.f5510b);
        sb.append(", androidNotificationId=");
        sb.append(this.f5511c);
        sb.append(", notificationId='");
        sb.append(this.f5512d);
        sb.append("', templateName='");
        sb.append(this.f5513e);
        sb.append("', templateId='");
        sb.append(this.f5514f);
        sb.append("', title='");
        sb.append(this.f5515g);
        sb.append("', body='");
        sb.append(this.f5516h);
        sb.append("', additionalData=");
        sb.append(this.f5517i);
        sb.append(", smallIcon='");
        sb.append(this.f5518j);
        sb.append("', largeIcon='");
        sb.append(this.f5519k);
        sb.append("', bigPicture='");
        sb.append(this.f5520l);
        sb.append("', smallIconAccentColor='");
        sb.append(this.f5521m);
        sb.append("', launchURL='");
        sb.append(this.f5522n);
        sb.append("', sound='");
        sb.append(this.f5523o);
        sb.append("', ledColor='");
        sb.append(this.f5524p);
        sb.append("', lockScreenVisibility=");
        sb.append(this.f5525q);
        sb.append(", groupKey='");
        sb.append(this.f5526r);
        sb.append("', groupMessage='");
        sb.append(this.f5527s);
        sb.append("', actionButtons=");
        sb.append(this.f5528t);
        sb.append(", fromProjectNumber='");
        sb.append(this.f5529u);
        sb.append("', backgroundImageLayout=");
        sb.append(this.f5530v);
        sb.append(", collapseId='");
        sb.append(this.f5531w);
        sb.append("', priority=");
        sb.append(this.f5532x);
        sb.append(", rawPayload='");
        return AbstractC0804Lz.m4595l(this.f5508A, "'}", sb);
    }

    public H91(List<H91> list, JSONObject jSONObject, int i, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(jSONObject, "jsonPayload");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "time");
        this.f5509a = new Uq2();
        this.f5525q = 1;
        this.f5508A = "";
        try {
            C13243ta1.f57823a.getClass();
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString(AdaptyUIActionTypeAdapterFactory.TYPE_CUSTOM));
            long currentTimeMillis = System.currentTimeMillis();
            if (jSONObject.has(Constants.MessagePayloadKeys.TTL)) {
                this.f5533y = jSONObject.optLong(Constants.MessagePayloadKeys.SENT_TIME, currentTimeMillis) / 1000;
                this.f5534z = jSONObject.optInt(Constants.MessagePayloadKeys.TTL, 259200);
            } else if (jSONObject.has("hms.ttl")) {
                this.f5533y = jSONObject.optLong("hms.sent_time", currentTimeMillis) / 1000;
                this.f5534z = jSONObject.optInt("hms.ttl", 259200);
            } else {
                this.f5533y = currentTimeMillis / 1000;
                this.f5534z = 259200;
            }
            this.f5512d = LV1.m4380f0("i", jSONObject2);
            this.f5514f = LV1.m4380f0(C4933c7.f34623H0, jSONObject2);
            this.f5513e = LV1.m4380f0(C4933c7.f34608C0, jSONObject2);
            String jSONObject3 = jSONObject.toString();
            AbstractC10379bz0.m10864p(jSONObject3, "toString(...)");
            this.f5508A = jSONObject3;
            this.f5517i = LV1.m4377d0("a", jSONObject2);
            this.f5522n = LV1.m4380f0("u", jSONObject2);
            this.f5516h = LV1.m4380f0("alert", jSONObject);
            this.f5515g = LV1.m4380f0(C5126m4.i.f35925G0, jSONObject);
            this.f5518j = LV1.m4380f0("sicon", jSONObject);
            this.f5520l = LV1.m4380f0("bicon", jSONObject);
            this.f5519k = LV1.m4380f0("licon", jSONObject);
            this.f5523o = LV1.m4380f0("sound", jSONObject);
            this.f5526r = LV1.m4380f0("grp", jSONObject);
            this.f5527s = LV1.m4380f0("grp_msg", jSONObject);
            this.f5521m = LV1.m4380f0("bgac", jSONObject);
            this.f5524p = LV1.m4380f0("ledc", jSONObject);
            String m4380f0 = LV1.m4380f0("vis", jSONObject);
            if (m4380f0 != null) {
                this.f5525q = Integer.parseInt(m4380f0);
            }
            this.f5529u = LV1.m4380f0(Constants.MessagePayloadKeys.FROM, jSONObject);
            this.f5532x = jSONObject.optInt("pri", 0);
            String m4380f02 = LV1.m4380f0(Constants.MessagePayloadKeys.COLLAPSE_KEY, jSONObject);
            if (!"do_not_collapse".equals(m4380f02)) {
                this.f5531w = m4380f02;
            }
            try {
                m3007a();
            } catch (Throwable th) {
                PS0.m5635b("Error assigning OSNotificationReceivedEvent.actionButtons values!", th);
            }
            try {
                String m4380f03 = LV1.m4380f0("bg_img", jSONObject);
                if (m4380f03 != null) {
                    JSONObject jSONObject4 = new JSONObject(m4380f03);
                    this.f5530v = new C8525yl(LV1.m4380f0(C5626m.f40484t, jSONObject4), LV1.m4380f0("tc", jSONObject4), LV1.m4380f0("bc", jSONObject4));
                }
            } catch (Throwable th2) {
                PS0.m5635b("Error assigning OSNotificationReceivedEvent.backgroundImageLayout values!", th2);
            }
        } catch (Throwable th3) {
            PS0.m5635b("Error assigning OSNotificationReceivedEvent payload values!", th3);
        }
        this.f5510b = list;
        this.f5511c = i;
    }
}
