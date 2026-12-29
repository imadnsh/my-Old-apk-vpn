package com.unity3d.ads.core.configuration;

import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.misc.JsonStorage;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m32050d2 = {"Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader;", "Lcom/unity3d/ads/core/configuration/MetadataReader;", "Lorg/json/JSONObject;", "jsonStorage", "Lcom/unity3d/services/core/misc/JsonStorage;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lcom/unity3d/services/core/misc/JsonStorage;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "getBooleanTrait", "", "key", "", "(Ljava/lang/String;)Ljava/lang/Boolean;", "getStringTrait", "getLongTrait", "", "(Ljava/lang/String;)Ljava/lang/Long;", "extra", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MediationTraitsMetadataReader extends MetadataReader<JSONObject> {
    public static final String HTTP_CLIENT_FETCH_TIMEOUT_MS = "httpClientFetchTimeoutMs";
    public static final String MEDIATION_TRAITS = "mediation.traits.value";
    public static final String REPORT_CAPABILITIES = "reportCapabilities";
    public static final String USE_HTTP_CLIENT = "useHttpClient";
    private final SessionRepository sessionRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationTraitsMetadataReader(JsonStorage jsonStorage, SessionRepository sessionRepository) {
        super(jsonStorage, MEDIATION_TRAITS);
        AbstractC10379bz0.m10865q(jsonStorage, "jsonStorage");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    private final String extra(String key) {
        Map<String, String> extras;
        InitializationConfigurationInternal initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
        if (initializationConfiguration == null || (extras = initializationConfiguration.getExtras()) == null) {
            return null;
        }
        return extras.get(key);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r0 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean getBooleanTrait(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = r3.extra(r4)
            if (r0 == 0) goto L13
            java.lang.Boolean r0 = p000.AbstractC13814x12.m35627m1(r0)
            if (r0 != 0) goto L12
            goto L13
        L12:
            return r0
        L13:
            com.unity3d.services.core.misc.JsonStorage r0 = r3.getJsonStorage()
            java.lang.String r1 = r3.getKey()
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 == 0) goto L2a
            boolean r2 = r0 instanceof org.json.JSONObject
            if (r2 == 0) goto L27
            goto L28
        L27:
            r0 = r1
        L28:
            if (r0 != 0) goto L2b
        L2a:
            r0 = r1
        L2b:
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            if (r0 == 0) goto L42
            boolean r2 = r0.has(r4)
            if (r2 == 0) goto L36
            goto L37
        L36:
            r0 = r1
        L37:
            if (r0 == 0) goto L42
            boolean r4 = r0.optBoolean(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.configuration.MediationTraitsMetadataReader.getBooleanTrait(java.lang.String):java.lang.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r0 == null) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Long getLongTrait(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = r3.extra(r4)
            if (r0 == 0) goto L13
            java.lang.Long r0 = p000.E12.m1737x0(r0)
            if (r0 != 0) goto L12
            goto L13
        L12:
            return r0
        L13:
            com.unity3d.services.core.misc.JsonStorage r0 = r3.getJsonStorage()
            java.lang.String r1 = r3.getKey()
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 == 0) goto L2a
            boolean r2 = r0 instanceof org.json.JSONObject
            if (r2 == 0) goto L27
            goto L28
        L27:
            r0 = r1
        L28:
            if (r0 != 0) goto L2b
        L2a:
            r0 = r1
        L2b:
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            if (r0 == 0) goto L42
            boolean r2 = r0.has(r4)
            if (r2 == 0) goto L36
            goto L37
        L36:
            r0 = r1
        L37:
            if (r0 == 0) goto L42
            long r0 = r0.optLong(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
            return r4
        L42:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.configuration.MediationTraitsMetadataReader.getLongTrait(java.lang.String):java.lang.Long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r0 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getStringTrait(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r0 = r3.extra(r4)
            if (r0 != 0) goto L37
            com.unity3d.services.core.misc.JsonStorage r0 = r3.getJsonStorage()
            java.lang.String r1 = r3.getKey()
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 == 0) goto L22
            boolean r2 = r0 instanceof org.json.JSONObject
            if (r2 == 0) goto L1f
            goto L20
        L1f:
            r0 = r1
        L20:
            if (r0 != 0) goto L23
        L22:
            r0 = r1
        L23:
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            if (r0 == 0) goto L36
            boolean r2 = r0.has(r4)
            if (r2 == 0) goto L2e
            goto L2f
        L2e:
            r0 = r1
        L2f:
            if (r0 == 0) goto L36
            java.lang.String r4 = r0.optString(r4)
            return r4
        L36:
            return r1
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.configuration.MediationTraitsMetadataReader.getStringTrait(java.lang.String):java.lang.String");
    }
}
