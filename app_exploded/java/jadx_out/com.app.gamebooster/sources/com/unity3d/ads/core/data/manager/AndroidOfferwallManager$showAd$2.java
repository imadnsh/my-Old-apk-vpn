package com.unity3d.ads.core.data.manager;

import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.manager.AndroidOfferwallManager$showAd$2", m28806f = "AndroidOfferwallManager.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.SDK_INIT_API_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "Lcom/unity3d/ads/core/domain/offerwall/OfferwallEventData;", "it", "", "<anonymous>", "(LA90;Lcom/unity3d/ads/core/domain/offerwall/OfferwallEventData;)Z"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidOfferwallManager$showAd$2 extends P32 implements InterfaceC9040He0 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public AndroidOfferwallManager$showAd$2(InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, OfferwallEventData offerwallEventData, InterfaceC8489yF interfaceC8489yF) {
        AndroidOfferwallManager$showAd$2 androidOfferwallManager$showAd$2 = new AndroidOfferwallManager$showAd$2(interfaceC8489yF);
        androidOfferwallManager$showAd$2.L$0 = a90;
        androidOfferwallManager$showAd$2.L$1 = offerwallEventData;
        return androidOfferwallManager$showAd$2.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        OfferwallEventData offerwallEventData;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            OfferwallEventData offerwallEventData2 = (OfferwallEventData) this.L$1;
            this.L$0 = offerwallEventData2;
            this.label = 1;
            if (a90.emit(offerwallEventData2, this) == enumC1281TG) {
                return enumC1281TG;
            }
            offerwallEventData = offerwallEventData2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            offerwallEventData = (OfferwallEventData) this.L$0;
            AbstractC13426uh0.m34954S(obj);
        }
        return Boolean.valueOf(!AbstractC7626li.m32285d0(new OfferwallEvent[]{OfferwallEvent.ON_CONTENT_DISMISS, OfferwallEvent.SHOW_FAILED}, offerwallEventData.getOfferwallEvent()));
    }
}
