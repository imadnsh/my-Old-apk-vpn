package com.ironsource.environment.thread;

import com.ironsource.C3327C4;
import com.ironsource.C3751Zf;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.ironsource.environment.thread.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractRunnableC4983a implements Runnable {

    /* renamed from: a */
    public static final a f35023a = new a(null);

    /* renamed from: com.ironsource.environment.thread.a$a */
    public static final class a {

        /* renamed from: com.ironsource.environment.thread.a$a$a, reason: collision with other inner class name */
        public static final class C8630a extends AbstractRunnableC4983a {

            /* renamed from: b */
            final /* synthetic */ InterfaceC13254te0 f35024b;

            public C8630a(InterfaceC13254te0 interfaceC13254te0) {
                this.f35024b = interfaceC13254te0;
            }

            @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
            /* renamed from: a */
            public void mo20287a() {
                this.f35024b.invoke();
            }
        }

        /* renamed from: com.ironsource.environment.thread.a$a$b */
        public /* synthetic */ class b extends C10319bf0 implements InterfaceC13254te0 {
            public b(Object obj) {
                super(0, 0, Runnable.class, obj, "run", "run()V");
            }

            /* renamed from: a */
            public final void m21697a() {
                ((Runnable) this.receiver).run();
            }

            @Override // p000.InterfaceC13254te0
            public /* bridge */ /* synthetic */ Object invoke() {
                m21697a();
                return Ti2.f14964a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractRunnableC4983a m21696a(InterfaceC13254te0 interfaceC13254te0) {
            AbstractC10379bz0.m10865q(interfaceC13254te0, "block");
            return new C8630a(interfaceC13254te0);
        }

        private a() {
        }

        /* renamed from: a */
        public final AbstractRunnableC4983a m21695a(Runnable runnable) {
            AbstractC10379bz0.m10865q(runnable, "runnable");
            AbstractRunnableC4983a abstractRunnableC4983a = runnable instanceof AbstractRunnableC4983a ? (AbstractRunnableC4983a) runnable : null;
            return abstractRunnableC4983a == null ? AbstractRunnableC4983a.f35023a.m21696a(new b(runnable)) : abstractRunnableC4983a;
        }
    }

    /* renamed from: a */
    public abstract void mo20287a() throws Exception;

    /* renamed from: a */
    public void mo20288a(Throwable th) {
        AbstractC10379bz0.m10865q(th, "t");
        C3751Zf.m20369a(th);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo20287a();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            try {
                mo20288a(th);
            } catch (Throwable th2) {
                C3327C4.m17884d().m17887a(th2);
            }
        }
    }
}
