package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0138C5;
import p000.AbstractC0535I5;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C6408d5;
import p000.C8364wN;
import p000.EnumC1281TG;
import p000.EnumC9105Ij1;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.Ww2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2", m28806f = "AndroidOpenMeasurementRepository.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/OMResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidOpenMeasurementRepository$impressionOccurred$2 extends P32 implements Function2 {
    final /* synthetic */ AbstractC8264us $opportunityId;
    final /* synthetic */ boolean $signalLoaded;
    int label;
    final /* synthetic */ AndroidOpenMeasurementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidOpenMeasurementRepository$impressionOccurred$2(AndroidOpenMeasurementRepository androidOpenMeasurementRepository, AbstractC8264us abstractC8264us, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidOpenMeasurementRepository;
        this.$opportunityId = abstractC8264us;
        this.$signalLoaded = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidOpenMeasurementRepository$impressionOccurred$2(this.this$0, this.$opportunityId, this.$signalLoaded, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidOpenMeasurementRepository$impressionOccurred$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC0138C5 session;
        OmidManager omidManager;
        C8364wN c8364wN = C8364wN.f59691n;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        session = this.this$0.getSession(this.$opportunityId);
        if (session == null) {
            return new OMResult.Failure("om_session_not_found", null, 2, null);
        }
        omidManager = this.this$0.omidManager;
        C6408d5 createAdEvents = omidManager.createAdEvents(session);
        boolean z = this.$signalLoaded;
        EnumC9105Ij1 enumC9105Ij1 = EnumC9105Ij1.NATIVE;
        if (z) {
            Ww2 ww2 = createAdEvents.f43064a;
            if (!ww2.f17309f) {
                throw new IllegalStateException("AdSession is not started");
            }
            if (ww2.f17310g) {
                throw new IllegalStateException("AdSession is finished");
            }
            if (enumC9105Ij1 != ww2.f17305b.f3128a) {
                throw new IllegalStateException("Impression event is not expected from the Native AdSession");
            }
            if (ww2.f17313j) {
                throw new IllegalStateException("Loaded event can only be sent once");
            }
            AbstractC0535I5 abstractC0535I5 = ww2.f17308e;
            c8364wN.m35383j(abstractC0535I5.m3422h(), "publishLoadedEvent", null, (String) abstractC0535I5.f6181b);
            ww2.f17313j = true;
        }
        Ww2 ww22 = createAdEvents.f43064a;
        boolean z2 = ww22.f17310g;
        if (z2) {
            throw new IllegalStateException("AdSession is finished");
        }
        if (enumC9105Ij1 != ww22.f17305b.f3128a) {
            throw new IllegalStateException("Impression event is not expected from the Native AdSession");
        }
        if (!ww22.f17309f || z2) {
            try {
                ww22.mo1004b();
            } catch (Exception unused) {
            }
        }
        if (ww22.f17309f && !ww22.f17310g) {
            if (ww22.f17312i) {
                throw new IllegalStateException("Impression event can only be sent once");
            }
            AbstractC0535I5 abstractC0535I52 = ww22.f17308e;
            c8364wN.m35383j(abstractC0535I52.m3422h(), "publishImpressionEvent", (String) abstractC0535I52.f6181b);
            ww22.f17312i = true;
        }
        return OMResult.Success.INSTANCE;
    }
}
