package com.ironsource;

import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C0599J5;
import p000.GD0;

/* renamed from: com.ironsource.v1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5376v1 {

    /* renamed from: a */
    public static final C5376v1 f38037a = new C5376v1();

    /* renamed from: com.ironsource.v1$a */
    public static final class a implements InterfaceC5395w1 {

        /* renamed from: a */
        private final IronSource.EnumC5137a f38038a;

        public a(IronSource.EnumC5137a enumC5137a) {
            AbstractC10379bz0.m10865q(enumC5137a, "value");
            this.f38038a = enumC5137a;
        }

        /* renamed from: a */
        private final IronSource.EnumC5137a m24437a() {
            return this.f38038a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f38038a == ((a) obj).f38038a;
        }

        public int hashCode() {
            return this.f38038a.hashCode();
        }

        public String toString() {
            return "AdFormatEntity(value=" + this.f38038a + ")";
        }

        /* renamed from: a */
        public final a m24439a(IronSource.EnumC5137a enumC5137a) {
            AbstractC10379bz0.m10865q(enumC5137a, "value");
            return new a(enumC5137a);
        }

        /* renamed from: a */
        public static /* synthetic */ a m24438a(a aVar, IronSource.EnumC5137a enumC5137a, int i, Object obj) {
            if ((i & 1) != 0) {
                enumC5137a = aVar.f38038a;
            }
            return aVar.m24439a(enumC5137a);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("adUnit", Integer.valueOf(C3751Zf.m20373c(this.f38038a)));
        }
    }

    /* renamed from: com.ironsource.v1$b */
    public static final class b implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38039a;

        public b(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.f38039a = str;
        }

        /* renamed from: a */
        private final String m24442a() {
            return this.f38039a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && AbstractC10379bz0.m10859k(this.f38039a, ((b) obj).f38039a);
        }

        public int hashCode() {
            return this.f38039a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("AdIdentifier(value=", this.f38039a, ")");
        }

        /* renamed from: a */
        public final b m24443a(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return new b(str);
        }

        /* renamed from: a */
        public static /* synthetic */ b m24441a(b bVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bVar.f38039a;
            }
            return bVar.m24443a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_IRONSOURCE_AD_OBJECT_ID, this.f38039a);
        }
    }

    /* renamed from: com.ironsource.v1$c */
    public static final class c implements InterfaceC5395w1 {

        /* renamed from: a */
        private final C0599J5 f38040a;

        public c(C0599J5 c0599j5) {
            AbstractC10379bz0.m10865q(c0599j5, "size");
            this.f38040a = c0599j5;
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            int i;
            AbstractC10379bz0.m10865q(map, "bundle");
            String str = this.f38040a.f6833c;
            int hashCode = str.hashCode();
            if (hashCode == -96588539) {
                if (str.equals("MEDIUM_RECTANGLE")) {
                    i = 3;
                }
                i = 0;
            } else if (hashCode == 72205083) {
                if (str.equals(C5166j.f36413b)) {
                    i = 2;
                }
                i = 0;
            } else if (hashCode != 446888797) {
                if (hashCode == 1951953708 && str.equals("BANNER")) {
                    i = 1;
                }
                i = 0;
            } else {
                if (str.equals(C5166j.f36415d)) {
                    i = 4;
                }
                i = 0;
            }
            map.put(C5166j.f36419h, Integer.valueOf(i));
        }
    }

    /* renamed from: com.ironsource.v1$d */
    public static final class d implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38041a;

        public d(String str) {
            AbstractC10379bz0.m10865q(str, "auctionId");
            this.f38041a = str;
        }

        /* renamed from: a */
        private final String m24445a() {
            return this.f38041a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && AbstractC10379bz0.m10859k(this.f38041a, ((d) obj).f38041a);
        }

        public int hashCode() {
            return this.f38041a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("AuctionId(auctionId=", this.f38041a, ")");
        }

        /* renamed from: a */
        public final d m24446a(String str) {
            AbstractC10379bz0.m10865q(str, "auctionId");
            return new d(str);
        }

        /* renamed from: a */
        public static /* synthetic */ d m24444a(d dVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dVar.f38041a;
            }
            return dVar.m24446a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("auctionId", this.f38041a);
        }
    }

    /* renamed from: com.ironsource.v1$e */
    public static final class e implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38042a;

        public e(int i) {
            this.f38042a = i;
        }

        /* renamed from: a */
        private final int m24447a() {
            return this.f38042a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && this.f38042a == ((e) obj).f38042a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38042a);
        }

        public String toString() {
            return GD0.m2526h(this.f38042a, "DemandOnly(value=", ")");
        }

        /* renamed from: a */
        public final e m24449a(int i) {
            return new e(i);
        }

        /* renamed from: a */
        public static /* synthetic */ e m24448a(e eVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = eVar.f38042a;
            }
            return eVar.m24449a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_DEMAND_ONLY, Integer.valueOf(this.f38042a));
        }
    }

    /* renamed from: com.ironsource.v1$f */
    public static final class f implements InterfaceC5395w1 {

        /* renamed from: a */
        private final long f38043a;

        public f(long j) {
            this.f38043a = j;
        }

        /* renamed from: a */
        private final long m24450a() {
            return this.f38043a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f38043a == ((f) obj).f38043a;
        }

        public int hashCode() {
            return Long.hashCode(this.f38043a);
        }

        public String toString() {
            return AbstractC9327Mm1.m4806m(this.f38043a, "Duration(duration=", ")");
        }

        /* renamed from: a */
        public final f m24452a(long j) {
            return new f(j);
        }

        /* renamed from: a */
        public static /* synthetic */ f m24451a(f fVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = fVar.f38043a;
            }
            return fVar.m24452a(j);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("duration", Long.valueOf(this.f38043a));
        }
    }

    /* renamed from: com.ironsource.v1$g */
    public static final class g implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38044a;

        public g(String str) {
            AbstractC10379bz0.m10865q(str, "dynamicSourceId");
            this.f38044a = str;
        }

        /* renamed from: a */
        private final String m24454a() {
            return this.f38044a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && AbstractC10379bz0.m10859k(this.f38044a, ((g) obj).f38044a);
        }

        public int hashCode() {
            return this.f38044a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("DynamicDemandSourceId(dynamicSourceId=", this.f38044a, ")");
        }

        /* renamed from: a */
        public final g m24455a(String str) {
            AbstractC10379bz0.m10865q(str, "dynamicSourceId");
            return new g(str);
        }

        /* renamed from: a */
        public static /* synthetic */ g m24453a(g gVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gVar.f38044a;
            }
            return gVar.m24455a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("dynamicDemandSource", this.f38044a);
        }
    }

    /* renamed from: com.ironsource.v1$h */
    public static final class h implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38045a;

        public h(String str) {
            AbstractC10379bz0.m10865q(str, "sourceId");
            this.f38045a = str;
        }

        /* renamed from: a */
        private final String m24457a() {
            return this.f38045a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && AbstractC10379bz0.m10859k(this.f38045a, ((h) obj).f38045a);
        }

        public int hashCode() {
            return this.f38045a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("DynamicSourceId(sourceId=", this.f38045a, ")");
        }

        /* renamed from: a */
        public final h m24458a(String str) {
            AbstractC10379bz0.m10865q(str, "sourceId");
            return new h(str);
        }

        /* renamed from: a */
        public static /* synthetic */ h m24456a(h hVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hVar.f38045a;
            }
            return hVar.m24458a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("dynamicDemandSource", this.f38045a);
        }
    }

    /* renamed from: com.ironsource.v1$i */
    public static final class i implements InterfaceC5395w1 {

        /* renamed from: a */
        public static final i f38046a = new i();

        private i() {
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
        }
    }

    /* renamed from: com.ironsource.v1$j */
    public static final class j implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38047a;

        public j(int i) {
            this.f38047a = i;
        }

        /* renamed from: a */
        private final int m24459a() {
            return this.f38047a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && this.f38047a == ((j) obj).f38047a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38047a);
        }

        public String toString() {
            return GD0.m2526h(this.f38047a, "ErrorCode(code=", ")");
        }

        /* renamed from: a */
        public final j m24461a(int i) {
            return new j(i);
        }

        /* renamed from: a */
        public static /* synthetic */ j m24460a(j jVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = jVar.f38047a;
            }
            return jVar.m24461a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("errorCode", Integer.valueOf(this.f38047a));
        }
    }

    /* renamed from: com.ironsource.v1$k */
    public static final class k implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38048a;

        public k(String str) {
            this.f38048a = str;
        }

        /* renamed from: a */
        private final String m24463a() {
            return this.f38048a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof k) && AbstractC10379bz0.m10859k(this.f38048a, ((k) obj).f38048a);
        }

        public int hashCode() {
            String str = this.f38048a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("ErrorReason(reason=", this.f38048a, ")");
        }

        /* renamed from: a */
        public final k m24464a(String str) {
            return new k(str);
        }

        /* renamed from: a */
        public static /* synthetic */ k m24462a(k kVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = kVar.f38048a;
            }
            return kVar.m24464a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            String str = this.f38048a;
            if (str == null || str.length() == 0) {
                return;
            }
            map.put("reason", this.f38048a);
        }
    }

    /* renamed from: com.ironsource.v1$l */
    public static final class l implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38049a;

        public l(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.f38049a = str;
        }

        /* renamed from: a */
        private final String m24466a() {
            return this.f38049a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && AbstractC10379bz0.m10859k(this.f38049a, ((l) obj).f38049a);
        }

        public int hashCode() {
            return this.f38049a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Ext1(value=", this.f38049a, ")");
        }

        /* renamed from: a */
        public final l m24467a(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return new l(str);
        }

        /* renamed from: a */
        public static /* synthetic */ l m24465a(l lVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = lVar.f38049a;
            }
            return lVar.m24467a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_EXT1, this.f38049a);
        }
    }

    /* renamed from: com.ironsource.v1$m */
    public static final class m implements InterfaceC5395w1 {

        /* renamed from: a */
        private final JSONObject f38050a;

        public m(JSONObject jSONObject) {
            this.f38050a = jSONObject;
        }

        /* renamed from: a */
        private final JSONObject m24469a() {
            return this.f38050a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof m) && AbstractC10379bz0.m10859k(this.f38050a, ((m) obj).f38050a);
        }

        public int hashCode() {
            JSONObject jSONObject = this.f38050a;
            if (jSONObject == null) {
                return 0;
            }
            return jSONObject.hashCode();
        }

        public String toString() {
            return "GenericParams(genericParams=" + this.f38050a + ")";
        }

        /* renamed from: a */
        public final m m24470a(JSONObject jSONObject) {
            return new m(jSONObject);
        }

        /* renamed from: a */
        public static /* synthetic */ m m24468a(m mVar, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                jSONObject = mVar.f38050a;
            }
            return mVar.m24470a(jSONObject);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            JSONObject jSONObject = this.f38050a;
            if (jSONObject == null) {
                return;
            }
            map.put("genericParams", jSONObject);
        }
    }

    /* renamed from: com.ironsource.v1$n */
    public static final class n implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38051a;

        public n(int i) {
            this.f38051a = i;
        }

        /* renamed from: a */
        private final int m24471a() {
            return this.f38051a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof n) && this.f38051a == ((n) obj).f38051a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38051a);
        }

        public String toString() {
            return GD0.m2526h(this.f38051a, "InstanceType(instanceType=", ")");
        }

        /* renamed from: a */
        public final n m24473a(int i) {
            return new n(i);
        }

        /* renamed from: a */
        public static /* synthetic */ n m24472a(n nVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = nVar.f38051a;
            }
            return nVar.m24473a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("instanceType", Integer.valueOf(this.f38051a));
        }
    }

    /* renamed from: com.ironsource.v1$o */
    public static final class o implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38052a;

        public o(int i) {
            this.f38052a = i;
        }

        /* renamed from: a */
        private final int m24474a() {
            return this.f38052a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof o) && this.f38052a == ((o) obj).f38052a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38052a);
        }

        public String toString() {
            return GD0.m2526h(this.f38052a, "MultipleAdObjects(value=", ")");
        }

        /* renamed from: a */
        public final o m24476a(int i) {
            return new o(i);
        }

        /* renamed from: a */
        public static /* synthetic */ o m24475a(o oVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = oVar.f38052a;
            }
            return oVar.m24476a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("isMultipleAdObjects", Integer.valueOf(this.f38052a));
        }
    }

    /* renamed from: com.ironsource.v1$p */
    public static final class p implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38053a;

        public p(int i) {
            this.f38053a = i;
        }

        /* renamed from: a */
        private final int m24477a() {
            return this.f38053a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && this.f38053a == ((p) obj).f38053a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38053a);
        }

        public String toString() {
            return GD0.m2526h(this.f38053a, "OneFlow(value=", ")");
        }

        /* renamed from: a */
        public final p m24479a(int i) {
            return new p(i);
        }

        /* renamed from: a */
        public static /* synthetic */ p m24478a(p pVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = pVar.f38053a;
            }
            return pVar.m24479a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("isOneFlow", Integer.valueOf(this.f38053a));
        }
    }

    /* renamed from: com.ironsource.v1$q */
    public static final class q implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38054a;

        public q(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.f38054a = str;
        }

        /* renamed from: a */
        private final String m24481a() {
            return this.f38054a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && AbstractC10379bz0.m10859k(this.f38054a, ((q) obj).f38054a);
        }

        public int hashCode() {
            return this.f38054a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Placement(value=", this.f38054a, ")");
        }

        /* renamed from: a */
        public final q m24482a(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return new q(str);
        }

        /* renamed from: a */
        public static /* synthetic */ q m24480a(q qVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = qVar.f38054a;
            }
            return qVar.m24482a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("placement", this.f38054a);
        }
    }

    /* renamed from: com.ironsource.v1$r */
    public static final class r implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38055a;

        public r(int i) {
            this.f38055a = i;
        }

        /* renamed from: a */
        private final int m24483a() {
            return this.f38055a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && this.f38055a == ((r) obj).f38055a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38055a);
        }

        public String toString() {
            return GD0.m2526h(this.f38055a, "Programmatic(programmatic=", ")");
        }

        /* renamed from: a */
        public final r m24485a(int i) {
            return new r(i);
        }

        /* renamed from: a */
        public static /* synthetic */ r m24484a(r rVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rVar.f38055a;
            }
            return rVar.m24485a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(this.f38055a));
        }
    }

    /* renamed from: com.ironsource.v1$s */
    public static final class s implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38056a;

        public s(String str) {
            AbstractC10379bz0.m10865q(str, "sourceName");
            this.f38056a = str;
        }

        /* renamed from: a */
        private final String m24487a() {
            return this.f38056a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && AbstractC10379bz0.m10859k(this.f38056a, ((s) obj).f38056a);
        }

        public int hashCode() {
            return this.f38056a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("Provider(sourceName=", this.f38056a, ")");
        }

        /* renamed from: a */
        public final s m24488a(String str) {
            AbstractC10379bz0.m10865q(str, "sourceName");
            return new s(str);
        }

        /* renamed from: a */
        public static /* synthetic */ s m24486a(s sVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sVar.f38056a;
            }
            return sVar.m24488a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROVIDER, this.f38056a);
        }
    }

    /* renamed from: com.ironsource.v1$t */
    public static final class t implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38057a;

        public t(int i) {
            this.f38057a = i;
        }

        /* renamed from: a */
        private final int m24489a() {
            return this.f38057a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof t) && this.f38057a == ((t) obj).f38057a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38057a);
        }

        public String toString() {
            return GD0.m2526h(this.f38057a, "RewardAmount(value=", ")");
        }

        /* renamed from: a */
        public final t m24491a(int i) {
            return new t(i);
        }

        /* renamed from: a */
        public static /* synthetic */ t m24490a(t tVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tVar.f38057a;
            }
            return tVar.m24491a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(this.f38057a));
        }
    }

    /* renamed from: com.ironsource.v1$u */
    public static final class u implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38058a;

        public u(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.f38058a = str;
        }

        /* renamed from: a */
        private final String m24493a() {
            return this.f38058a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof u) && AbstractC10379bz0.m10859k(this.f38058a, ((u) obj).f38058a);
        }

        public int hashCode() {
            return this.f38058a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("RewardName(value=", this.f38058a, ")");
        }

        /* renamed from: a */
        public final u m24494a(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return new u(str);
        }

        /* renamed from: a */
        public static /* synthetic */ u m24492a(u uVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uVar.f38058a;
            }
            return uVar.m24494a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_REWARD_NAME, this.f38058a);
        }
    }

    /* renamed from: com.ironsource.v1$v */
    public static final class v implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38059a;

        public v(String str) {
            AbstractC10379bz0.m10865q(str, "version");
            this.f38059a = str;
        }

        /* renamed from: a */
        private final String m24496a() {
            return this.f38059a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof v) && AbstractC10379bz0.m10859k(this.f38059a, ((v) obj).f38059a);
        }

        public int hashCode() {
            return this.f38059a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("SdkVersion(version=", this.f38059a, ")");
        }

        /* renamed from: a */
        public final v m24497a(String str) {
            AbstractC10379bz0.m10865q(str, "version");
            return new v(str);
        }

        /* renamed from: a */
        public static /* synthetic */ v m24495a(v vVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = vVar.f38059a;
            }
            return vVar.m24497a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, this.f38059a);
        }
    }

    /* renamed from: com.ironsource.v1$w */
    public static final class w implements InterfaceC5395w1 {

        /* renamed from: a */
        private final int f38060a;

        public w(int i) {
            this.f38060a = i;
        }

        /* renamed from: a */
        private final int m24498a() {
            return this.f38060a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof w) && this.f38060a == ((w) obj).f38060a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f38060a);
        }

        public String toString() {
            return GD0.m2526h(this.f38060a, "SessionDepth(sessionDepth=", ")");
        }

        /* renamed from: a */
        public final w m24500a(int i) {
            return new w(i);
        }

        /* renamed from: a */
        public static /* synthetic */ w m24499a(w wVar, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = wVar.f38060a;
            }
            return wVar.m24500a(i);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("sessionDepth", Integer.valueOf(this.f38060a));
        }
    }

    /* renamed from: com.ironsource.v1$x */
    public static final class x implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38061a;

        public x(String str) {
            AbstractC10379bz0.m10865q(str, "subProviderId");
            this.f38061a = str;
        }

        /* renamed from: a */
        private final String m24502a() {
            return this.f38061a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && AbstractC10379bz0.m10859k(this.f38061a, ((x) obj).f38061a);
        }

        public int hashCode() {
            return this.f38061a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("SubProviderId(subProviderId=", this.f38061a, ")");
        }

        /* renamed from: a */
        public final x m24503a(String str) {
            AbstractC10379bz0.m10865q(str, "subProviderId");
            return new x(str);
        }

        /* renamed from: a */
        public static /* synthetic */ x m24501a(x xVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = xVar.f38061a;
            }
            return xVar.m24503a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put("spId", this.f38061a);
        }
    }

    /* renamed from: com.ironsource.v1$y */
    public static final class y implements InterfaceC5395w1 {

        /* renamed from: a */
        private final String f38062a;

        public y(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.f38062a = str;
        }

        /* renamed from: a */
        private final String m24505a() {
            return this.f38062a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof y) && AbstractC10379bz0.m10859k(this.f38062a, ((y) obj).f38062a);
        }

        public int hashCode() {
            return this.f38062a.hashCode();
        }

        public String toString() {
            return AbstractC8323vk.m35203n("TransId(value=", this.f38062a, ")");
        }

        /* renamed from: a */
        public final y m24506a(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return new y(str);
        }

        /* renamed from: a */
        public static /* synthetic */ y m24504a(y yVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = yVar.f38062a;
            }
            return yVar.m24506a(str);
        }

        @Override // com.ironsource.InterfaceC5395w1
        /* renamed from: a */
        public void mo24440a(Map<String, Object> map) {
            AbstractC10379bz0.m10865q(map, "bundle");
            map.put(IronSourceConstants.EVENTS_TRANS_ID, this.f38062a);
        }
    }

    private C5376v1() {
    }
}
