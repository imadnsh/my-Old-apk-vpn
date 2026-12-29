package com.unity3d.ads.core.domain.events;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8264us;
import p000.AbstractC8978Ga2;
import p000.C11037g02;
import p000.C7537kT;
import p000.C7740nT;
import p000.C8026rT;
import p000.C8103sT;
import p000.C9737Ub2;
import p000.EnumC7472jT;
import p000.EnumC7960qT;
import p000.EnumC8173tT;
import p000.W31;

@Metadata(m32049d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0096\u0001\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001aH\u0086\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;", "", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getSharedDataTimestamps", "<init>", "(Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;)V", "", "", "tags", "", "intTags", "", "LsT;", "getTags", "(Ljava/util/Map;Ljava/util/Map;)Ljava/util/List;", "tagString", "LtT;", "getTag", "(Ljava/lang/String;)LtT;", "LqT;", "diagnosticEventType", "customEventName", "", "value", "", "hb", "Lus;", "opportunityId", "placement", "LjT;", "adType", "tokenNumber", "errorToken", "LnT;", "invoke", "(LqT;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Double;Ljava/lang/Boolean;Lus;Ljava/lang/String;LjT;Ljava/lang/Integer;Lus;)LnT;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "LW31;", "uniqueId", "LW31;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GetDiagnosticEventRequest {
    private final GetSharedDataTimestamps getSharedDataTimestamps;
    private final W31 uniqueId;

    public GetDiagnosticEventRequest(GetSharedDataTimestamps getSharedDataTimestamps) {
        AbstractC10379bz0.m10865q(getSharedDataTimestamps, "getSharedDataTimestamps");
        this.getSharedDataTimestamps = getSharedDataTimestamps;
        this.uniqueId = AbstractC8978Ga2.m2690d(-1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final EnumC8173tT getTag(String tagString) {
        switch (tagString.hashCode()) {
            case -2140823688:
                if (tagString.equals("cache_source")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CACHE;
                }
                break;
            case -1633575592:
                if (tagString.equals("mediation_provider")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_PROVIDER;
                }
                break;
            case -989163880:
                if (tagString.equals("protocol")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_PROTOCOL;
                }
                break;
            case -896505829:
                if (tagString.equals("source")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_SOURCE;
                }
                break;
            case 116079:
                if (tagString.equals("url")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_HOST;
                }
                break;
            case 109757585:
                if (tagString.equals("state")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_STATE;
                }
                break;
            case 123374419:
                if (tagString.equals("is_retry")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_IS_RETRY;
                }
                break;
            case 296763041:
                if (tagString.equals("mediation_adapter_version")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_ADAPTER_VERSION;
                }
                break;
            case 1082600804:
                if (tagString.equals("recover")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_RECOVER;
                }
                break;
            case 1162050705:
                if (tagString.equals("mediation_version")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_MEDIATION_VERSION;
                }
                break;
            case 1439091211:
                if (tagString.equals("complete_state")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_COMPLETE_STATE;
                }
                break;
            case 2105542229:
                if (tagString.equals("size_kb")) {
                    return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_SIZE_KB;
                }
                break;
        }
        return EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CUSTOM;
    }

    private final List<C8103sT> getTags(Map<String, String> tags, Map<String, Integer> intTags) {
        ArrayList arrayList = new ArrayList();
        EnumC8173tT enumC8173tT = EnumC8173tT.DIAGNOSTIC_TAG_TYPE_CUSTOM;
        if (tags != null) {
            ArrayList arrayList2 = new ArrayList(tags.size());
            for (Map.Entry<String, String> entry : tags.entrySet()) {
                C8026rT m34238i = C8103sT.m34238i();
                AbstractC10379bz0.m10864p(m34238i, "newBuilder(...)");
                EnumC8173tT tag = getTag(entry.getKey());
                AbstractC10379bz0.m10865q(tag, "value");
                m34238i.m33827e(tag);
                if (tag == enumC8173tT) {
                    String key = entry.getKey();
                    AbstractC10379bz0.m10865q(key, "value");
                    m34238i.m33824b(key);
                }
                String value = entry.getValue();
                AbstractC10379bz0.m10865q(value, "value");
                m34238i.m33826d(value);
                AbstractC3086e build = m34238i.build();
                AbstractC10379bz0.m10864p(build, "build(...)");
                arrayList2.add((C8103sT) build);
            }
            arrayList.addAll(arrayList2);
        }
        if (intTags != null) {
            ArrayList arrayList3 = new ArrayList(intTags.size());
            for (Map.Entry<String, Integer> entry2 : intTags.entrySet()) {
                C8026rT m34238i2 = C8103sT.m34238i();
                AbstractC10379bz0.m10864p(m34238i2, "newBuilder(...)");
                EnumC8173tT tag2 = getTag(entry2.getKey());
                AbstractC10379bz0.m10865q(tag2, "value");
                m34238i2.m33827e(tag2);
                if (tag2 == enumC8173tT) {
                    String key2 = entry2.getKey();
                    AbstractC10379bz0.m10865q(key2, "value");
                    m34238i2.m33824b(key2);
                }
                m34238i2.m33825c(entry2.getValue().intValue());
                AbstractC3086e build2 = m34238i2.build();
                AbstractC10379bz0.m10864p(build2, "build(...)");
                arrayList3.add((C8103sT) build2);
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public final C7740nT invoke(EnumC7960qT diagnosticEventType, String customEventName, Map<String, String> tags, Map<String, Integer> intTags, Double value, Boolean hb, AbstractC8264us opportunityId, String placement, EnumC7472jT adType, Integer tokenNumber, AbstractC8264us errorToken) {
        C11037g02 c11037g02;
        Object value2;
        int intValue;
        AbstractC10379bz0.m10865q(diagnosticEventType, "diagnosticEventType");
        C7537kT m32720x = C7740nT.m32720x();
        AbstractC10379bz0.m10864p(m32720x, "newBuilder(...)");
        LinkedHashMap m29450w0 = tags != null ? AbstractC10949fW0.m29450w0(tags) : null;
        String remove = m29450w0 != null ? m29450w0.remove("reason") : null;
        String remove2 = m29450w0 != null ? m29450w0.remove("reason_debug") : null;
        W31 w31 = this.uniqueId;
        do {
            c11037g02 = (C11037g02) w31;
            value2 = c11037g02.getValue();
            intValue = ((Number) value2).intValue() + 1;
        } while (!c11037g02.m29680i(value2, Integer.valueOf(intValue)));
        m32720x.m31956i(intValue);
        m32720x.m31957j(diagnosticEventType);
        if (customEventName != null) {
            m32720x.m31954g(customEventName);
        }
        C9737Ub2 invoke = this.getSharedDataTimestamps.invoke();
        AbstractC10379bz0.m10865q(invoke, "value");
        m32720x.m31965r(invoke);
        if (value != null) {
            m32720x.m31964q(value.doubleValue());
        }
        if (hb != null) {
            m32720x.m31960m(hb.booleanValue());
        }
        if (opportunityId != null) {
            m32720x.m31959l(opportunityId);
        }
        if (placement != null) {
            m32720x.m31961n(placement);
        }
        if (adType != null) {
            m32720x.m31953f(adType);
        }
        if (tokenNumber != null) {
            m32720x.m31958k(tokenNumber.intValue());
        }
        if (remove != null) {
            m32720x.m31962o(remove);
        }
        if (remove2 != null) {
            m32720x.m31963p(remove2);
        }
        if (errorToken != null) {
            m32720x.m31955h(errorToken);
        }
        List<C8103sT> tags2 = getTags(m29450w0, intTags);
        AbstractC10379bz0.m10864p(m32720x.m31951d(), "getTagsList(...)");
        List<C8103sT> list = tags2;
        AbstractC10379bz0.m10865q(list, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        m32720x.m31949b(list);
        AbstractC3086e build = m32720x.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C7740nT) build;
    }
}
