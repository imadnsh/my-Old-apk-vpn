package com.adapty.internal.domain;

import kotlin.Metadata;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.BasePlacementFetcher$handleFetchPaywallError$1", m28806f = "BasePlacementFetcher.kt", m28807l = {504}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/Variation;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$handleFetchPaywallError$1 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ String $id;
    final /* synthetic */ String $locale;
    final /* synthetic */ PlacementSource $placementSource;
    final /* synthetic */ VariationType $variationType;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$handleFetchPaywallError$1(BasePlacementFetcher basePlacementFetcher, String str, String str2, VariationType variationType, PlacementSource placementSource, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.this$0 = basePlacementFetcher;
        this.$id = str;
        this.$locale = str2;
        this.$variationType = variationType;
        this.$placementSource = placementSource;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        BasePlacementFetcher$handleFetchPaywallError$1 basePlacementFetcher$handleFetchPaywallError$1 = new BasePlacementFetcher$handleFetchPaywallError$1(this.this$0, this.$id, this.$locale, this.$variationType, this.$placementSource, interfaceC8489yF);
        basePlacementFetcher$handleFetchPaywallError$1.L$0 = a90;
        basePlacementFetcher$handleFetchPaywallError$1.L$1 = th;
        return basePlacementFetcher$handleFetchPaywallError$1.invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0158, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r0.getVariationId(), r8) != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015a, code lost:
    
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018e, code lost:
    
        if (r0 == null) goto L96;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.BasePlacementFetcher$handleFetchPaywallError$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
