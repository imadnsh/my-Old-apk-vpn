package com.unity3d.ads.core.data.datasource;

import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C3597R5;
import com.unity3d.ads.core.domain.events.HandleAdRevenueEvent;
import com.unity3d.ads.core.log.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Set;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.C11599jV0;
import p000.C1401V9;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006 "}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/MaxAdRevenueListener;", "", "Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;", "handleAdRevenueEvent", "LSG;", "scope", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;LSG;Lcom/unity3d/ads/core/log/Logger;)V", "Landroid/os/Bundle;", "bundle", "Lcom/unity3d/ads/core/data/model/AdRevenueData;", "parseRevenueBundle", "(Landroid/os/Bundle;)Lcom/unity3d/ads/core/data/model/AdRevenueData;", "", "bundleToTraceString", "(Landroid/os/Bundle;)Ljava/lang/String;", "validateString", "(Ljava/lang/String;)Ljava/lang/String;", "formatStr", "Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "parseMaxAdFormatString", "(Ljava/lang/String;)Lcom/unity3d/ads/core/data/model/AdRevenueAdFormat;", "messageData", "LTi2;", "onMessageReceived", "(Landroid/os/Bundle;)V", "Lcom/unity3d/ads/core/domain/events/HandleAdRevenueEvent;", "LSG;", "Lcom/unity3d/ads/core/log/Logger;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MaxAdRevenueListener {
    private static final String KEY_AD_FORMAT = "ad_format";
    private static final String KEY_COUNTRY_CODE = "country_code";
    private static final String KEY_MAX_AD_UNIT_ID = "max_ad_unit_id";
    private static final String KEY_NETWORK_NAME = "network_name";
    private static final String KEY_REVENUE = "revenue";
    private static final String KEY_THIRD_PARTY_AD_PLACEMENT_ID = "third_party_ad_placement_id";
    private static final int MAX_STRING_LENGTH = 500;
    private final HandleAdRevenueEvent handleAdRevenueEvent;
    private final Logger logger;
    private final InterfaceC1218SG scope;

    public MaxAdRevenueListener(HandleAdRevenueEvent handleAdRevenueEvent, InterfaceC1218SG interfaceC1218SG, Logger logger) {
        AbstractC10379bz0.m10865q(handleAdRevenueEvent, "handleAdRevenueEvent");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.handleAdRevenueEvent = handleAdRevenueEvent;
        this.scope = interfaceC1218SG;
        this.logger = logger;
    }

    private final String bundleToTraceString(Bundle bundle) {
        try {
            if (bundle.isEmpty()) {
                return JsonUtils.EMPTY_JSON;
            }
            Set<String> keySet = bundle.keySet();
            AbstractC10379bz0.m10864p(keySet, "keySet(...)");
            return AbstractC8207tz.m34802X0(keySet, null, "{", "}", new C11599jV0(bundle, 2), 25);
        } catch (Throwable unused) {
            return "<error serializing bundle>";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence bundleToTraceString$lambda$1(Bundle bundle, String str) {
        String obj;
        StringBuilder sb;
        try {
            Object obj2 = bundle.get(str);
            if (obj2 == null) {
                obj = "null";
            } else if (obj2 instanceof String) {
                if (((String) obj2).length() <= 500) {
                    sb = new StringBuilder("\"");
                    sb.append((String) obj2);
                    sb.append('\"');
                } else {
                    sb = new StringBuilder("\"");
                    sb.append(AbstractC13814x12.m35625k1(500, (String) obj2));
                    sb.append("...\"");
                }
                obj = sb.toString();
            } else {
                obj = obj2.toString();
            }
            return str + C3597R5.f29677U + obj;
        } catch (Throwable unused) {
            return AbstractC0804Lz.m4593j(str, "=<error>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onMessageReceived$lambda$0(MaxAdRevenueListener maxAdRevenueListener, Bundle bundle) {
        return "Ad revenue subscribed event (raw): " + maxAdRevenueListener.bundleToTraceString(bundle);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        if (r0.equals("REWARDED_INTERSTITIAL") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (r0.equals("REWARDED_INTER") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r0.equals(com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38777k) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (r0.equals(com.safedk.android.analytics.brandsafety.BrandSafetyUtils.f38776j) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        return com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        if (r0.equals("INTERSTITIAL") == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.unity3d.ads.core.data.model.AdRevenueAdFormat parseMaxAdFormatString(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L7a
            boolean r0 = p000.AbstractC13814x12.m35599K0(r3)
            if (r0 == 0) goto La
            goto L7a
        La:
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r3.toUpperCase(r0)
            java.lang.String r1 = "toUpperCase(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            int r1 = r0.hashCode()
            switch(r1) {
                case -1999289321: goto L68;
                case -1372958932: goto L5c;
                case 2374915: goto L50;
                case 69823676: goto L47;
                case 543046670: goto L3b;
                case 1654540619: goto L32;
                case 1854800829: goto L29;
                case 1951953708: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L70
        L1d:
            java.lang.String r1 = "BANNER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L26
            goto L70
        L26:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.BANNER
            return r3
        L29:
            java.lang.String r1 = "REWARDED_INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L32:
            java.lang.String r1 = "REWARDED_INTER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L3b:
            java.lang.String r1 = "REWARDED"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44
            goto L70
        L44:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.REWARDED
            return r3
        L47:
            java.lang.String r1 = "INTER"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L70
        L50:
            java.lang.String r1 = "MREC"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L59
            goto L70
        L59:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.MREC
            return r3
        L5c:
            java.lang.String r1 = "INTERSTITIAL"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L65
            goto L70
        L65:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.INTERSTITIAL
            return r3
        L68:
            java.lang.String r1 = "NATIVE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L77
        L70:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat$Companion r0 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.INSTANCE
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = r0.fromString(r3)
            return r3
        L77:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r3 = com.unity3d.ads.core.data.model.AdRevenueAdFormat.NATIVE
            return r3
        L7a:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener.parseMaxAdFormatString(java.lang.String):com.unity3d.ads.core.data.model.AdRevenueAdFormat");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0062 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:7:0x004b, B:9:0x0053, B:10:0x005a, B:12:0x0062, B:13:0x0069, B:15:0x0071, B:16:0x0078, B:18:0x0080, B:19:0x0087, B:27:0x001c, B:29:0x0026, B:31:0x0033, B:32:0x0039), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0071 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:7:0x004b, B:9:0x0053, B:10:0x005a, B:12:0x0062, B:13:0x0069, B:15:0x0071, B:16:0x0078, B:18:0x0080, B:19:0x0087, B:27:0x001c, B:29:0x0026, B:31:0x0033, B:32:0x0039), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0080 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:7:0x004b, B:9:0x0053, B:10:0x005a, B:12:0x0062, B:13:0x0069, B:15:0x0071, B:16:0x0078, B:18:0x0080, B:19:0x0087, B:27:0x001c, B:29:0x0026, B:31:0x0033, B:32:0x0039), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0053 A[Catch: Exception -> 0x0019, TryCatch #0 {Exception -> 0x0019, blocks: (B:3:0x0009, B:5:0x0010, B:7:0x004b, B:9:0x0053, B:10:0x005a, B:12:0x0062, B:13:0x0069, B:15:0x0071, B:16:0x0078, B:18:0x0080, B:19:0x0087, B:27:0x001c, B:29:0x0026, B:31:0x0033, B:32:0x0039), top: B:2:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.unity3d.ads.core.data.model.AdRevenueData parseRevenueBundle(android.os.Bundle r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.String r2 = "revenue"
            java.lang.String r3 = "Invalid or missing revenue in revenue event: "
            r4 = 0
            boolean r5 = r0.containsKey(r2)     // Catch: java.lang.Exception -> L19
            r6 = 2
            if (r5 != 0) goto L1c
            com.unity3d.ads.core.log.Logger r2 = r1.logger     // Catch: java.lang.Exception -> L19
            java.lang.String r3 = "Missing revenue key in revenue event"
            com.unity3d.ads.core.log.Logger.DefaultImpls.trace$default(r2, r3, r4, r6, r4)     // Catch: java.lang.Exception -> L19
        L17:
            r9 = r4
            goto L4b
        L19:
            r0 = move-exception
            goto L9b
        L1c:
            double r7 = r0.getDouble(r2)     // Catch: java.lang.Exception -> L19
            r9 = 0
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 < 0) goto L39
            double r9 = java.lang.Math.abs(r7)     // Catch: java.lang.Exception -> L19
            r11 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 > 0) goto L39
            java.lang.Double r2 = java.lang.Double.valueOf(r7)     // Catch: java.lang.Exception -> L19
            r9 = r2
            goto L4b
        L39:
            com.unity3d.ads.core.log.Logger r2 = r1.logger     // Catch: java.lang.Exception -> L19
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L19
            r5.<init>(r3)     // Catch: java.lang.Exception -> L19
            r5.append(r7)     // Catch: java.lang.Exception -> L19
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Exception -> L19
            com.unity3d.ads.core.log.Logger.DefaultImpls.trace$default(r2, r3, r4, r6, r4)     // Catch: java.lang.Exception -> L19
            goto L17
        L4b:
            java.lang.String r2 = "country_code"
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Exception -> L19
            if (r2 == 0) goto L59
            java.lang.String r2 = r1.validateString(r2)     // Catch: java.lang.Exception -> L19
            r10 = r2
            goto L5a
        L59:
            r10 = r4
        L5a:
            java.lang.String r2 = "network_name"
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Exception -> L19
            if (r2 == 0) goto L68
            java.lang.String r2 = r1.validateString(r2)     // Catch: java.lang.Exception -> L19
            r11 = r2
            goto L69
        L68:
            r11 = r4
        L69:
            java.lang.String r2 = "max_ad_unit_id"
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Exception -> L19
            if (r2 == 0) goto L77
            java.lang.String r2 = r1.validateString(r2)     // Catch: java.lang.Exception -> L19
            r12 = r2
            goto L78
        L77:
            r12 = r4
        L78:
            java.lang.String r2 = "third_party_ad_placement_id"
            java.lang.String r2 = r0.getString(r2)     // Catch: java.lang.Exception -> L19
            if (r2 == 0) goto L86
            java.lang.String r2 = r1.validateString(r2)     // Catch: java.lang.Exception -> L19
            r13 = r2
            goto L87
        L86:
            r13 = r4
        L87:
            java.lang.String r2 = "ad_format"
            java.lang.String r0 = r0.getString(r2)     // Catch: java.lang.Exception -> L19
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r14 = r1.parseMaxAdFormatString(r0)     // Catch: java.lang.Exception -> L19
            com.unity3d.ads.core.data.model.AdRevenueData r7 = new com.unity3d.ads.core.data.model.AdRevenueData     // Catch: java.lang.Exception -> L19
            r15 = 1
            r16 = 0
            r8 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Exception -> L19
            return r7
        L9b:
            com.unity3d.ads.core.log.Logger r2 = r1.logger
            java.lang.String r3 = "Failed to parse revenue Bundle"
            r2.trace(r3, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.MaxAdRevenueListener.parseRevenueBundle(android.os.Bundle):com.unity3d.ads.core.data.model.AdRevenueData");
    }

    private final String validateString(String str) {
        if (AbstractC13814x12.m35599K0(str) || str.length() > 500) {
            return null;
        }
        return str;
    }

    public final void onMessageReceived(Bundle messageData) {
        AbstractC10379bz0.m10865q(messageData, "messageData");
        this.logger.trace(new C1401V9(21, this, messageData));
        AbstractC13263th0.m34687G(this.scope, null, null, new MaxAdRevenueListener$onMessageReceived$2(this, messageData, null), 3);
    }
}
