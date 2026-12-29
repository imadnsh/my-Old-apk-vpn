package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.DeferredAdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AdRepository;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AdRefresh$startRequestObserver$2", m28806f = "AdRefresh.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"", "it", "LTi2;", "<anonymous>", "(Ljava/lang/String;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdRefresh$startRequestObserver$2 extends P32 implements Function2 {
    int label;
    final /* synthetic */ AdRefresh this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRefresh$startRequestObserver$2(AdRefresh adRefresh, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adRefresh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$1$lambda$0(AdRefresh adRefresh, AdObject adObject, Throwable th) {
        Set set;
        set = adRefresh.refreshing;
        set.remove(adObject.getOpportunityId());
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AdRefresh$startRequestObserver$2(this.this$0, interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AdRepository adRepository;
        Set set;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        adRepository = this.this$0.adRepository;
        Collection<AdObject> values = adRepository.getAllAds().values();
        final AdRefresh adRefresh = this.this$0;
        for (final AdObject adObject : values) {
            if (adObject.getAdPlayer() instanceof DeferredAdPlayer) {
                set = adRefresh.refreshing;
                if (set.add(adObject.getOpportunityId())) {
                    AbstractC13263th0.m34687G(adObject.getAdScope(), null, null, new AdRefresh$startRequestObserver$2$1$1(adRefresh, adObject, null), 3).mo8849A(new Function1() { // from class: com.unity3d.ads.core.domain.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Ti2 invokeSuspend$lambda$1$lambda$0;
                            invokeSuspend$lambda$1$lambda$0 = AdRefresh$startRequestObserver$2.invokeSuspend$lambda$1$lambda$0(AdRefresh.this, adObject, (Throwable) obj2);
                            return invokeSuspend$lambda$1$lambda$0;
                        }
                    });
                }
            }
        }
        return Ti2.f14964a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, InterfaceC8489yF interfaceC8489yF) {
        return ((AdRefresh$startRequestObserver$2) create(str, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
