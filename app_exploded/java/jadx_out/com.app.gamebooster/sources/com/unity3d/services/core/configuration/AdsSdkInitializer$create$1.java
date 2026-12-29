package com.unity3d.services.core.configuration;

import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.services.core.p020di.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.services.core.configuration.AdsSdkInitializer$create$1", m28806f = "AdsSdkInitializer.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdsSdkInitializer$create$1 extends P32 implements Function2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsSdkInitializer$create$1(Context context, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$context = context;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AdsSdkInitializer$create$1 adsSdkInitializer$create$1 = new AdsSdkInitializer$create$1(this.$context, interfaceC8489yF);
        adsSdkInitializer$create$1.L$0 = obj;
        return adsSdkInitializer$create$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdsSdkInitializer$create$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        try {
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        ((OrientationRepository) ServiceProvider.INSTANCE.getRegistry().getService("", IF1.f6249a.mo3768b(OrientationRepository.class))).invoke();
        try {
            AbstractC10379bz0.m10862n(CronetProviderInstaller.installProvider(this.$context));
        } catch (Throwable unused) {
        }
        return Ti2.f14964a;
    }
}
