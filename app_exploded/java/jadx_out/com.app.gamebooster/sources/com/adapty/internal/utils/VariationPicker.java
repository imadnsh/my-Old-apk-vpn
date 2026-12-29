package com.adapty.internal.utils;

import com.adapty.internal.data.models.Variation;
import com.adapty.internal.data.serialization.extractors.SingleVariationExtractor;
import com.vungle.ads.internal.protos.Sdk;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC0492HP;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.C8963Ft1;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/internal/utils/VariationPicker;", "", "hashingHelper", "Lcom/adapty/internal/utils/HashingHelper;", "(Lcom/adapty/internal/utils/HashingHelper;)V", "pick", "Lcom/adapty/internal/data/models/Variation;", SingleVariationExtractor.flowPaywallsKey, "", "profileId", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VariationPicker {
    private final HashingHelper hashingHelper;

    public VariationPicker(HashingHelper hashingHelper) {
        AbstractC10379bz0.m10865q(hashingHelper, "hashingHelper");
        this.hashingHelper = hashingHelper;
    }

    public final Variation pick(Collection<? extends Variation> variations, String profileId) {
        List list;
        AbstractC10379bz0.m10865q(variations, SingleVariationExtractor.flowPaywallsKey);
        AbstractC10379bz0.m10865q(profileId, "profileId");
        int i = 0;
        List<Variation> m34819o1 = AbstractC8207tz.m34819o1(AbstractC0492HP.m3132p(new C8963Ft1() { // from class: com.adapty.internal.utils.VariationPicker$pick$sortedVariations$1
            @Override // p000.C8963Ft1, p000.InterfaceC11241hF0
            public Object get(Object obj) {
                return Integer.valueOf(((Variation) obj).getWeight());
            }
        }, new C8963Ft1() { // from class: com.adapty.internal.utils.VariationPicker$pick$sortedVariations$2
            @Override // p000.C8963Ft1, p000.InterfaceC11241hF0
            public Object get(Object obj) {
                return ((Variation) obj).getVariationId();
            }
        }), variations);
        byte[] hashBytes$adapty_release$default = HashingHelper.hashBytes$adapty_release$default(this.hashingHelper, AbstractC8323vk.m35212w(((Variation) AbstractC8207tz.m34795Q0(m34819o1)).getPlacement().getPlacementAudienceVersionId(), "-", profileId), HashingHelper.MD5, null, 4, null);
        AbstractC10379bz0.m10865q(hashBytes$adapty_release$default, "<this>");
        int length = hashBytes$adapty_release$default.length;
        if (8 >= length) {
            list = AbstractC7626li.m32277O0(hashBytes$adapty_release$default);
        } else {
            ArrayList arrayList = new ArrayList(8);
            for (int i2 = length - 8; i2 < length; i2++) {
                arrayList.add(Byte.valueOf(hashBytes$adapty_release$default[i2]));
            }
            list = arrayList;
        }
        List list2 = list;
        byte[] bArr = new byte[list2.size()];
        Iterator it = list2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            bArr[i3] = ((Number) it.next()).byteValue();
            i3++;
        }
        BigInteger remainder = new BigInteger(this.hashingHelper.toHexString$adapty_release(bArr), 16).remainder(new BigInteger("100"));
        AbstractC10379bz0.m10864p(remainder, "this.remainder(other)");
        int intValue = remainder.intValue();
        for (Variation variation : m34819o1) {
            i += variation.getWeight();
            if (i > intValue) {
                return variation;
            }
        }
        return null;
    }
}
