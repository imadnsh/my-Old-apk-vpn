package com.adapty.internal;

import com.adapty.internal.domain.UserAcquisitionInteractor;
import com.adapty.internal.utils.Logger;
import com.adapty.utils.AdaptyLogLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0804Lz;
import p000.AbstractC13426uh0;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$handleNewSession$1", m28806f = "AdaptyInternal.kt", m28807l = {717}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyInternal$handleNewSession$1 extends P32 implements Function2 {
    int label;
    final /* synthetic */ AdaptyInternal this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.AdaptyInternal$handleNewSession$1$1", m28806f = "AdaptyInternal.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "e", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.AdaptyInternal$handleNewSession$1$1 */
    public static final class C20571 extends P32 implements InterfaceC9040He0 {
        /* synthetic */ Object L$0;
        int label;

        public C20571(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C20571 c20571 = new C20571(interfaceC8489yF);
            c20571.L$0 = th;
            return c20571.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            Throwable th = (Throwable) this.L$0;
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "";
                }
                AbstractC0804Lz.m4603t(adaptyLogLevel, localizedMessage, logger.getLogExecutor());
            }
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyInternal$handleNewSession$1(AdaptyInternal adaptyInternal, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adaptyInternal;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdaptyInternal$handleNewSession$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyInternal$handleNewSession$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        UserAcquisitionInteractor userAcquisitionInteractor;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            userAcquisitionInteractor = this.this$0.userAcquisitionInteractor;
            J90 j90 = new J90(userAcquisitionInteractor.handleNewSession(), new C20571(null));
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
