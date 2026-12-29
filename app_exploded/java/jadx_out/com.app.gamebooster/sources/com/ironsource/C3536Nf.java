package com.ironsource;

import com.ironsource.InterfaceC3384F7;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC9327Mm1;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.ironsource.Nf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3536Nf implements InterfaceC3384F7, InterfaceC3384F7.a {

    /* renamed from: a */
    private final InterfaceC3363E4 f29039a;

    /* renamed from: b */
    private final InterfaceC5014g9 f29040b;

    /* renamed from: c */
    private final Map<String, C3482Kf> f29041c;

    /* renamed from: com.ironsource.Nf$a */
    public static final class a {

        /* renamed from: a */
        private int f29042a;

        /* renamed from: b */
        private long f29043b;

        /* renamed from: c */
        private Long f29044c;

        public a(int i, long j, Long l) {
            this.f29042a = i;
            this.f29043b = j;
            this.f29044c = l;
        }

        /* renamed from: a */
        public final int m19194a() {
            return this.f29042a;
        }

        /* renamed from: b */
        public final long m19199b() {
            return this.f29043b;
        }

        /* renamed from: c */
        public final Long m19200c() {
            return this.f29044c;
        }

        /* renamed from: d */
        public final int m19201d() {
            return this.f29042a;
        }

        /* renamed from: e */
        public final long m19202e() {
            return this.f29043b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f29042a == aVar.f29042a && this.f29043b == aVar.f29043b && AbstractC10379bz0.m10859k(this.f29044c, aVar.f29044c);
        }

        /* renamed from: f */
        public final Long m19203f() {
            return this.f29044c;
        }

        public int hashCode() {
            int m4799f = AbstractC9327Mm1.m4799f(Integer.hashCode(this.f29042a) * 31, 31, this.f29043b);
            Long l = this.f29044c;
            return m4799f + (l == null ? 0 : l.hashCode());
        }

        public String toString() {
            return "ShowCountCappingInfo(currentNumberOfShows=" + this.f29042a + ", currentTime=" + this.f29043b + ", currentTimeThreshold=" + this.f29044c + ")";
        }

        /* renamed from: a */
        public final a m19195a(int i, long j, Long l) {
            return new a(i, j, l);
        }

        /* renamed from: a */
        public static /* synthetic */ a m19193a(a aVar, int i, long j, Long l, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = aVar.f29042a;
            }
            if ((i2 & 2) != 0) {
                j = aVar.f29043b;
            }
            if ((i2 & 4) != 0) {
                l = aVar.f29044c;
            }
            return aVar.m19195a(i, j, l);
        }

        /* renamed from: a */
        public final void m19196a(int i) {
            this.f29042a = i;
        }

        /* renamed from: a */
        public final void m19197a(long j) {
            this.f29043b = j;
        }

        /* renamed from: a */
        public final void m19198a(Long l) {
            this.f29044c = l;
        }
    }

    public C3536Nf(InterfaceC3363E4 interfaceC3363E4, InterfaceC5014g9 interfaceC5014g9) {
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(interfaceC5014g9, "serviceDataRepository");
        this.f29039a = interfaceC3363E4;
        this.f29040b = interfaceC5014g9;
        this.f29041c = new LinkedHashMap();
    }

    /* renamed from: c */
    private final a m19191c(String str) {
        return new a(this.f29040b.mo18971a(str), this.f29039a.mo18200a(), this.f29040b.mo18974b(str));
    }

    /* renamed from: a */
    public final Map<String, C3482Kf> m19192a() {
        return this.f29041c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r4 >= (r2 != null ? r2.longValue() : 0)) goto L13;
     */
    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo18345b(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "identifier"
            p000.AbstractC10379bz0.m10865q(r9, r0)
            java.util.Map<java.lang.String, com.ironsource.Kf> r0 = r8.f29041c
            java.lang.Object r0 = r0.get(r9)
            com.ironsource.Kf r0 = (com.ironsource.C3482Kf) r0
            if (r0 != 0) goto L10
            return
        L10:
            com.ironsource.Nf$a r1 = r8.m19191c(r9)
            int r2 = r1.m19201d()
            r3 = 1
            if (r2 == 0) goto L30
            long r4 = r1.m19202e()
            java.lang.Long r2 = r1.m19203f()
            if (r2 == 0) goto L2a
            long r6 = r2.longValue()
            goto L2c
        L2a:
            r6 = 0
        L2c:
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L47
        L30:
            long r4 = r1.m19202e()
            com.ironsource.W3 r0 = r0.m18896b()
            r2 = 0
            long r6 = com.ironsource.EnumC3685W3.m20029a(r0, r2, r3, r2)
            long r6 = r6 + r4
            com.ironsource.g9 r0 = r8.f29040b
            r0.mo18973a(r6, r9)
            r0 = 0
            r1.m19196a(r0)
        L47:
            int r0 = r1.m19201d()
            int r0 = r0 + r3
            r1.m19196a(r0)
            com.ironsource.g9 r0 = r8.f29040b
            int r1 = r1.m19201d()
            r0.mo18972a(r1, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3536Nf.mo18345b(java.lang.String):void");
    }

    @Override // com.ironsource.InterfaceC3384F7
    /* renamed from: a */
    public C3667V3 mo18343a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        C3482Kf c3482Kf = this.f29041c.get(str);
        return c3482Kf == null ? new C3667V3(false, null, 2, null) : m19190a(c3482Kf, str) ? new C3667V3(true, EnumC3703X3.f30170b) : new C3667V3(false, null, 2, null);
    }

    /* renamed from: a */
    private final boolean m19190a(C3482Kf c3482Kf, String str) {
        a m19191c = m19191c(str);
        Long m19203f = m19191c.m19203f();
        if (m19203f != null) {
            long longValue = m19203f.longValue();
            if (m19191c.m19201d() >= c3482Kf.m18895a() && this.f29039a.mo18200a() < longValue) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: a */
    public Object mo18344a(String str, EnumC3703X3 enumC3703X3, InterfaceC3348D7 interfaceC3348D7) {
        AbstractC10379bz0.m10865q(str, "identifier");
        AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
        AbstractC10379bz0.m10865q(interfaceC3348D7, "cappingConfig");
        Object mo18111c = interfaceC3348D7.mo18111c();
        boolean z = mo18111c instanceof C11411iI1;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            Throwable m31478a = C11574jI1.m31478a(mo18111c);
            if (m31478a != null) {
                return AbstractC13426uh0.m34972o(m31478a);
            }
        } else {
            C3482Kf c3482Kf = (C3482Kf) mo18111c;
            if (c3482Kf != null) {
                this.f29041c.put(str, c3482Kf);
                return ti2;
            }
        }
        return ti2;
    }
}
