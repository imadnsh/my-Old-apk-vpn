package com.adapty.internal.domain;

import com.adapty.internal.utils.UtilsKt;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ly90;", "Lcom/adapty/internal/data/models/Variation;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$fetchOnboarding$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $id;
    final /* synthetic */ int $loadTimeout;
    final /* synthetic */ String $locale;
    final /* synthetic */ VariationType $variationType;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$fetchOnboarding$1(BasePlacementFetcher basePlacementFetcher, String str, String str2, int i, VariationType variationType) {
        super(0);
        this.this$0 = basePlacementFetcher;
        this.$id = str;
        this.$locale = str2;
        this.$loadTimeout = i;
        this.$variationType = variationType;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        InterfaceC13999y90 paywallFromCloud;
        paywallFromCloud = this.this$0.getPaywallFromCloud(this.$id, this.$locale, this.$loadTimeout, UtilsKt.generateUuid(), this.$variationType);
        return paywallFromCloud;
    }
}
