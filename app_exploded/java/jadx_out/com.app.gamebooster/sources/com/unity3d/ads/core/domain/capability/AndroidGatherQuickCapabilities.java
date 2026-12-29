package com.unity3d.ads.core.domain.capability;

import com.google.protobuf.AbstractC3086e;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC8207tz;
import p000.AbstractC8539yz;
import p000.C10370bw0;
import p000.C10697dw0;
import p000.C1399V7;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u001b\u0010\u000e\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/capability/AndroidGatherQuickCapabilities;", "Lcom/unity3d/ads/core/domain/capability/GatherQuickCapabilities;", "", "Lcom/unity3d/ads/core/domain/capability/CapabilitiesChecker;", "checkers", "<init>", "(Ljava/util/List;)V", "Ldw0;", "invoke", "()Ldw0;", "Ljava/util/List;", "capabilities$delegate", "Lkotlin/Lazy;", "getCapabilities", "capabilities", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AndroidGatherQuickCapabilities implements GatherQuickCapabilities {

    /* renamed from: capabilities$delegate, reason: from kotlin metadata */
    private final Lazy capabilities;
    private final List<CapabilitiesChecker> checkers;

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidGatherQuickCapabilities(List<? extends CapabilitiesChecker> list) {
        AbstractC10379bz0.m10865q(list, "checkers");
        this.checkers = list;
        this.capabilities = AbstractC13019s81.m34078U(new C1399V7(this, 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C10697dw0 capabilities_delegate$lambda$2(AndroidGatherQuickCapabilities androidGatherQuickCapabilities) {
        C10370bw0 m28947g = C10697dw0.m28947g();
        AbstractC10379bz0.m10864p(m28947g, "newBuilder(...)");
        m28947g.m10806c();
        List<CapabilitiesChecker> list = androidGatherQuickCapabilities.checkers;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC8539yz.m36252x0(((CapabilitiesChecker) it.next()).invoke(), arrayList);
        }
        m28947g.m10805b(AbstractC8207tz.m34791M0(arrayList));
        AbstractC3086e build = m28947g.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C10697dw0) build;
    }

    private final C10697dw0 getCapabilities() {
        return (C10697dw0) this.capabilities.getValue();
    }

    @Override // com.unity3d.ads.core.domain.capability.GatherQuickCapabilities
    public C10697dw0 invoke() {
        return getCapabilities();
    }
}
