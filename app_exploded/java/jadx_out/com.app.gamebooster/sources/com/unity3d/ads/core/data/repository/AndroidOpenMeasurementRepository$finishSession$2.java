package com.unity3d.ads.core.data.repository;

import android.os.Handler;
import com.unity3d.ads.core.data.model.OMResult;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0138C5;
import p000.AbstractC0535I5;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.By2;
import p000.C11680jx2;
import p000.C8364wN;
import p000.C8389wm;
import p000.Ee2;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.K82;
import p000.P32;
import p000.Ti2;
import p000.Vx2;
import p000.Ww2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2", m28806f = "AndroidOpenMeasurementRepository.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/ads/core/data/model/OMResult;", "<anonymous>", "(LSG;)Lcom/unity3d/ads/core/data/model/OMResult;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidOpenMeasurementRepository$finishSession$2 extends P32 implements Function2 {
    final /* synthetic */ AbstractC8264us $opportunityId;
    int label;
    final /* synthetic */ AndroidOpenMeasurementRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidOpenMeasurementRepository$finishSession$2(AndroidOpenMeasurementRepository androidOpenMeasurementRepository, AbstractC8264us abstractC8264us, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidOpenMeasurementRepository;
        this.$opportunityId = abstractC8264us;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidOpenMeasurementRepository$finishSession$2(this.this$0, this.$opportunityId, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidOpenMeasurementRepository$finishSession$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        AbstractC0138C5 session;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        if (!this.this$0.isOMActive()) {
            return new OMResult.Failure("om_not_active", null, 2, null);
        }
        session = this.this$0.getSession(this.$opportunityId);
        if (session == null) {
            return new OMResult.Failure("om_session_not_found", null, 2, null);
        }
        Ww2 ww2 = (Ww2) session;
        if (!ww2.f17310g) {
            ww2.f17307d.clear();
            if (!ww2.f17310g) {
                ww2.f17306c.clear();
            }
            ww2.f17310g = true;
            AbstractC0535I5 abstractC0535I5 = ww2.f17308e;
            C8364wN.f59691n.m35383j(abstractC0535I5.m3422h(), "finishSession", (String) abstractC0535I5.f6181b);
            Vx2 vx2 = Vx2.f16595c;
            ArrayList arrayList = vx2.f16597b;
            ArrayList arrayList2 = vx2.f16597b;
            boolean z = arrayList.size() > 0;
            vx2.f16596a.remove(ww2);
            arrayList2.remove(ww2);
            if (z && arrayList2.size() <= 0) {
                C8389wm m35504b = C8389wm.m35504b();
                m35504b.getClass();
                Ee2 ee2 = Ee2.f3543g;
                ee2.getClass();
                Handler handler = Ee2.f3545i;
                if (handler != null) {
                    handler.removeCallbacks(Ee2.f3547k);
                    Ee2.f3545i = null;
                }
                ee2.f3548a.clear();
                Ee2.f3544h.post(new K82(ee2, 5));
                C11680jx2 c11680jx2 = C11680jx2.f50500e;
                c11680jx2.f61529b = false;
                c11680jx2.f61531d = null;
                By2 by2 = (By2) m35504b.f59951d;
                by2.f1454a.getContentResolver().unregisterContentObserver(by2);
            }
            ww2.f17308e.mo400f();
            ww2.f17308e = null;
        }
        this.this$0.sessionFinished(this.$opportunityId);
        return OMResult.Success.INSTANCE;
    }
}
