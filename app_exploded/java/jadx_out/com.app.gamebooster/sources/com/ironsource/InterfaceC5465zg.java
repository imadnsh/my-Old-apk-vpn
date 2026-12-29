package com.ironsource;

import com.ironsource.C3321Bg;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.zg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public interface InterfaceC5465zg {

    /* renamed from: com.ironsource.zg$a */
    public interface a {
        /* renamed from: a */
        void mo19487a();
    }

    /* renamed from: com.ironsource.zg$b */
    public static final class b {

        /* renamed from: a */
        private long f38417a;

        /* renamed from: b */
        private long f38418b;

        /* renamed from: a */
        public final long m24965a() {
            return this.f38418b;
        }

        /* renamed from: b */
        public final long m24967b() {
            return this.f38417a;
        }

        /* renamed from: a */
        public final void m24966a(long j) {
            this.f38418b = j;
        }

        /* renamed from: b */
        public final void m24968b(long j) {
            this.f38417a = j;
        }
    }

    /* renamed from: com.ironsource.zg$c */
    public interface c {
        /* renamed from: a */
        InterfaceC5465zg mo24969a(b bVar);
    }

    /* renamed from: com.ironsource.zg$d */
    public static final class d implements c {
        @Override // com.ironsource.InterfaceC5465zg.c
        /* renamed from: a */
        public InterfaceC5465zg mo24969a(b bVar) {
            AbstractC10379bz0.m10865q(bVar, "timerConfig");
            return new e(new C3321Bg(bVar.m24967b()));
        }
    }

    /* renamed from: com.ironsource.zg$e */
    public static final class e implements InterfaceC5465zg {

        /* renamed from: a */
        private final C3321Bg f38419a;

        /* renamed from: com.ironsource.zg$e$a */
        public static final class a implements C3321Bg.a {

            /* renamed from: a */
            final /* synthetic */ a f38420a;

            public a(a aVar) {
                this.f38420a = aVar;
            }

            @Override // com.ironsource.C3321Bg.a
            /* renamed from: a */
            public void mo17866a() {
                this.f38420a.mo19487a();
            }
        }

        public e(C3321Bg c3321Bg) {
            AbstractC10379bz0.m10865q(c3321Bg, "timer");
            this.f38419a = c3321Bg;
        }

        @Override // com.ironsource.InterfaceC5465zg
        /* renamed from: a */
        public void mo24964a(a aVar) {
            AbstractC10379bz0.m10865q(aVar, "callback");
            this.f38419a.m17863a((C3321Bg.a) new a(aVar));
        }

        @Override // com.ironsource.InterfaceC5465zg
        public void cancel() {
            this.f38419a.m17865e();
        }
    }

    /* renamed from: a */
    void mo24964a(a aVar);

    void cancel();
}
