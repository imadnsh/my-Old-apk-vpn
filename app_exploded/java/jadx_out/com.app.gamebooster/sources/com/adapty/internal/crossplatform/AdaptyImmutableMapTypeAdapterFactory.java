package com.adapty.internal.crossplatform;

import com.adapty.utils.ImmutableMap;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC12607pf2;
import p000.C11071gC0;
import p000.C12541pC0;
import p000.HC0;
import p000.PB0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00132\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004JK\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0007\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJE\u0010\u0011\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyImmutableMapTypeAdapterFactory;", "Lcom/adapty/internal/crossplatform/BaseTypeAdapterFactory;", "Lcom/adapty/utils/ImmutableMap;", "<init>", "()V", "LHC0;", "out", "value", "Lpf2;", "delegateAdapter", "LPB0;", "elementAdapter", "LTi2;", "write", "(LHC0;Lcom/adapty/utils/ImmutableMap;Lpf2;Lpf2;)V", "LpC0;", "in", "read", "(LpC0;Lpf2;Lpf2;)Lcom/adapty/utils/ImmutableMap;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyImmutableMapTypeAdapterFactory extends BaseTypeAdapterFactory<ImmutableMap<?, ?>> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String MAP = "map";

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyImmutableMapTypeAdapterFactory$Companion;", "", "()V", "MAP", "", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdaptyImmutableMapTypeAdapterFactory() {
        super(ImmutableMap.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public ImmutableMap<?, ?> read(C12541pC0 in, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(in, "in");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        C11071gC0 m5557j = ((PB0) elementAdapter.read(in)).m5557j();
        C11071gC0 c11071gC0 = new C11071gC0();
        c11071gC0.m29749o(MAP, m5557j);
        return (ImmutableMap) delegateAdapter.fromJsonTree(c11071gC0);
    }

    @Override // com.adapty.internal.crossplatform.BaseTypeAdapterFactory
    public void write(HC0 out, ImmutableMap<?, ?> value, AbstractC12607pf2 delegateAdapter, AbstractC12607pf2 elementAdapter) {
        AbstractC10379bz0.m10865q(out, "out");
        AbstractC10379bz0.m10865q(value, "value");
        AbstractC10379bz0.m10865q(delegateAdapter, "delegateAdapter");
        AbstractC10379bz0.m10865q(elementAdapter, "elementAdapter");
        elementAdapter.write(out, delegateAdapter.toJsonTree(value).m5557j().m29755v(MAP));
    }
}
