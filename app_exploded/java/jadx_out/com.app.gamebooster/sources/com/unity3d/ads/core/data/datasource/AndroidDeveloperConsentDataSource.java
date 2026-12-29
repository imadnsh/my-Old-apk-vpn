package com.unity3d.ads.core.data.datasource;

import com.adapty.internal.crossplatform.AdaptyCustomAssetTypeAdapterFactory;
import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.services.core.misc.JsonFlattener;
import com.unity3d.services.core.misc.JsonStorage;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.C0768LS;
import p000.C0835MS;
import p000.C0964OS;
import p000.C1030PS;
import p000.E12;
import p000.EnumC0899NS;
import p000.EnumC1097QS;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidDeveloperConsentDataSource;", "Lcom/unity3d/ads/core/data/datasource/DeveloperConsentDataSource;", "Lcom/unity3d/ads/core/domain/privacy/FlattenerRulesUseCase;", "flattenerRulesUseCase", "Lcom/unity3d/services/core/misc/JsonStorage;", "publicStorage", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(Lcom/unity3d/ads/core/domain/privacy/FlattenerRulesUseCase;Lcom/unity3d/services/core/misc/JsonStorage;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "", "LPS;", "developerConsentList", "()Ljava/util/List;", "", "key", "", "value", "createDeveloperConsentOption", "(Ljava/lang/String;Z)LPS;", "Lorg/json/JSONObject;", "fetchData", "()Lorg/json/JSONObject;", "type", "LQS;", "getDeveloperConsentType", "(Ljava/lang/String;)LQS;", "choice", "LNS;", "getDeveloperConsentChoice", "(Ljava/lang/Boolean;)LNS;", "Lcom/unity3d/ads/core/domain/privacy/FlattenerRulesUseCase;", "Lcom/unity3d/services/core/misc/JsonStorage;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "LMS;", "getDeveloperConsent", "()LMS;", "developerConsent", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AndroidDeveloperConsentDataSource implements DeveloperConsentDataSource {
    private final FlattenerRulesUseCase flattenerRulesUseCase;
    private final JsonStorage publicStorage;
    private final SessionRepository sessionRepository;

    public AndroidDeveloperConsentDataSource(FlattenerRulesUseCase flattenerRulesUseCase, JsonStorage jsonStorage, SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(flattenerRulesUseCase, "flattenerRulesUseCase");
        AbstractC10379bz0.m10865q(jsonStorage, "publicStorage");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.flattenerRulesUseCase = flattenerRulesUseCase;
        this.publicStorage = jsonStorage;
        this.sessionRepository = sessionRepository;
    }

    private final C1030PS createDeveloperConsentOption(String key, boolean value) {
        C0964OS m5632i = C1030PS.m5632i();
        AbstractC10379bz0.m10864p(m5632i, "newBuilder(...)");
        EnumC1097QS developerConsentType = getDeveloperConsentType(key);
        AbstractC10379bz0.m10865q(developerConsentType, "value");
        m5632i.m5204d(developerConsentType);
        if (m5632i.m5202b() == EnumC1097QS.DEVELOPER_CONSENT_TYPE_CUSTOM) {
            AbstractC10379bz0.m10865q(key, "value");
            m5632i.m5203c(key);
        }
        EnumC0899NS developerConsentChoice = getDeveloperConsentChoice(Boolean.valueOf(value));
        AbstractC10379bz0.m10865q(developerConsentChoice, "value");
        m5632i.m5205e(developerConsentChoice);
        AbstractC3086e build = m5632i.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C1030PS) build;
    }

    private final List<C1030PS> developerConsentList() {
        C1030PS c1030ps;
        ArrayList arrayList = new ArrayList();
        if (this.sessionRepository.getInitializationConfiguration() != null) {
            if (UnityAds.getNonBehavioral() != null) {
                C0964OS m5632i = C1030PS.m5632i();
                AbstractC10379bz0.m10864p(m5632i, "newBuilder(...)");
                m5632i.m5204d(EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_NON_BEHAVIORAL);
                EnumC0899NS developerConsentChoice = getDeveloperConsentChoice(UnityAds.getNonBehavioral());
                AbstractC10379bz0.m10865q(developerConsentChoice, "value");
                m5632i.m5205e(developerConsentChoice);
                AbstractC3086e build = m5632i.build();
                AbstractC10379bz0.m10864p(build, "build(...)");
                arrayList.add((C1030PS) build);
            }
            if (UnityAds.getUserConsent() != null) {
                C0964OS m5632i2 = C1030PS.m5632i();
                AbstractC10379bz0.m10864p(m5632i2, "newBuilder(...)");
                m5632i2.m5204d(EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_USER_CONSENT);
                EnumC0899NS developerConsentChoice2 = getDeveloperConsentChoice(UnityAds.getUserConsent());
                AbstractC10379bz0.m10865q(developerConsentChoice2, "value");
                m5632i2.m5205e(developerConsentChoice2);
                AbstractC3086e build2 = m5632i2.build();
                AbstractC10379bz0.m10864p(build2, "build(...)");
                arrayList.add((C1030PS) build2);
            }
            if (UnityAds.getUserOptOut() != null) {
                C0964OS m5632i3 = C1030PS.m5632i();
                AbstractC10379bz0.m10864p(m5632i3, "newBuilder(...)");
                m5632i3.m5204d(EnumC1097QS.DEVELOPER_CONSENT_TYPE_SET_USER_OPT_OUT);
                EnumC0899NS developerConsentChoice3 = getDeveloperConsentChoice(UnityAds.getUserOptOut());
                AbstractC10379bz0.m10865q(developerConsentChoice3, "value");
                m5632i3.m5205e(developerConsentChoice3);
                AbstractC3086e build3 = m5632i3.build();
                AbstractC10379bz0.m10864p(build3, "build(...)");
                arrayList.add((C1030PS) build3);
                return arrayList;
            }
        } else {
            JSONObject fetchData = fetchData();
            Iterator<String> keys = fetchData.keys();
            AbstractC10379bz0.m10864p(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = fetchData.get(next);
                if (obj instanceof Boolean) {
                    AbstractC10379bz0.m10862n(next);
                    c1030ps = createDeveloperConsentOption(next, ((Boolean) obj).booleanValue());
                } else {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (E12.m1726m0(str, "true", true) || E12.m1726m0(str, "false", true)) {
                            AbstractC10379bz0.m10862n(next);
                            c1030ps = createDeveloperConsentOption(next, Boolean.parseBoolean(str));
                        }
                    }
                    c1030ps = null;
                }
                if (c1030ps != null) {
                    arrayList.add(c1030ps);
                }
            }
        }
        return arrayList;
    }

    private final JSONObject fetchData() {
        if (this.publicStorage.getData() == null) {
            return new JSONObject();
        }
        JSONObject flattenJson = new JsonFlattener(this.publicStorage.getData()).flattenJson(".", this.flattenerRulesUseCase.invoke());
        AbstractC10379bz0.m10864p(flattenJson, "flattenJson(...)");
        return flattenJson;
    }

    private final EnumC0899NS getDeveloperConsentChoice(Boolean choice) {
        return AbstractC10379bz0.m10859k(choice, Boolean.TRUE) ? EnumC0899NS.DEVELOPER_CONSENT_CHOICE_TRUE : AbstractC10379bz0.m10859k(choice, Boolean.FALSE) ? EnumC0899NS.DEVELOPER_CONSENT_CHOICE_FALSE : EnumC0899NS.DEVELOPER_CONSENT_CHOICE_UNSPECIFIED;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final EnumC1097QS getDeveloperConsentType(String type) {
        if (type == null) {
            return EnumC1097QS.DEVELOPER_CONSENT_TYPE_UNSPECIFIED;
        }
        int hashCode = type.hashCode();
        EnumC1097QS enumC1097QS = EnumC1097QS.DEVELOPER_CONSENT_TYPE_NON_BEHAVIORAL;
        switch (hashCode) {
            case -1998919769:
                if (type.equals("user.nonbehavioral")) {
                    return enumC1097QS;
                }
                break;
            case -1078801183:
                if (type.equals("pipl.consent")) {
                    return EnumC1097QS.DEVELOPER_CONSENT_TYPE_PIPL_CONSENT;
                }
                break;
            case -5454905:
                if (type.equals("user.nonBehavioral")) {
                    return enumC1097QS;
                }
                break;
            case 194451659:
                if (type.equals("gdpr.consent")) {
                    return EnumC1097QS.DEVELOPER_CONSENT_TYPE_GDPR_CONSENT;
                }
                break;
            case 519433140:
                if (type.equals("privacy.consent")) {
                    return EnumC1097QS.DEVELOPER_CONSENT_TYPE_PRIVACY_CONSENT;
                }
                break;
            case 2033752033:
                if (type.equals("privacy.useroveragelimit")) {
                    return EnumC1097QS.DEVELOPER_CONSENT_TYPE_USER_OVER_AGE_LIMIT;
                }
                break;
        }
        return EnumC1097QS.DEVELOPER_CONSENT_TYPE_CUSTOM;
    }

    @Override // com.unity3d.ads.core.data.datasource.DeveloperConsentDataSource
    public C0835MS getDeveloperConsent() {
        C0768LS m4731g = C0835MS.m4731g();
        AbstractC10379bz0.m10864p(m4731g, "newBuilder(...)");
        AbstractC10379bz0.m10864p(m4731g.m4344c(), "getOptionsList(...)");
        List<C1030PS> developerConsentList = developerConsentList();
        AbstractC10379bz0.m10865q(developerConsentList, AdaptyCustomAssetTypeAdapterFactory.VALUES);
        m4731g.m4343b(developerConsentList);
        AbstractC3086e build = m4731g.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C0835MS) build;
    }
}
