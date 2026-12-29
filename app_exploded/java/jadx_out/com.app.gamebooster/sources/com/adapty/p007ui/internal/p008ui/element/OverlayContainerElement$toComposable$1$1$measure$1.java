package com.adapty.p007ui.internal.p008ui.element;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.C14125yx0;
import p000.EI0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OverlayContainerElement$toComposable$1$1$measure$1 extends EI0 implements Function1 {
    final /* synthetic */ List<Pair<AbstractC10837eo1, C14125yx0>> $backgroundPlacements;
    final /* synthetic */ AbstractC10837eo1 $mainPlaceable;
    final /* synthetic */ List<Pair<AbstractC10837eo1, C14125yx0>> $overlayPlacements;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OverlayContainerElement$toComposable$1$1$measure$1(List<? extends Pair<? extends AbstractC10837eo1, C14125yx0>> list, AbstractC10837eo1 abstractC10837eo1, List<? extends Pair<? extends AbstractC10837eo1, C14125yx0>> list2) {
        super(1);
        this.$backgroundPlacements = list;
        this.$mainPlaceable = abstractC10837eo1;
        this.$overlayPlacements = list2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AbstractC10674do1) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AbstractC10674do1 abstractC10674do1) {
        AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
        Iterator<T> it = this.$backgroundPlacements.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            AbstractC10674do1.m28912o(abstractC10674do1, (AbstractC10837eo1) pair.f51157a, ((C14125yx0) pair.f51158b).f61522a);
        }
        abstractC10674do1.m28918k(this.$mainPlaceable, 0, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Iterator<T> it2 = this.$overlayPlacements.iterator();
        while (it2.hasNext()) {
            Pair pair2 = (Pair) it2.next();
            AbstractC10674do1.m28912o(abstractC10674do1, (AbstractC10837eo1) pair2.f51157a, ((C14125yx0) pair2.f51158b).f61522a);
        }
    }
}
