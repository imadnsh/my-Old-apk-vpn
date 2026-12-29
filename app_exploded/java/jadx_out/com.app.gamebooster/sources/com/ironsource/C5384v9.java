package com.ironsource;

import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.v9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5384v9 {

    /* renamed from: a */
    private final long f38092a;

    /* renamed from: b */
    private final a f38093b;

    /* renamed from: c */
    private final long f38094c;

    /* renamed from: com.ironsource.v9$a */
    public static final class a {

        /* renamed from: a */
        private final long f38095a;

        /* renamed from: b */
        private final long f38096b;

        /* renamed from: c */
        private final long f38097c;

        public a(long j, long j2, long j3) {
            this.f38095a = j;
            this.f38096b = j2;
            this.f38097c = j3;
        }

        /* renamed from: a */
        public final long m24518a() {
            return this.f38095a;
        }

        /* renamed from: b */
        public final long m24520b() {
            return this.f38096b;
        }

        /* renamed from: c */
        public final long m24521c() {
            return this.f38097c;
        }

        /* renamed from: d */
        public final long m24522d() {
            return this.f38095a;
        }

        /* renamed from: e */
        public final long m24523e() {
            return this.f38096b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f38095a == aVar.f38095a && this.f38096b == aVar.f38096b && this.f38097c == aVar.f38097c;
        }

        /* renamed from: f */
        public final long m24524f() {
            return this.f38097c;
        }

        public int hashCode() {
            return Long.hashCode(this.f38097c) + AbstractC9327Mm1.m4799f(Long.hashCode(this.f38095a) * 31, 31, this.f38096b);
        }

        public String toString() {
            long j = this.f38095a;
            long j2 = this.f38096b;
            long j3 = this.f38097c;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(j, "Memory(javaHeapKb=", ", nativeHeapKb=");
            m4815v.append(j2);
            m4815v.append(", sharedOtherKb=");
            m4815v.append(j3);
            m4815v.append(")");
            return m4815v.toString();
        }

        /* renamed from: a */
        public final a m24519a(long j, long j2, long j3) {
            return new a(j, j2, j3);
        }

        /* renamed from: a */
        public static /* synthetic */ a m24517a(a aVar, long j, long j2, long j3, int i, Object obj) {
            if ((i & 1) != 0) {
                j = aVar.f38095a;
            }
            long j4 = j;
            if ((i & 2) != 0) {
                j2 = aVar.f38096b;
            }
            long j5 = j2;
            if ((i & 4) != 0) {
                j3 = aVar.f38097c;
            }
            return aVar.m24519a(j4, j5, j3);
        }
    }

    public C5384v9(long j, a aVar, long j2) {
        AbstractC10379bz0.m10865q(aVar, "memory");
        this.f38092a = j;
        this.f38093b = aVar;
        this.f38094c = j2;
    }

    /* renamed from: a */
    public final long m24510a() {
        return this.f38092a;
    }

    /* renamed from: b */
    public final a m24512b() {
        return this.f38093b;
    }

    /* renamed from: c */
    public final long m24513c() {
        return this.f38094c;
    }

    /* renamed from: d */
    public final long m24514d() {
        return this.f38094c;
    }

    /* renamed from: e */
    public final a m24515e() {
        return this.f38093b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5384v9)) {
            return false;
        }
        C5384v9 c5384v9 = (C5384v9) obj;
        return this.f38092a == c5384v9.f38092a && AbstractC10379bz0.m10859k(this.f38093b, c5384v9.f38093b) && this.f38094c == c5384v9.f38094c;
    }

    /* renamed from: f */
    public final long m24516f() {
        return this.f38092a;
    }

    public int hashCode() {
        return Long.hashCode(this.f38094c) + ((this.f38093b.hashCode() + (Long.hashCode(this.f38092a) * 31)) * 31);
    }

    public String toString() {
        return "InitParsingMetrics(parsingDurationMs=" + this.f38092a + ", memory=" + this.f38093b + ", initResponseJsonSizeKb=" + this.f38094c + ")";
    }

    /* renamed from: a */
    public final C5384v9 m24511a(long j, a aVar, long j2) {
        AbstractC10379bz0.m10865q(aVar, "memory");
        return new C5384v9(j, aVar, j2);
    }

    /* renamed from: a */
    public static /* synthetic */ C5384v9 m24509a(C5384v9 c5384v9, long j, a aVar, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = c5384v9.f38092a;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            aVar = c5384v9.f38093b;
        }
        a aVar2 = aVar;
        if ((i & 4) != 0) {
            j2 = c5384v9.f38094c;
        }
        return c5384v9.m24511a(j3, aVar2, j2);
    }
}
