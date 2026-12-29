package com.unity3d.services;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC0804Lz;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC8264us;
import p000.C8765Cb2;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P11;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.services.UnityAdsSDK$initialize$1$newInitializationJob$1", m28806f = "UnityAdsSDK.kt", m28807l = {128}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class UnityAdsSDK$initialize$1$newInitializationJob$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC1218SG $initScope;
    final /* synthetic */ Lazy $initializeBoldSDK$delegate;
    final /* synthetic */ long $publicApiEntry;
    final /* synthetic */ Lazy $sendDiagnosticEvent$delegate;
    final /* synthetic */ String $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$initialize$1$newInitializationJob$1(String str, long j, InterfaceC1218SG interfaceC1218SG, Lazy lazy, Lazy lazy2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$source = str;
        this.$publicApiEntry = j;
        this.$initScope = interfaceC1218SG;
        this.$sendDiagnosticEvent$delegate = lazy;
        this.$initializeBoldSDK$delegate = lazy2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new UnityAdsSDK$initialize$1$newInitializationJob$1(this.$source, this.$publicApiEntry, this.$initScope, this.$sendDiagnosticEvent$delegate, this.$initializeBoldSDK$delegate, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((UnityAdsSDK$initialize$1$newInitializationJob$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        SendDiagnosticEvent initialize$lambda$7$lambda$6;
        InitializeBoldSDK initialize$lambda$7$lambda$5;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            initialize$lambda$7$lambda$6 = UnityAdsSDK.initialize$lambda$7$lambda$6(this.$sendDiagnosticEvent$delegate);
            long m5486a = P11.m5486a();
            initialize$lambda$7$lambda$5 = UnityAdsSDK.initialize$lambda$7$lambda$5(this.$initializeBoldSDK$delegate);
            SendDiagnosticEvent.DefaultImpls.invoke$default(initialize$lambda$7$lambda$6, "native_init_di_resolution_time", new Double(AbstractC0804Lz.m4585b(m5486a)), (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.WONT, (Object) null);
            String str = this.$source;
            C8765Cb2 c8765Cb2 = new C8765Cb2(this.$publicApiEntry);
            this.label = 1;
            if (initialize$lambda$7$lambda$5.invoke(str, c8765Cb2, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        AbstractC1676ZI.m8932k(this.$initScope, null);
        return Ti2.f14964a;
    }
}
