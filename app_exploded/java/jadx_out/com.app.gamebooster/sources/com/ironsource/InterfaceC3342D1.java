package com.ironsource;

import com.ironsource.C3385F8;
import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.GD0;

/* renamed from: com.ironsource.D1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC3342D1 {

    /* renamed from: a */
    public static final b f28230a = b.f28246a;

    /* renamed from: com.ironsource.D1$a */
    public interface a extends InterfaceC3342D1 {

        /* renamed from: com.ironsource.D1$a$a, reason: collision with other inner class name */
        public static final class C8624a implements a {

            /* renamed from: b */
            private final String f28231b;

            /* renamed from: c */
            private final String f28232c;

            /* renamed from: d */
            private final C3385F8.e f28233d;

            /* renamed from: e */
            private final String f28234e;

            /* renamed from: f */
            private final String f28235f;

            /* renamed from: g */
            private final C8625a f28236g;

            /* renamed from: h */
            private final int f28237h;

            /* renamed from: i */
            private final int f28238i;

            /* renamed from: com.ironsource.D1$a$a$a, reason: collision with other inner class name */
            public static final class C8625a {

                /* renamed from: a */
                private final int f28239a;

                /* renamed from: b */
                private final int f28240b;

                public C8625a(int i, int i2) {
                    this.f28239a = i;
                    this.f28240b = i2;
                }

                /* renamed from: a */
                public final int m17980a() {
                    return this.f28239a;
                }

                /* renamed from: b */
                public final int m17982b() {
                    return this.f28240b;
                }

                /* renamed from: c */
                public final int m17983c() {
                    return this.f28239a;
                }

                /* renamed from: d */
                public final int m17984d() {
                    return this.f28240b;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C8625a)) {
                        return false;
                    }
                    C8625a c8625a = (C8625a) obj;
                    return this.f28239a == c8625a.f28239a && this.f28240b == c8625a.f28240b;
                }

                public int hashCode() {
                    return Integer.hashCode(this.f28240b) + (Integer.hashCode(this.f28239a) * 31);
                }

                public String toString() {
                    return GD0.m2525g(this.f28239a, "Coordinates(x=", this.f28240b, ", y=", ")");
                }

                /* renamed from: a */
                public final C8625a m17981a(int i, int i2) {
                    return new C8625a(i, i2);
                }

                /* renamed from: a */
                public static /* synthetic */ C8625a m17979a(C8625a c8625a, int i, int i2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i = c8625a.f28239a;
                    }
                    if ((i3 & 2) != 0) {
                        i2 = c8625a.f28240b;
                    }
                    return c8625a.m17981a(i, i2);
                }
            }

            public C8624a(String str, String str2, C3385F8.e eVar, String str3, String str4, C8625a c8625a, int i, int i2) {
                AbstractC10379bz0.m10865q(str, "successCallback");
                AbstractC10379bz0.m10865q(str2, "failCallback");
                AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
                AbstractC10379bz0.m10865q(str3, "demandSourceName");
                AbstractC10379bz0.m10865q(str4, "url");
                AbstractC10379bz0.m10865q(c8625a, C5192n4.f36678f);
                this.f28231b = str;
                this.f28232c = str2;
                this.f28233d = eVar;
                this.f28234e = str3;
                this.f28235f = str4;
                this.f28236g = c8625a;
                this.f28237h = i;
                this.f28238i = i2;
            }

            /* renamed from: a */
            public final C8624a m17967a(String str, String str2, C3385F8.e eVar, String str3, String str4, C8625a c8625a, int i, int i2) {
                AbstractC10379bz0.m10865q(str, "successCallback");
                AbstractC10379bz0.m10865q(str2, "failCallback");
                AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
                AbstractC10379bz0.m10865q(str3, "demandSourceName");
                AbstractC10379bz0.m10865q(str4, "url");
                AbstractC10379bz0.m10865q(c8625a, C5192n4.f36678f);
                return new C8624a(str, str2, eVar, str3, str4, c8625a, i, i2);
            }

            @Override // com.ironsource.InterfaceC3342D1.a
            /* renamed from: b */
            public String mo17965b() {
                return this.f28235f;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: c */
            public String mo17962c() {
                return this.f28232c;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: d */
            public C3385F8.e mo17963d() {
                return this.f28233d;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: e */
            public String mo17964e() {
                return this.f28234e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C8624a)) {
                    return false;
                }
                C8624a c8624a = (C8624a) obj;
                return AbstractC10379bz0.m10859k(this.f28231b, c8624a.f28231b) && AbstractC10379bz0.m10859k(this.f28232c, c8624a.f28232c) && this.f28233d == c8624a.f28233d && AbstractC10379bz0.m10859k(this.f28234e, c8624a.f28234e) && AbstractC10379bz0.m10859k(this.f28235f, c8624a.f28235f) && AbstractC10379bz0.m10859k(this.f28236g, c8624a.f28236g) && this.f28237h == c8624a.f28237h && this.f28238i == c8624a.f28238i;
            }

            /* renamed from: f */
            public final String m17968f() {
                return this.f28231b;
            }

            /* renamed from: g */
            public final String m17969g() {
                return this.f28232c;
            }

            /* renamed from: h */
            public final C3385F8.e m17970h() {
                return this.f28233d;
            }

            public int hashCode() {
                return Integer.hashCode(this.f28238i) + GD0.m2519a(this.f28237h, (this.f28236g.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((this.f28233d.hashCode() + AbstractC13186t92.m34585c(this.f28231b.hashCode() * 31, 31, this.f28232c)) * 31, 31, this.f28234e), 31, this.f28235f)) * 31, 31);
            }

            /* renamed from: i */
            public final String m17971i() {
                return this.f28234e;
            }

            /* renamed from: j */
            public final String m17972j() {
                return this.f28235f;
            }

            /* renamed from: k */
            public final C8625a m17973k() {
                return this.f28236g;
            }

            /* renamed from: l */
            public final int m17974l() {
                return this.f28237h;
            }

            /* renamed from: m */
            public final int m17975m() {
                return this.f28238i;
            }

            /* renamed from: n */
            public final int m17976n() {
                return this.f28237h;
            }

            /* renamed from: o */
            public final C8625a m17977o() {
                return this.f28236g;
            }

            /* renamed from: p */
            public final int m17978p() {
                return this.f28238i;
            }

            public String toString() {
                String str = this.f28231b;
                String str2 = this.f28232c;
                C3385F8.e eVar = this.f28233d;
                String str3 = this.f28234e;
                String str4 = this.f28235f;
                C8625a c8625a = this.f28236g;
                int i = this.f28237h;
                int i2 = this.f28238i;
                StringBuilder m34593k = AbstractC13186t92.m34593k("Click(successCallback=", str, ", failCallback=", str2, ", productType=");
                m34593k.append(eVar);
                m34593k.append(", demandSourceName=");
                m34593k.append(str3);
                m34593k.append(", url=");
                m34593k.append(str4);
                m34593k.append(", coordinates=");
                m34593k.append(c8625a);
                m34593k.append(", action=");
                m34593k.append(i);
                m34593k.append(", metaState=");
                m34593k.append(i2);
                m34593k.append(")");
                return m34593k.toString();
            }

            /* renamed from: a */
            public static /* synthetic */ C8624a m17966a(C8624a c8624a, String str, String str2, C3385F8.e eVar, String str3, String str4, C8625a c8625a, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = c8624a.f28231b;
                }
                if ((i3 & 2) != 0) {
                    str2 = c8624a.f28232c;
                }
                if ((i3 & 4) != 0) {
                    eVar = c8624a.f28233d;
                }
                if ((i3 & 8) != 0) {
                    str3 = c8624a.f28234e;
                }
                if ((i3 & 16) != 0) {
                    str4 = c8624a.f28235f;
                }
                if ((i3 & 32) != 0) {
                    c8625a = c8624a.f28236g;
                }
                if ((i3 & 64) != 0) {
                    i = c8624a.f28237h;
                }
                if ((i3 & 128) != 0) {
                    i2 = c8624a.f28238i;
                }
                int i4 = i;
                int i5 = i2;
                String str5 = str4;
                C8625a c8625a2 = c8625a;
                return c8624a.m17967a(str, str2, eVar, str3, str5, c8625a2, i4, i5);
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: a */
            public String mo17961a() {
                return this.f28231b;
            }
        }

        /* renamed from: com.ironsource.D1$a$b */
        public static final class b implements a {

            /* renamed from: b */
            private final String f28241b;

            /* renamed from: c */
            private final String f28242c;

            /* renamed from: d */
            private final C3385F8.e f28243d;

            /* renamed from: e */
            private final String f28244e;

            /* renamed from: f */
            private final String f28245f;

            public b(String str, String str2, C3385F8.e eVar, String str3, String str4) {
                AbstractC10379bz0.m10865q(str, "successCallback");
                AbstractC10379bz0.m10865q(str2, "failCallback");
                AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
                AbstractC10379bz0.m10865q(str3, "demandSourceName");
                AbstractC10379bz0.m10865q(str4, "url");
                this.f28241b = str;
                this.f28242c = str2;
                this.f28243d = eVar;
                this.f28244e = str3;
                this.f28245f = str4;
            }

            /* renamed from: a */
            public final b m17986a(String str, String str2, C3385F8.e eVar, String str3, String str4) {
                AbstractC10379bz0.m10865q(str, "successCallback");
                AbstractC10379bz0.m10865q(str2, "failCallback");
                AbstractC10379bz0.m10865q(eVar, C5126m4.i.f35977m);
                AbstractC10379bz0.m10865q(str3, "demandSourceName");
                AbstractC10379bz0.m10865q(str4, "url");
                return new b(str, str2, eVar, str3, str4);
            }

            @Override // com.ironsource.InterfaceC3342D1.a
            /* renamed from: b */
            public String mo17965b() {
                return this.f28245f;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: c */
            public String mo17962c() {
                return this.f28242c;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: d */
            public C3385F8.e mo17963d() {
                return this.f28243d;
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: e */
            public String mo17964e() {
                return this.f28244e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return AbstractC10379bz0.m10859k(this.f28241b, bVar.f28241b) && AbstractC10379bz0.m10859k(this.f28242c, bVar.f28242c) && this.f28243d == bVar.f28243d && AbstractC10379bz0.m10859k(this.f28244e, bVar.f28244e) && AbstractC10379bz0.m10859k(this.f28245f, bVar.f28245f);
            }

            /* renamed from: f */
            public final String m17987f() {
                return this.f28241b;
            }

            /* renamed from: g */
            public final String m17988g() {
                return this.f28242c;
            }

            /* renamed from: h */
            public final C3385F8.e m17989h() {
                return this.f28243d;
            }

            public int hashCode() {
                return this.f28245f.hashCode() + AbstractC13186t92.m34585c((this.f28243d.hashCode() + AbstractC13186t92.m34585c(this.f28241b.hashCode() * 31, 31, this.f28242c)) * 31, 31, this.f28244e);
            }

            /* renamed from: i */
            public final String m17990i() {
                return this.f28244e;
            }

            /* renamed from: j */
            public final String m17991j() {
                return this.f28245f;
            }

            public String toString() {
                String str = this.f28241b;
                String str2 = this.f28242c;
                C3385F8.e eVar = this.f28243d;
                String str3 = this.f28244e;
                String str4 = this.f28245f;
                StringBuilder m34593k = AbstractC13186t92.m34593k("Impression(successCallback=", str, ", failCallback=", str2, ", productType=");
                m34593k.append(eVar);
                m34593k.append(", demandSourceName=");
                m34593k.append(str3);
                m34593k.append(", url=");
                return AbstractC0804Lz.m4595l(str4, ")", m34593k);
            }

            /* renamed from: a */
            public static /* synthetic */ b m17985a(b bVar, String str, String str2, C3385F8.e eVar, String str3, String str4, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bVar.f28241b;
                }
                if ((i & 2) != 0) {
                    str2 = bVar.f28242c;
                }
                if ((i & 4) != 0) {
                    eVar = bVar.f28243d;
                }
                if ((i & 8) != 0) {
                    str3 = bVar.f28244e;
                }
                if ((i & 16) != 0) {
                    str4 = bVar.f28245f;
                }
                String str5 = str4;
                C3385F8.e eVar2 = eVar;
                return bVar.m17986a(str, str2, eVar2, str3, str5);
            }

            @Override // com.ironsource.InterfaceC3342D1
            /* renamed from: a */
            public String mo17961a() {
                return this.f28241b;
            }
        }

        /* renamed from: b */
        String mo17965b();
    }

    /* renamed from: a */
    static InterfaceC3342D1 m17960a(String str) {
        return f28230a.m17993a(str);
    }

    /* renamed from: a */
    String mo17961a();

    /* renamed from: c */
    String mo17962c();

    /* renamed from: d */
    C3385F8.e mo17963d();

    /* renamed from: e */
    String mo17964e();

    /* renamed from: com.ironsource.D1$b */
    public static final class b {

        /* renamed from: a */
        static final /* synthetic */ b f28246a = new b();

        private b() {
        }

        /* renamed from: a */
        public final InterfaceC3342D1 m17993a(String str) {
            AbstractC10379bz0.m10865q(str, "jsonString");
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            String optString = jsonObjectInit.optString("type", "none");
            if (AbstractC10379bz0.m10859k(optString, "attribution")) {
                return m17992a(jsonObjectInit);
            }
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("unsupported message type: ", optString));
        }

        /* renamed from: a */
        private final a m17992a(JSONObject jSONObject) {
            String string = jSONObject.getString("success");
            String string2 = jSONObject.getString(C5126m4.g.f35853e);
            String string3 = jSONObject.getString("demandSourceName");
            String string4 = jSONObject.getString(C5126m4.i.f35977m);
            AbstractC10379bz0.m10864p(string4, "getString(...)");
            C3385F8.e valueOf = C3385F8.e.valueOf(string4);
            JSONObject jSONObject2 = jSONObject.getJSONObject("params");
            String string5 = jSONObject2.getString("url");
            String optString = jSONObject2.optString("type");
            if (AbstractC10379bz0.m10859k(optString, C5192n4.f36676d)) {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(C5192n4.f36678f);
                int i = jSONObject3.getInt(C5192n4.f36679g);
                int i2 = jSONObject3.getInt(C5192n4.f36680h);
                int optInt = jSONObject2.optInt("action", 0);
                int optInt2 = jSONObject2.optInt(C5192n4.f36682j, 0);
                AbstractC10379bz0.m10862n(string);
                AbstractC10379bz0.m10862n(string2);
                AbstractC10379bz0.m10862n(string3);
                AbstractC10379bz0.m10862n(string5);
                return new a.C8624a(string, string2, valueOf, string3, string5, new a.C8624a.C8625a(i, i2), optInt, optInt2);
            }
            if (AbstractC10379bz0.m10859k(optString, "impression")) {
                AbstractC10379bz0.m10862n(string);
                AbstractC10379bz0.m10862n(string2);
                AbstractC10379bz0.m10862n(string3);
                AbstractC10379bz0.m10862n(string5);
                return new a.b(string, string2, valueOf, string3, string5);
            }
            throw new IllegalArgumentException(AbstractC8323vk.m35202m("JSON does not contain valid type: ", jSONObject2.optString("type")));
        }
    }
}
