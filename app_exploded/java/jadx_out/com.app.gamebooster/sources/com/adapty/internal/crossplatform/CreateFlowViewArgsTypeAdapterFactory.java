package com.adapty.internal.crossplatform;

import com.adapty.internal.crossplatform.p005ui.CreateFlowViewArgs;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.PB0;
import p000.RO0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J5\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CreateFlowViewArgsTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", "<init>", "()V", "LpC0;", "in", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CreateFlowViewArgsTypeAdapterFactory extends BaseTypeAdapterFactory<CreateFlowViewArgs> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String ENABLE_SAFE_AREA_PADDINGS = "enable_safe_area_paddings";

    @Deprecated
    public static final String PRELOAD_PRODUCTS = "preload_products";

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CreateFlowViewArgsTypeAdapterFactory$Companion;", "", "()V", "ENABLE_SAFE_AREA_PADDINGS", "", "PRELOAD_PRODUCTS", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CreateFlowViewArgsTypeAdapterFactory() {
        super(CreateFlowViewArgs.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public CreateFlowViewArgs read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = ((PB0) elementAdapter.read(in)).m5557j();
        RO0 ro0 = m5557j.f45433a;
        if (!ro0.containsKey(PRELOAD_PRODUCTS)) {
            m5557j.m29751r(PRELOAD_PRODUCTS, Boolean.FALSE);
        }
        if (!ro0.containsKey(ENABLE_SAFE_AREA_PADDINGS)) {
            m5557j.m29751r(ENABLE_SAFE_AREA_PADDINGS, Boolean.TRUE);
        }
        return (CreateFlowViewArgs) delegateAdapter.fromJsonTree(m5557j);
    }
}
