package com.ironsource.sdk.controller;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.sdk.controller.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5312f {

    /* renamed from: com.ironsource.sdk.controller.f$a */
    public static final class a {

        /* renamed from: c */
        public static final C8642a f37466c = new C8642a(null);

        /* renamed from: a */
        private final String f37467a;

        /* renamed from: b */
        private final JSONObject f37468b;

        /* renamed from: com.ironsource.sdk.controller.f$a$a, reason: collision with other inner class name */
        public static final class C8642a {
            public /* synthetic */ C8642a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* renamed from: a */
            public final a m23860a(String str) throws JSONException {
                AbstractC10379bz0.m10865q(str, "jsonStr");
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
                String string = jsonObjectInit.getString(b.f37470b);
                JSONObject optJSONObject = jsonObjectInit.optJSONObject("params");
                AbstractC10379bz0.m10862n(string);
                return new a(string, optJSONObject);
            }

            private C8642a() {
            }
        }

        public a(String str, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, b.f37470b);
            this.f37467a = str;
            this.f37468b = jSONObject;
        }

        /* renamed from: a */
        public final String m23856a() {
            return this.f37467a;
        }

        /* renamed from: b */
        public final JSONObject m23857b() {
            return this.f37468b;
        }

        /* renamed from: c */
        public final String m23858c() {
            return this.f37467a;
        }

        /* renamed from: d */
        public final JSONObject m23859d() {
            return this.f37468b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC10379bz0.m10859k(this.f37467a, aVar.f37467a) && AbstractC10379bz0.m10859k(this.f37468b, aVar.f37468b);
        }

        public int hashCode() {
            int hashCode = this.f37467a.hashCode() * 31;
            JSONObject jSONObject = this.f37468b;
            return hashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
        }

        public String toString() {
            return "CallbackToNative(msgId=" + this.f37467a + ", params=" + this.f37468b + ")";
        }

        /* renamed from: a */
        public final a m23855a(String str, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, b.f37470b);
            return new a(str, jSONObject);
        }

        /* renamed from: a */
        public static /* synthetic */ a m23853a(a aVar, String str, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.f37467a;
            }
            if ((i & 2) != 0) {
                jSONObject = aVar.f37468b;
            }
            return aVar.m23855a(str, jSONObject);
        }

        /* renamed from: a */
        public static final a m23854a(String str) throws JSONException {
            return f37466c.m23860a(str);
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f$b */
    public static final class b {

        /* renamed from: a */
        public static final b f37469a = new b();

        /* renamed from: b */
        public static final String f37470b = "msgId";

        /* renamed from: c */
        public static final String f37471c = "adId";

        /* renamed from: d */
        public static final String f37472d = "params";

        /* renamed from: e */
        public static final String f37473e = "success";

        /* renamed from: f */
        public static final String f37474f = "reason";

        /* renamed from: g */
        public static final String f37475g = "command";

        private b() {
        }
    }

    /* renamed from: com.ironsource.sdk.controller.f$c */
    public static final class c {

        /* renamed from: a */
        private final String f37476a;

        /* renamed from: b */
        private final String f37477b;

        /* renamed from: c */
        private final JSONObject f37478c;

        /* renamed from: d */
        private String f37479d;

        public c(String str, String str2, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, "adId");
            AbstractC10379bz0.m10865q(str2, b.f37475g);
            AbstractC10379bz0.m10865q(jSONObject, "params");
            this.f37476a = str;
            this.f37477b = str2;
            this.f37478c = jSONObject;
            this.f37479d = AbstractC8432xM.m35719e("toString(...)");
        }

        /* renamed from: a */
        public final String m23863a() {
            return this.f37476a;
        }

        /* renamed from: b */
        public final String m23865b() {
            return this.f37477b;
        }

        /* renamed from: c */
        public final JSONObject m23866c() {
            return this.f37478c;
        }

        /* renamed from: d */
        public final String m23867d() {
            return this.f37476a;
        }

        /* renamed from: e */
        public final String m23868e() {
            return this.f37477b;
        }

        public boolean equals(Object obj) {
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            return AbstractC10379bz0.m10859k(this.f37479d, cVar.f37479d) && AbstractC10379bz0.m10859k(this.f37476a, cVar.f37476a) && AbstractC10379bz0.m10859k(this.f37477b, cVar.f37477b) && AbstractC10379bz0.m10859k(this.f37478c.toString(), cVar.f37478c.toString());
        }

        /* renamed from: f */
        public final String m23869f() {
            return this.f37479d;
        }

        /* renamed from: g */
        public final JSONObject m23870g() {
            return this.f37478c;
        }

        /* renamed from: h */
        public final String m23871h() {
            String jSONObject = IronSourceNetworkBridge.jsonObjectInit().put(b.f37470b, this.f37479d).put("adId", this.f37476a).put("params", this.f37478c).toString();
            AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
            return jSONObject;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public String toString() {
            String str = this.f37476a;
            String str2 = this.f37477b;
            JSONObject jSONObject = this.f37478c;
            StringBuilder m34593k = AbstractC13186t92.m34593k("MessageToController(adId=", str, ", command=", str2, ", params=");
            m34593k.append(jSONObject);
            m34593k.append(")");
            return m34593k.toString();
        }

        /* renamed from: a */
        public final c m23862a(String str, String str2, JSONObject jSONObject) {
            AbstractC10379bz0.m10865q(str, "adId");
            AbstractC10379bz0.m10865q(str2, b.f37475g);
            AbstractC10379bz0.m10865q(jSONObject, "params");
            return new c(str, str2, jSONObject);
        }

        /* renamed from: a */
        public static /* synthetic */ c m23861a(c cVar, String str, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cVar.f37476a;
            }
            if ((i & 2) != 0) {
                str2 = cVar.f37477b;
            }
            if ((i & 4) != 0) {
                jSONObject = cVar.f37478c;
            }
            return cVar.m23862a(str, str2, jSONObject);
        }

        /* renamed from: a */
        public final void m23864a(String str) {
            AbstractC10379bz0.m10865q(str, "<set-?>");
            this.f37479d = str;
        }
    }
}
