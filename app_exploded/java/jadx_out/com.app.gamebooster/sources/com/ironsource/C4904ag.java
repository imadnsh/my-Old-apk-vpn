package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC7997r0;
import p000.C0027AP;
import p000.C0756LG;
import p000.C11227h92;
import p000.EnumC1281TG;
import p000.ExecutorC0554IO;
import p000.InterfaceC0481HG;
import p000.InterfaceC0823MG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

/* renamed from: com.ironsource.ag */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4904ag {

    /* renamed from: a */
    public static final C4904ag f34521a = new C4904ag();

    /* renamed from: b */
    private static final Lazy f34522b = AbstractC13019s81.m34078U(new C11227h92(10));

    /* renamed from: c */
    private static final Lazy f34523c = AbstractC13019s81.m34078U(new C11227h92(11));

    /* renamed from: com.ironsource.ag$a */
    public static final class a extends AbstractC7997r0 implements InterfaceC0823MG {
        public a(C0756LG c0756lg) {
            super(c0756lg);
        }

        @Override // p000.InterfaceC0823MG
        public void handleException(InterfaceC0481HG interfaceC0481HG, Throwable th) {
            IronLog.INTERNAL.error("CoroutineExceptionHandler caught: " + th.getMessage());
        }
    }

    @InterfaceC6427dM(m28805c = "com.unity3d.mediation.internal.TempThreadManager$launchCoroutineTask$1", m28806f = "TempThreadManager.kt", m28807l = {}, m28808m = "invokeSuspend")
    /* renamed from: com.ironsource.ag$b */
    public static final class b extends P32 implements Function2 {

        /* renamed from: a */
        int f34524a;

        /* renamed from: b */
        final /* synthetic */ Runnable f34525b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.f34525b = runnable;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((b) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new b(this.f34525b, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.f34524a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            try {
                this.f34525b.run();
            } catch (Throwable th) {
                C3327C4.m17884d().m17887a(th);
                IronLog.INTERNAL.error("Exception in TempThreadManager coroutine: " + th.getMessage());
            }
            return Ti2.f14964a;
        }
    }

    private C4904ag() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final InterfaceC1218SG m21149a() {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        return AbstractC1676ZI.m8923b(ExecutorC0554IO.f6345b.plus(new a(C0756LG.f8560a)));
    }

    /* renamed from: b */
    private final InterfaceC1218SG m21151b() {
        return (InterfaceC1218SG) f34523c.getValue();
    }

    /* renamed from: c */
    private final C3391Fe m21152c() {
        return (C3391Fe) f34522b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final C3391Fe m21153d() {
        return new C3391Fe(16, null, 2, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public final void m21156b(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "action");
        if (m21150a(runnable)) {
            return;
        }
        m21152c().execute(runnable);
    }

    /* renamed from: a */
    private final boolean m21150a(Runnable runnable) {
        try {
            AbstractC13263th0.m34687G(m21151b(), null, null, new b(runnable, null), 3);
            return true;
        } catch (Throwable th) {
            try {
                C3751Zf.m20369a(th);
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
            }
            IronLog.INTERNAL.error("Failed to launch coroutine: " + th.getMessage());
            return false;
        }
    }
}
