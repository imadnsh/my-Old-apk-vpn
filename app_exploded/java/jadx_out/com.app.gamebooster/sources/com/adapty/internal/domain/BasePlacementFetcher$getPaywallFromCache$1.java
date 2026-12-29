package com.adapty.internal.domain;

import com.adapty.internal.data.models.Variation;
import com.adapty.internal.utils.UtilsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.ftp.FTPReply;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$getPaywallFromCache$1", m28806f = "BasePlacementFetcher.kt", m28807l = {FTPReply.REQUESTED_PROT_LEVEL_NOT_SUPPORTED}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/Variation;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallFromCache$1 extends P32 implements Function2 {
    final /* synthetic */ String $locale;
    final /* synthetic */ Long $maxAgeMillis;
    final /* synthetic */ String $placementId;
    final /* synthetic */ VariationType $variationType;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallFromCache$1(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, Long l, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
        this.$placementId = str;
        this.$locale = str2;
        this.$variationType = variationType;
        this.$maxAgeMillis = l;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        BasePlacementFetcher$getPaywallFromCache$1 basePlacementFetcher$getPaywallFromCache$1 = new BasePlacementFetcher$getPaywallFromCache$1(this.this$0, this.$placementId, this.$locale, this.$variationType, this.$maxAgeMillis, interfaceC8489yF);
        basePlacementFetcher$getPaywallFromCache$1.L$0 = obj;
        return basePlacementFetcher$getPaywallFromCache$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((BasePlacementFetcher$getPaywallFromCache$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Variation entityFromCache;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.L$0;
            entityFromCache = this.this$0.getEntityFromCache(this.$placementId, (Set<String>) AbstractC7626li.m32280R0(new String[]{this.$locale, UtilsKt.DEFAULT_PLACEMENT_LOCALE}), this.$variationType, this.$maxAgeMillis);
            this.label = 1;
            if (a90.emit(entityFromCache, this) == enumC1281TG) {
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
