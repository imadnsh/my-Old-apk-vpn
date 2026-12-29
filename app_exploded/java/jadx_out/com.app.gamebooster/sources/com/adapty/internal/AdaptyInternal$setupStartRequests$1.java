package com.adapty.internal;

import com.adapty.internal.AdaptyInternal$setupStartRequests$1;
import com.adapty.internal.domain.ProfileInteractor;
import com.adapty.internal.domain.PurchasesInteractor;
import com.adapty.internal.utils.LifecycleAwareRequestRunner;
import com.adapty.internal.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10794ea0;
import p000.AbstractC13426uh0;
import p000.AbstractC9327Mm1;
import p000.C0125Bv;
import p000.C12505p00;
import p000.C8467xv;
import p000.C90;
import p000.EnumC1281TG;
import p000.EnumC6392cr;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.O90;
import p000.P32;
import p000.Ti2;
import p000.Uv2;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1", m28806f = "AdaptyInternal.kt", m28807l = {656}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$setupStartRequests$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1$1", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lkotlin/Pair;", "", "<name for destructuring parameter 0>", "LTi2;", "<anonymous>", "(Lkotlin/Pair;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$setupStartRequests$1$1 */
    public static final class C20691 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AdaptyInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20691(AdaptyInternal adaptyInternal, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = adaptyInternal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AdaptyInternal adaptyInternal) {
            LifecycleAwareRequestRunner lifecycleAwareRequestRunner;
            lifecycleAwareRequestRunner = adaptyInternal.lifecycleAwareRequestRunner;
            lifecycleAwareRequestRunner.restart();
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C20691 c20691 = new C20691(this.this$0, interfaceC8489yF);
            c20691.L$0 = obj;
            return c20691;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            if (((Boolean) ((Pair) this.L$0).f51157a).booleanValue()) {
                final AdaptyInternal adaptyInternal = this.this$0;
                UtilsKt.runOnMain(new Runnable() { // from class: com.adapty.internal.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        AdaptyInternal$setupStartRequests$1.C20691.invokeSuspend$lambda$0(AdaptyInternal.this);
                    }
                });
            }
            return Ti2.f14964a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<Boolean, Boolean> pair, InterfaceC8489yF interfaceC8489yF) {
            return ((C20691) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1$2", m28806f = "AdaptyInternal.kt", m28807l = {645}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"Lkotlin/Pair;", "", "<name for destructuring parameter 0>", "Ly90;", "", "<anonymous>", "(Lkotlin/Pair;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$setupStartRequests$1$2 */
    public static final class C20702 extends P32 implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AdaptyInternal this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1$2$1", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "it", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.AdaptyInternal$setupStartRequests$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements InterfaceC9040He0 {
            int label;

            public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass1(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return Ti2.f14964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C20702(AdaptyInternal adaptyInternal, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = adaptyInternal;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C20702 c20702 = new C20702(this.this$0, interfaceC8489yF);
            c20702.L$0 = obj;
            return c20702;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            ProfileInteractor profileInteractor;
            List m7487V;
            PurchasesInteractor purchasesInteractor;
            List list;
            List list2;
            AdaptyInternal adaptyInternal;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Pair pair = (Pair) this.L$0;
                boolean booleanValue = ((Boolean) pair.f51157a).booleanValue();
                boolean booleanValue2 = ((Boolean) pair.f51158b).booleanValue();
                profileInteractor = this.this$0.profileInteractor;
                m7487V = Uv2.m7487V(new J90(profileInteractor.syncMetaOnStart(), new AnonymousClass1(null)));
                AdaptyInternal adaptyInternal2 = this.this$0;
                if (booleanValue || booleanValue2) {
                    purchasesInteractor = adaptyInternal2.purchasesInteractor;
                    this.L$0 = m7487V;
                    this.L$1 = adaptyInternal2;
                    this.L$2 = m7487V;
                    this.label = 1;
                    obj = purchasesInteractor.syncPurchasesOnStart(this);
                    if (obj == enumC1281TG) {
                        return enumC1281TG;
                    }
                    list = m7487V;
                    list2 = list;
                    adaptyInternal = adaptyInternal2;
                }
                int i2 = AbstractC10794ea0.f44237a;
                return new C8467xv(m7487V, C12505p00.f54523a, -2, EnumC6392cr.f42842a);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$2;
            adaptyInternal = (AdaptyInternal) this.L$1;
            List list3 = (List) this.L$0;
            AbstractC13426uh0.m34954S(obj);
            list2 = list3;
            list.add(new J90((InterfaceC13999y90) obj, new AdaptyInternal$setupStartRequests$1$2$2$1(adaptyInternal, null)));
            m7487V = list2;
            int i22 = AbstractC10794ea0.f44237a;
            return new C8467xv(m7487V, C12505p00.f54523a, -2, EnumC6392cr.f42842a);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<Boolean, Boolean> pair, InterfaceC8489yF interfaceC8489yF) {
            return ((C20702) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$setupStartRequests$1$3", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$setupStartRequests$1$3 */
    public static final class C20723 extends P32 implements InterfaceC9040He0 {
        int label;

        public C20723(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C20723(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$setupStartRequests$1(AdaptyInternal adaptyInternal, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$setupStartRequests$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$setupStartRequests$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ProfileInteractor profileInteractor;
        InterfaceC13999y90 c0125Bv;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            profileInteractor = this.this$0.profileInteractor;
            W90 w90 = new W90(profileInteractor.subscribeOnEventsForStartRequests(), new C20691(this.this$0, null), 2);
            C20702 c20702 = new C20702(this.this$0, null);
            int i2 = AbstractC10794ea0.f44237a;
            W90 w902 = new W90(w90, c20702, 1);
            if (i2 <= 0) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "Expected positive concurrency level, but had ").toString());
            }
            if (i2 == 1) {
                c0125Bv = new O90(w902, 2);
            } else {
                c0125Bv = new C0125Bv(w902, i2, C12505p00.f54523a, -2, EnumC6392cr.f42842a);
            }
            J90 j90 = new J90(c0125Bv, new C20723(null));
            this.label = 1;
            if (C90.m1105r(j90, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
