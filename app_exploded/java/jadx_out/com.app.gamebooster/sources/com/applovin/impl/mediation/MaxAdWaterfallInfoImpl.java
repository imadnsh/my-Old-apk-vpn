package com.applovin.impl.mediation;

import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.C2566e3;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import java.util.List;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MaxAdWaterfallInfoImpl implements MaxAdWaterfallInfo {

    /* renamed from: a */
    private final AbstractC2546c3 f24797a;

    /* renamed from: b */
    private final String f24798b;

    /* renamed from: c */
    private final String f24799c;

    /* renamed from: d */
    private final List f24800d;

    /* renamed from: e */
    private final long f24801e;

    /* renamed from: f */
    private final C2566e3 f24802f;

    /* renamed from: g */
    private final List f24803g;

    /* renamed from: h */
    private final String f24804h;

    /* renamed from: i */
    private final String f24805i;

    public MaxAdWaterfallInfoImpl(AbstractC2546c3 abstractC2546c3, long j, List<MaxNetworkResponseInfo> list, String str) {
        this(abstractC2546c3, abstractC2546c3.m11938X(), abstractC2546c3.m11939Y(), j, list, abstractC2546c3.m11931Q(), abstractC2546c3.m11937W(), str, abstractC2546c3.m11934T());
    }

    public String getEventId() {
        return this.f24805i;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public long getLatencyMillis() {
        return this.f24801e;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public MaxAd getLoadedAd() {
        return this.f24797a;
    }

    public String getMCode() {
        return this.f24804h;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getName() {
        return this.f24798b;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public List<MaxNetworkResponseInfo> getNetworkResponses() {
        return this.f24800d;
    }

    public List<String> getPostbackUrls() {
        return this.f24803g;
    }

    public C2566e3 getRequestParameters() {
        return this.f24802f;
    }

    @Override // com.applovin.mediation.MaxAdWaterfallInfo
    public String getTestName() {
        return this.f24799c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxAdWaterfallInfo{name=");
        sb.append(this.f24798b);
        sb.append(", testName=");
        sb.append(this.f24799c);
        sb.append(", networkResponses=");
        sb.append(this.f24800d);
        sb.append(", latencyMillis=");
        return AbstractC8432xM.m35721g(sb, this.f24801e, '}');
    }

    public MaxAdWaterfallInfoImpl(AbstractC2546c3 abstractC2546c3, String str, String str2, long j, List<MaxNetworkResponseInfo> list, C2566e3 c2566e3, List<String> list2, String str3, String str4) {
        this.f24797a = abstractC2546c3;
        this.f24798b = str;
        this.f24799c = str2;
        this.f24801e = j;
        this.f24800d = list;
        this.f24802f = c2566e3;
        this.f24803g = list2;
        this.f24804h = str3;
        this.f24805i = str4;
    }
}
