package com.ironsource;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.w3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5397w3 implements InterfaceC3312B7 {

    /* renamed from: com.ironsource.w3$a */
    public static final class a extends AbstractC5397w3 {

        /* renamed from: a */
        private final b f38121a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar) {
            super(null);
            AbstractC10379bz0.m10865q(bVar, "firstReason");
            this.f38121a = bVar;
        }

        /* renamed from: a */
        public final a m24548a(b bVar) {
            AbstractC10379bz0.m10865q(bVar, "firstReason");
            return new a(bVar);
        }

        /* renamed from: d */
        public final b m24549d() {
            return this.f38121a;
        }

        /* renamed from: e */
        public final b m24550e() {
            return this.f38121a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && AbstractC10379bz0.m10859k(this.f38121a, ((a) obj).f38121a);
        }

        public int hashCode() {
            return this.f38121a.hashCode();
        }

        public String toString() {
            return "First(firstReason=" + this.f38121a + ")";
        }

        /* renamed from: a */
        public static /* synthetic */ a m24547a(a aVar, b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                bVar = aVar.f38121a;
            }
            return aVar.m24548a(bVar);
        }
    }

    /* renamed from: com.ironsource.w3$b */
    public static abstract class b implements InterfaceC3312B7 {

        /* renamed from: com.ironsource.w3$b$a */
        public static final class a extends b {

            /* renamed from: a */
            public static final a f38122a = new a();

            private a() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$b$b, reason: collision with other inner class name */
        public static final class C8647b extends b {

            /* renamed from: a */
            public static final C8647b f38123a = new C8647b();

            private C8647b() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$b$c */
        public static final class c extends b {

            /* renamed from: a */
            public static final c f38124a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.ironsource.InterfaceC3312B7
        /* renamed from: a */
        public String mo17802a() {
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof C8647b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof c) {
                return "ResumeAutoRefresh";
            }
            throw new NoWhenBranchMatchedException();
        }

        private b() {
        }
    }

    /* renamed from: com.ironsource.w3$c */
    public static final class c extends AbstractC5397w3 {

        /* renamed from: a */
        private final long f38125a;

        /* renamed from: b */
        private final d f38126b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, d dVar) {
            super(null);
            AbstractC10379bz0.m10865q(dVar, "recurringReason");
            this.f38125a = j;
            this.f38126b = dVar;
        }

        /* renamed from: a */
        public final c m24552a(long j, d dVar) {
            AbstractC10379bz0.m10865q(dVar, "recurringReason");
            return new c(j, dVar);
        }

        /* renamed from: d */
        public final long m24553d() {
            return this.f38125a;
        }

        /* renamed from: e */
        public final d m24554e() {
            return this.f38126b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f38125a == cVar.f38125a && AbstractC10379bz0.m10859k(this.f38126b, cVar.f38126b);
        }

        /* renamed from: f */
        public final d m24555f() {
            return this.f38126b;
        }

        /* renamed from: g */
        public final long m24556g() {
            return this.f38125a;
        }

        public int hashCode() {
            return this.f38126b.hashCode() + (Long.hashCode(this.f38125a) * 31);
        }

        public String toString() {
            return "Recurring(reloadDuration=" + this.f38125a + ", recurringReason=" + this.f38126b + ")";
        }

        /* renamed from: a */
        public static /* synthetic */ c m24551a(c cVar, long j, d dVar, int i, Object obj) {
            if ((i & 1) != 0) {
                j = cVar.f38125a;
            }
            if ((i & 2) != 0) {
                dVar = cVar.f38126b;
            }
            return cVar.m24552a(j, dVar);
        }
    }

    /* renamed from: com.ironsource.w3$d */
    public static abstract class d implements InterfaceC3312B7 {

        /* renamed from: com.ironsource.w3$d$a */
        public static final class a extends d {

            /* renamed from: a */
            public static final a f38127a = new a();

            private a() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$b */
        public static final class b extends d {

            /* renamed from: a */
            public static final b f38128a = new b();

            private b() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$c */
        public static final class c extends d {

            /* renamed from: a */
            public static final c f38129a = new c();

            private c() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$d, reason: collision with other inner class name */
        public static final class C8648d extends d {

            /* renamed from: a */
            public static final C8648d f38130a = new C8648d();

            private C8648d() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$e */
        public static final class e extends d {

            /* renamed from: a */
            public static final e f38131a = new e();

            private e() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$f */
        public static final class f extends d {

            /* renamed from: a */
            private final long f38132a;

            public f(long j) {
                super(null);
                this.f38132a = j;
            }

            /* renamed from: a */
            public final f m24559a(long j) {
                return new f(j);
            }

            /* renamed from: c */
            public final long m24560c() {
                return this.f38132a;
            }

            /* renamed from: d */
            public final long m24561d() {
                return this.f38132a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof f) && this.f38132a == ((f) obj).f38132a;
            }

            public int hashCode() {
                return Long.hashCode(this.f38132a);
            }

            public String toString() {
                return AbstractC9327Mm1.m4806m(this.f38132a, "ResumeVisibility(notVisibleDuration=", ")");
            }

            /* renamed from: a */
            public static /* synthetic */ f m24558a(f fVar, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = fVar.f38132a;
                }
                return fVar.m24559a(j);
            }
        }

        /* renamed from: com.ironsource.w3$d$g */
        public static final class g extends d {

            /* renamed from: a */
            public static final g f38133a = new g();

            private g() {
                super(null);
            }
        }

        /* renamed from: com.ironsource.w3$d$h */
        public static final class h extends d {

            /* renamed from: a */
            public static final h f38134a = new h();

            private h() {
                super(null);
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.ironsource.InterfaceC3312B7
        /* renamed from: a */
        public String mo17802a() {
            if (this instanceof f) {
                return "ResumeVisibility";
            }
            if (this instanceof a) {
                return "PublisherLoadFail";
            }
            if (this instanceof b) {
                return "PublisherLoadSuccess";
            }
            if (this instanceof e) {
                return "ResumeAutoRefresh";
            }
            if (this instanceof c) {
                return "ReloadFailAfterTimer";
            }
            if (this instanceof C8648d) {
                return "ReloadSuccessAfterTimer";
            }
            if (this instanceof g) {
                return "TimerAfterReloadFail";
            }
            if (this instanceof h) {
                return "TimerAfterReloadSuccess";
            }
            throw new NoWhenBranchMatchedException();
        }

        /* renamed from: b */
        public final long m24557b() {
            if (this instanceof f) {
                return ((f) this).m24561d();
            }
            return 0L;
        }

        private d() {
        }
    }

    public /* synthetic */ AbstractC5397w3(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // com.ironsource.InterfaceC3312B7
    /* renamed from: a */
    public String mo17802a() {
        if (this instanceof a) {
            return ((a) this).m24550e().mo17802a();
        }
        if (this instanceof c) {
            return ((c) this).m24555f().mo17802a();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: b */
    public final long m24545b() {
        if (this instanceof a) {
            return 0L;
        }
        if (this instanceof c) {
            return ((c) this).m24555f().m24557b();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: c */
    public final long m24546c() {
        if (this instanceof a) {
            return 0L;
        }
        if (this instanceof c) {
            return ((c) this).m24556g();
        }
        throw new NoWhenBranchMatchedException();
    }

    private AbstractC5397w3() {
    }
}
