package com.ironsource;

import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8272uz;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.LV1;

/* renamed from: com.ironsource.Sb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3621Sb {

    /* renamed from: e */
    public static final a f29791e = new a(null);

    /* renamed from: f */
    private static final String f29792f = "graceDuration";

    /* renamed from: g */
    private static final String f29793g = "graceOutcome";

    /* renamed from: h */
    private static final String f29794h = "heldDuration";

    /* renamed from: i */
    private static final String f29795i = "instances";

    /* renamed from: j */
    private static final String f29796j = "id";

    /* renamed from: k */
    private static final String f29797k = "adNetwork";

    /* renamed from: l */
    private static final String f29798l = "showOrderIndex";

    /* renamed from: m */
    private static final String f29799m = "loadOrderIndex";

    /* renamed from: n */
    private static final String f29800n = "revenue";

    /* renamed from: o */
    private static final String f29801o = "precision";

    /* renamed from: p */
    private static final String f29802p = "status";

    /* renamed from: q */
    private static final String f29803q = "delivered";

    /* renamed from: a */
    private final long f29804a;

    /* renamed from: b */
    private final b f29805b;

    /* renamed from: c */
    private final long f29806c;

    /* renamed from: d */
    private final List<c> f29807d;

    /* renamed from: com.ironsource.Sb$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.Sb$b */
    public static final class b {

        /* renamed from: b */
        public static final b f29808b = new b("NOT_SCHEDULED", 0, "not_scheduled");

        /* renamed from: c */
        public static final b f29809c = new b("BEST_LOADED", 1, "best_loaded");

        /* renamed from: d */
        public static final b f29810d = new b("BETTER_LOADED_GRACE_EXPIRED", 2, "better_loaded_grace_expired");

        /* renamed from: e */
        public static final b f29811e = new b("BETTER_LOADED_BEST_FAILED", 3, "better_loaded_best_failed");

        /* renamed from: f */
        public static final b f29812f = new b("INITIAL_LOADED_GRACE_EXPIRED", 4, "initial_loaded_grace_expired");

        /* renamed from: g */
        public static final b f29813g = new b("INITIAL_LOADED_BEST_FAILED", 5, "initial_loaded_best_failed");

        /* renamed from: h */
        private static final /* synthetic */ b[] f29814h;

        /* renamed from: i */
        private static final /* synthetic */ EnumEntries f29815i;

        /* renamed from: a */
        private final String f29816a;

        static {
            b[] m19596a = m19596a();
            f29814h = m19596a;
            f29815i = LV1.m4405s(m19596a);
        }

        private b(String str, int i, String str2) {
            this.f29816a = str2;
        }

        /* renamed from: a */
        private static final /* synthetic */ b[] m19596a() {
            return new b[]{f29808b, f29809c, f29810d, f29811e, f29812f, f29813g};
        }

        /* renamed from: b */
        public static EnumEntries m19597b() {
            return f29815i;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f29814h.clone();
        }

        /* renamed from: c */
        public final String m19598c() {
            return this.f29816a;
        }
    }

    /* renamed from: com.ironsource.Sb$c */
    public static final class c {

        /* renamed from: a */
        private final String f29817a;

        /* renamed from: b */
        private final String f29818b;

        /* renamed from: c */
        private final int f29819c;

        /* renamed from: d */
        private final int f29820d;

        /* renamed from: e */
        private final double f29821e;

        /* renamed from: f */
        private final String f29822f;

        /* renamed from: g */
        private final d f29823g;

        /* renamed from: h */
        private final boolean f29824h;

        public c(String str, String str2, int i, int i2, double d, String str3, d dVar, boolean z) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            AbstractC10379bz0.m10865q(str2, "adNetwork");
            AbstractC10379bz0.m10865q(str3, "precision");
            AbstractC10379bz0.m10865q(dVar, "status");
            this.f29817a = str;
            this.f29818b = str2;
            this.f29819c = i;
            this.f29820d = i2;
            this.f29821e = d;
            this.f29822f = str3;
            this.f29823g = dVar;
            this.f29824h = z;
        }

        /* renamed from: a */
        public final String m19601a() {
            return this.f29817a;
        }

        /* renamed from: b */
        public final String m19602b() {
            return this.f29818b;
        }

        /* renamed from: c */
        public final int m19603c() {
            return this.f29819c;
        }

        /* renamed from: d */
        public final int m19604d() {
            return this.f29820d;
        }

        /* renamed from: e */
        public final double m19605e() {
            return this.f29821e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return AbstractC10379bz0.m10859k(this.f29817a, cVar.f29817a) && AbstractC10379bz0.m10859k(this.f29818b, cVar.f29818b) && this.f29819c == cVar.f29819c && this.f29820d == cVar.f29820d && Double.compare(this.f29821e, cVar.f29821e) == 0 && AbstractC10379bz0.m10859k(this.f29822f, cVar.f29822f) && this.f29823g == cVar.f29823g && this.f29824h == cVar.f29824h;
        }

        /* renamed from: f */
        public final String m19606f() {
            return this.f29822f;
        }

        /* renamed from: g */
        public final d m19607g() {
            return this.f29823g;
        }

        /* renamed from: h */
        public final boolean m19608h() {
            return this.f29824h;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f29824h) + ((this.f29823g.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34584b(GD0.m2519a(this.f29820d, GD0.m2519a(this.f29819c, AbstractC13186t92.m34585c(this.f29817a.hashCode() * 31, 31, this.f29818b), 31), 31), 31, this.f29821e), 31, this.f29822f)) * 31);
        }

        /* renamed from: i */
        public final String m19609i() {
            return this.f29818b;
        }

        /* renamed from: j */
        public final boolean m19610j() {
            return this.f29824h;
        }

        /* renamed from: k */
        public final String m19611k() {
            return this.f29817a;
        }

        /* renamed from: l */
        public final int m19612l() {
            return this.f29820d;
        }

        /* renamed from: m */
        public final String m19613m() {
            return this.f29822f;
        }

        /* renamed from: n */
        public final double m19614n() {
            return this.f29821e;
        }

        /* renamed from: o */
        public final int m19615o() {
            return this.f29819c;
        }

        /* renamed from: p */
        public final d m19616p() {
            return this.f29823g;
        }

        public String toString() {
            String str = this.f29817a;
            String str2 = this.f29818b;
            int i = this.f29819c;
            int i2 = this.f29820d;
            double d = this.f29821e;
            String str3 = this.f29822f;
            d dVar = this.f29823g;
            boolean z = this.f29824h;
            StringBuilder m34593k = AbstractC13186t92.m34593k("InstanceState(instanceId=", str, ", adNetwork=", str2, ", showOrderIndex=");
            AbstractC0804Lz.m4601r(i, i2, ", loadOrderIndex=", ", revenue=", m34593k);
            m34593k.append(d);
            m34593k.append(", precision=");
            m34593k.append(str3);
            m34593k.append(", status=");
            m34593k.append(dVar);
            m34593k.append(", delivered=");
            m34593k.append(z);
            m34593k.append(")");
            return m34593k.toString();
        }

        /* renamed from: a */
        public final c m19600a(String str, String str2, int i, int i2, double d, String str3, d dVar, boolean z) {
            AbstractC10379bz0.m10865q(str, "instanceId");
            AbstractC10379bz0.m10865q(str2, "adNetwork");
            AbstractC10379bz0.m10865q(str3, "precision");
            AbstractC10379bz0.m10865q(dVar, "status");
            return new c(str, str2, i, i2, d, str3, dVar, z);
        }

        /* renamed from: a */
        public static /* synthetic */ c m19599a(c cVar, String str, String str2, int i, int i2, double d, String str3, d dVar, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = cVar.f29817a;
            }
            if ((i3 & 2) != 0) {
                str2 = cVar.f29818b;
            }
            if ((i3 & 4) != 0) {
                i = cVar.f29819c;
            }
            if ((i3 & 8) != 0) {
                i2 = cVar.f29820d;
            }
            if ((i3 & 16) != 0) {
                d = cVar.f29821e;
            }
            if ((i3 & 32) != 0) {
                str3 = cVar.f29822f;
            }
            if ((i3 & 64) != 0) {
                dVar = cVar.f29823g;
            }
            if ((i3 & 128) != 0) {
                z = cVar.f29824h;
            }
            boolean z2 = z;
            String str4 = str3;
            double d2 = d;
            int i4 = i;
            int i5 = i2;
            return cVar.m19600a(str, str2, i4, i5, d2, str4, dVar, z2);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: com.ironsource.Sb$d */
    public static final class d {

        /* renamed from: b */
        public static final d f29825b = new d("LOADING", 0, "loading");

        /* renamed from: c */
        public static final d f29826c = new d("LOADED", 1, C5126m4.i.f35993u);

        /* renamed from: d */
        public static final d f29827d = new d("FAILED", 2, "failed");

        /* renamed from: e */
        private static final /* synthetic */ d[] f29828e;

        /* renamed from: f */
        private static final /* synthetic */ EnumEntries f29829f;

        /* renamed from: a */
        private final String f29830a;

        static {
            d[] m19617a = m19617a();
            f29828e = m19617a;
            f29829f = LV1.m4405s(m19617a);
        }

        private d(String str, int i, String str2) {
            this.f29830a = str2;
        }

        /* renamed from: a */
        private static final /* synthetic */ d[] m19617a() {
            return new d[]{f29825b, f29826c, f29827d};
        }

        /* renamed from: b */
        public static EnumEntries m19618b() {
            return f29829f;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f29828e.clone();
        }

        /* renamed from: c */
        public final String m19619c() {
            return this.f29830a;
        }
    }

    public C3621Sb(long j, b bVar, long j2, List<c> list) {
        AbstractC10379bz0.m10865q(bVar, f29793g);
        AbstractC10379bz0.m10865q(list, "instances");
        this.f29804a = j;
        this.f29805b = bVar;
        this.f29806c = j2;
        this.f29807d = list;
    }

    /* renamed from: a */
    public final long m19586a() {
        return this.f29804a;
    }

    /* renamed from: b */
    public final b m19588b() {
        return this.f29805b;
    }

    /* renamed from: c */
    public final long m19589c() {
        return this.f29806c;
    }

    /* renamed from: d */
    public final List<c> m19590d() {
        return this.f29807d;
    }

    /* renamed from: e */
    public final long m19591e() {
        return this.f29804a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3621Sb)) {
            return false;
        }
        C3621Sb c3621Sb = (C3621Sb) obj;
        return this.f29804a == c3621Sb.f29804a && this.f29805b == c3621Sb.f29805b && this.f29806c == c3621Sb.f29806c && AbstractC10379bz0.m10859k(this.f29807d, c3621Sb.f29807d);
    }

    /* renamed from: f */
    public final b m19592f() {
        return this.f29805b;
    }

    /* renamed from: g */
    public final long m19593g() {
        return this.f29806c;
    }

    /* renamed from: h */
    public final List<c> m19594h() {
        return this.f29807d;
    }

    public int hashCode() {
        return this.f29807d.hashCode() + AbstractC9327Mm1.m4799f((this.f29805b.hashCode() + (Long.hashCode(this.f29804a) * 31)) * 31, 31, this.f29806c);
    }

    /* renamed from: i */
    public final String m19595i() {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put(f29792f, this.f29804a).put(f29793g, this.f29805b.m19598c()).put(f29794h, this.f29806c);
        List<c> list = this.f29807d;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m19585b((c) it.next()));
        }
        String jSONObject = put.put("instances", new JSONArray((Collection) arrayList)).toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }

    public String toString() {
        long j = this.f29804a;
        b bVar = this.f29805b;
        long j2 = this.f29806c;
        List<c> list = this.f29807d;
        StringBuilder sb = new StringBuilder("LoadGraceResult(graceDurationMs=");
        sb.append(j);
        sb.append(", graceOutcome=");
        sb.append(bVar);
        AbstractC0804Lz.m4607x(sb, ", heldDurationMs=", j2, ", instances=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: b */
    private final JSONObject m19585b(c cVar) {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("id", cVar.m19611k()).put("adNetwork", cVar.m19609i()).put(f29798l, cVar.m19615o()).put(f29799m, cVar.m19612l()).put("revenue", m19583a(cVar)).put("precision", cVar.m19613m()).put("status", cVar.m19616p().m19619c()).put(f29803q, cVar.m19610j() ? 1 : 0);
        AbstractC10379bz0.m10864p(put, "put(...)");
        return put;
    }

    /* renamed from: a */
    public final C3621Sb m19587a(long j, b bVar, long j2, List<c> list) {
        AbstractC10379bz0.m10865q(bVar, f29793g);
        AbstractC10379bz0.m10865q(list, "instances");
        return new C3621Sb(j, bVar, j2, list);
    }

    /* renamed from: a */
    public static /* synthetic */ C3621Sb m19584a(C3621Sb c3621Sb, long j, b bVar, long j2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c3621Sb.f29804a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            bVar = c3621Sb.f29805b;
        }
        b bVar2 = bVar;
        if ((i & 4) != 0) {
            j2 = c3621Sb.f29806c;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            list = c3621Sb.f29807d;
        }
        return c3621Sb.m19587a(j3, bVar2, j4, list);
    }

    /* renamed from: a */
    private final double m19583a(c cVar) {
        if (Math.abs(cVar.m19614n()) <= Double.MAX_VALUE) {
            return Double.parseDouble(String.format(Locale.ENGLISH, "%.3f", Arrays.copyOf(new Object[]{Double.valueOf(cVar.m19614n())}, 1)));
        }
        return -1.0d;
    }
}
