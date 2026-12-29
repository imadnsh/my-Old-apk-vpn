package com.ironsource;

import com.ironsource.InterfaceC5107l7;
import com.ironsource.InterfaceC5214o7;
import com.ironsource.InterfaceC5465zg;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.u4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface InterfaceC5360u4 {

    /* renamed from: a */
    public static final c f37960a = c.f37967a;

    /* renamed from: com.ironsource.u4$a */
    public static final class a implements InterfaceC5360u4 {

        /* renamed from: b */
        private final InterfaceC5088k7 f37961b;

        /* renamed from: c */
        private final InterfaceC5465zg f37962c;

        /* renamed from: d */
        private final AtomicBoolean f37963d;

        /* renamed from: com.ironsource.u4$a$a, reason: collision with other inner class name */
        public static final class C8645a implements InterfaceC5465zg.a {

            /* renamed from: a */
            final /* synthetic */ d f37964a;

            /* renamed from: b */
            final /* synthetic */ a f37965b;

            public C8645a(d dVar, a aVar) {
                this.f37964a = dVar;
                this.f37965b = aVar;
            }

            @Override // com.ironsource.InterfaceC5465zg.a
            /* renamed from: a */
            public void mo19487a() {
                this.f37964a.mo5183a(new InterfaceC5214o7.a(new InterfaceC5107l7.a(this.f37965b.f37961b.mo22097b())));
                this.f37965b.f37963d.set(false);
            }
        }

        public a(InterfaceC5088k7 interfaceC5088k7, InterfaceC5465zg interfaceC5465zg) {
            AbstractC10379bz0.m10865q(interfaceC5088k7, "config");
            AbstractC10379bz0.m10865q(interfaceC5465zg, "timer");
            this.f37961b = interfaceC5088k7;
            this.f37962c = interfaceC5465zg;
            this.f37963d = new AtomicBoolean(false);
        }

        @Override // com.ironsource.InterfaceC5360u4
        /* renamed from: a */
        public synchronized void mo24341a(d dVar) {
            AbstractC10379bz0.m10865q(dVar, "callback");
            if (this.f37963d.compareAndSet(false, true)) {
                this.f37962c.mo24964a(new C8645a(dVar, this));
            }
        }

        @Override // com.ironsource.InterfaceC5360u4
        /* renamed from: a */
        public synchronized void mo24340a() {
            this.f37962c.cancel();
            this.f37963d.set(false);
        }
    }

    /* renamed from: com.ironsource.u4$b */
    public static final class b implements InterfaceC5360u4 {

        /* renamed from: b */
        public static final b f37966b = new b();

        private b() {
        }

        @Override // com.ironsource.InterfaceC5360u4
        /* renamed from: a */
        public void mo24340a() {
        }

        @Override // com.ironsource.InterfaceC5360u4
        /* renamed from: a */
        public void mo24341a(d dVar) {
            AbstractC10379bz0.m10865q(dVar, "callback");
        }
    }

    /* renamed from: com.ironsource.u4$d */
    public interface d {
        /* renamed from: a */
        void mo5183a(InterfaceC5214o7 interfaceC5214o7);
    }

    /* renamed from: a */
    static InterfaceC5360u4 m24339a(C5129m7 c5129m7) {
        return f37960a.m24345a(c5129m7);
    }

    /* renamed from: a */
    void mo24340a();

    /* renamed from: a */
    void mo24341a(d dVar);

    /* renamed from: com.ironsource.u4$c */
    public static final class c {

        /* renamed from: a */
        static final /* synthetic */ c f37967a = new c();

        private c() {
        }

        /* renamed from: a */
        public final InterfaceC5360u4 m24345a(C5129m7 c5129m7) {
            AbstractC10379bz0.m10865q(c5129m7, "featureFlag");
            if (!c5129m7.mo20242b()) {
                return b.f37966b;
            }
            C5069j7 c5069j7 = new C5069j7(c5129m7);
            InterfaceC5465zg.b bVar = new InterfaceC5465zg.b();
            bVar.m24968b(c5069j7.mo22096a());
            bVar.m24966a(c5069j7.mo22096a());
            return new a(c5069j7, new InterfaceC5465zg.d().mo24969a(bVar));
        }

        /* renamed from: a */
        public final InterfaceC5360u4 m24344a() {
            return b.f37966b;
        }
    }
}
