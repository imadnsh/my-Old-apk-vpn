package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5144a;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C10987fk0;
import p000.C8700Ax0;
import p000.C8754Bx0;

/* renamed from: com.ironsource.D2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3343D2 {

    /* renamed from: h */
    public static final b f28247h = new b(null);

    /* renamed from: a */
    private final String f28248a;

    /* renamed from: b */
    private final InterfaceC5144a f28249b;

    /* renamed from: c */
    private final C3415H2 f28250c;

    /* renamed from: d */
    private final JSONObject f28251d;

    /* renamed from: e */
    private final JSONObject f28252e;

    /* renamed from: f */
    private final C5415x2 f28253f;

    /* renamed from: g */
    private final C3433I2 f28254g;

    /* renamed from: com.ironsource.D2$a */
    public static final class a {

        /* renamed from: a */
        private final JSONObject f28255a;

        /* renamed from: b */
        private final String f28256b;

        /* renamed from: c */
        private final String f28257c;

        /* renamed from: d */
        private final InterfaceC5144a f28258d;

        /* renamed from: e */
        private final C3415H2 f28259e;

        /* renamed from: f */
        private final JSONObject f28260f;

        /* renamed from: g */
        private final JSONObject f28261g;

        /* renamed from: h */
        private final C5415x2 f28262h;

        /* renamed from: i */
        private final C3433I2 f28263i;

        public a(JSONObject jSONObject, String str) {
            AbstractC10379bz0.m10865q(jSONObject, "auctionData");
            AbstractC10379bz0.m10865q(str, "instanceId");
            this.f28255a = jSONObject;
            this.f28256b = str;
            JSONObject m18007a = m18007a(jSONObject);
            this.f28257c = jSONObject.optString("auctionId");
            InterfaceC5144a m18005a = m18005a(jSONObject, m18007a);
            this.f28258d = m18005a;
            this.f28259e = m18010c(m18007a);
            this.f28260f = m18011d(m18007a);
            this.f28261g = m18009b(m18007a);
            this.f28262h = m18006a(m18005a, str);
            this.f28263i = m18008b(m18005a, str);
        }

        /* renamed from: d */
        private final JSONObject m18011d(JSONObject jSONObject) {
            return jSONObject.optJSONObject("genericParams");
        }

        /* renamed from: a */
        public final C3343D2 m18012a() {
            return new C3343D2(this.f28257c, this.f28258d, this.f28259e, this.f28260f, this.f28261g, this.f28262h, this.f28263i);
        }

        /* renamed from: b */
        public final JSONObject m18013b() {
            return this.f28255a;
        }

        /* renamed from: c */
        public final String m18014c() {
            return this.f28256b;
        }

        /* renamed from: b */
        private final JSONObject m18009b(JSONObject jSONObject) {
            return jSONObject.optJSONObject("configurations");
        }

        /* renamed from: c */
        private final C3415H2 m18010c(JSONObject jSONObject) {
            return new C3415H2(jSONObject);
        }

        /* renamed from: b */
        private final C3433I2 m18008b(InterfaceC5144a interfaceC5144a, String str) {
            C3415H2 mo22599a = interfaceC5144a.mo22599a(str);
            if (mo22599a == null) {
                return null;
            }
            String m18516k = mo22599a.m18516k();
            AbstractC10379bz0.m10864p(m18516k, "getServerData(...)");
            return new C3433I2(m18516k);
        }

        /* renamed from: a */
        private final JSONObject m18007a(JSONObject jSONObject) {
            JSONObject optJSONObject = jSONObject.optJSONObject("settings");
            return optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject;
        }

        /* renamed from: a */
        private final InterfaceC5144a m18005a(JSONObject jSONObject, JSONObject jSONObject2) {
            ArrayList arrayList = new ArrayList();
            JSONObject optJSONObject = jSONObject2.optJSONObject(C5142d.f36186d);
            JSONArray optJSONArray = jSONObject.optJSONArray(C5142d.f36190h);
            if (optJSONArray != null) {
                C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, optJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                C8700Ax0 it = m29598w0.iterator();
                while (it.f700c) {
                    int nextInt = it.nextInt();
                    C3415H2 c3415h2 = new C3415H2(optJSONArray.getJSONObject(nextInt), nextInt, optJSONObject);
                    if (!c3415h2.m18519n()) {
                        c3415h2 = null;
                    }
                    if (c3415h2 != null) {
                        arrayList2.add(c3415h2);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new InterfaceC5144a.a(arrayList);
        }

        /* renamed from: a */
        private final C5415x2 m18006a(InterfaceC5144a interfaceC5144a, String str) {
            C3415H2 mo22599a = interfaceC5144a.mo22599a(str);
            if (mo22599a == null) {
                return null;
            }
            C5415x2 c5415x2 = new C5415x2();
            c5415x2.m24643a(mo22599a.m18507b());
            c5415x2.m24647c(mo22599a.m18513h());
            c5415x2.m24645b(mo22599a.m18512g());
            return c5415x2;
        }
    }

    /* renamed from: com.ironsource.D2$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Object m18016a(JSONObject jSONObject, String str) {
            AbstractC10379bz0.m10865q(jSONObject, "auctionData");
            AbstractC10379bz0.m10865q(str, "instanceId");
            return m18015a(new a(jSONObject, str).m18012a(), str);
        }

        private b() {
        }

        /* renamed from: a */
        private final Object m18015a(C3343D2 c3343d2, String str) {
            String m17997b = c3343d2.m17997b();
            if (m17997b != null && m17997b.length() != 0) {
                if (c3343d2.m18004i()) {
                    return AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18814f()));
                }
                C3415H2 m17995a = c3343d2.m17995a(str);
                if (m17995a == null) {
                    return AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18818j()));
                }
                String m18516k = m17995a.m18516k();
                return (m18516k == null || m18516k.length() == 0) ? AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18813e())) : c3343d2;
            }
            return AbstractC13426uh0.m34972o(new C5272r8(C3472K5.f28828a.m18817i()));
        }
    }

    public C3343D2(String str, InterfaceC5144a interfaceC5144a, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, C5415x2 c5415x2, C3433I2 c3433i2) {
        AbstractC10379bz0.m10865q(interfaceC5144a, C5142d.f36190h);
        AbstractC10379bz0.m10865q(c3415h2, "genericNotifications");
        this.f28248a = str;
        this.f28249b = interfaceC5144a;
        this.f28250c = c3415h2;
        this.f28251d = jSONObject;
        this.f28252e = jSONObject2;
        this.f28253f = c5415x2;
        this.f28254g = c3433i2;
    }

    /* renamed from: a */
    public final String m17996a() {
        C3433I2 c3433i2 = this.f28254g;
        if (c3433i2 != null) {
            return c3433i2.m18586d();
        }
        return null;
    }

    /* renamed from: b */
    public final String m17997b() {
        return this.f28248a;
    }

    /* renamed from: c */
    public final C5415x2 m17998c() {
        return this.f28253f;
    }

    /* renamed from: d */
    public final JSONObject m17999d() {
        return this.f28252e;
    }

    /* renamed from: e */
    public final C3415H2 m18000e() {
        return this.f28250c;
    }

    /* renamed from: f */
    public final JSONObject m18001f() {
        return this.f28251d;
    }

    /* renamed from: g */
    public final C3433I2 m18002g() {
        return this.f28254g;
    }

    /* renamed from: h */
    public final InterfaceC5144a m18003h() {
        return this.f28249b;
    }

    /* renamed from: i */
    public final boolean m18004i() {
        return this.f28249b.isEmpty();
    }

    /* renamed from: a */
    public final C3415H2 m17995a(String str) {
        AbstractC10379bz0.m10865q(str, "providerName");
        return m17994a(this.f28249b, str);
    }

    /* renamed from: a */
    private final C3415H2 m17994a(InterfaceC5144a interfaceC5144a, String str) {
        return interfaceC5144a.mo22599a(str);
    }
}
