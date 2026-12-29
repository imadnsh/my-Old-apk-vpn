package com.unity3d.ads.core.data.model;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/GatewayUrl;", "", "url", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "equals", "", C5266r2.f37146d, "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GatewayUrl {
    private final String url;

    private /* synthetic */ GatewayUrl(String str) {
        this.url = str;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ GatewayUrl m36820boximpl(String str) {
        return new GatewayUrl(str);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static String m36821constructorimpl(String str) {
        AbstractC10379bz0.m10865q(str, "url");
        return str;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m36822equalsimpl(String str, Object obj) {
        return (obj instanceof GatewayUrl) && AbstractC10379bz0.m10859k(str, ((GatewayUrl) obj).m36826unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m36823equalsimpl0(String str, String str2) {
        return AbstractC10379bz0.m10859k(str, str2);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m36824hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m36825toStringimpl(String str) {
        return AbstractC9327Mm1.m4803j(')', "GatewayUrl(url=", str);
    }

    public boolean equals(Object obj) {
        return m36822equalsimpl(this.url, obj);
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return m36824hashCodeimpl(this.url);
    }

    public String toString() {
        return m36825toStringimpl(this.url);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m36826unboximpl() {
        return this.url;
    }
}
