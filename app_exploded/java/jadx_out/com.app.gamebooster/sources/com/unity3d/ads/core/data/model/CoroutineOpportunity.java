package com.unity3d.ads.core.data.model;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC8264us;
import p000.InterfaceC0344FG;
import p000.InterfaceC0409GG;
import p000.InterfaceC0481HG;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u0006\u0012\u0002\b\u00030\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/CoroutineOpportunity;", "LFG;", "Lus;", "value", "<init>", "(Lus;)V", "Lus;", "getValue", "()Lus;", "LGG;", "getKey", "()LGG;", "key", "Key", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CoroutineOpportunity implements InterfaceC0344FG {

    /* renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AbstractC8264us value;

    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/CoroutineOpportunity$Key;", "LGG;", "Lcom/unity3d/ads/core/data/model/CoroutineOpportunity;", "<init>", "()V", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.unity3d.ads.core.data.model.CoroutineOpportunity$Key, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC0409GG {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CoroutineOpportunity(AbstractC8264us abstractC8264us) {
        AbstractC10379bz0.m10865q(abstractC8264us, "value");
        this.value = abstractC8264us;
    }

    @Override // p000.InterfaceC0481HG
    public <R> R fold(R r, Function2 function2) {
        return (R) AbstractC13032sC2.m34201y(this, r, function2);
    }

    @Override // p000.InterfaceC0481HG
    public <E extends InterfaceC0344FG> E get(InterfaceC0409GG interfaceC0409GG) {
        return (E) AbstractC13032sC2.m34202z(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0344FG
    public InterfaceC0409GG getKey() {
        return INSTANCE;
    }

    public final AbstractC8264us getValue() {
        return this.value;
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG minusKey(InterfaceC0409GG interfaceC0409GG) {
        return AbstractC13032sC2.m34154H(this, interfaceC0409GG);
    }

    @Override // p000.InterfaceC0481HG
    public InterfaceC0481HG plus(InterfaceC0481HG interfaceC0481HG) {
        return AbstractC13032sC2.m34158L(this, interfaceC0481HG);
    }
}
