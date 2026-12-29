package com.safedk.android.analytics.brandsafety.creatives.infos;

import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.util.HashSet;
import java.util.Set;

@AdNetworkIdentifier(packageName = C5666h.f41186y)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class YandexCreativeInfo extends CreativeInfo {
    private static final long serialVersionUID = 0;

    /* renamed from: E */
    private final Set<String> f40305E;

    /* renamed from: Y */
    private final Set<String> f40306Y;

    /* renamed from: Z */
    private String f40307Z;

    /* renamed from: a */
    private final Set<String> f40308a;

    public YandexCreativeInfo() {
        this.f40308a = new HashSet();
        this.f40305E = new HashSet();
        this.f40306Y = new HashSet();
        this.f40307Z = null;
    }

    public YandexCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String placementId, String packageName, String sdkVersion, String downstreamStruct) {
        super(adType == null ? BrandSafetyUtils.AdType.INTERSTITIAL : adType, C5666h.f41186y, id, creativeId, clickUrl, null, downstreamStruct, sdkVersion);
        this.f40308a = new HashSet();
        this.f40305E = new HashSet();
        this.f40306Y = new HashSet();
        this.f40307Z = null;
        this.f40205M = packageName;
        m26391j(placementId);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: v */
    public boolean mo26415v(String str) {
        return super.mo26415v(str);
    }

    /* renamed from: as */
    public Set<String> m26469as() {
        return this.f40308a;
    }

    /* renamed from: a */
    public void m26468a(String str) {
        this.f40308a.add(str);
    }

    /* renamed from: at */
    public Set<String> m26470at() {
        return this.f40305E;
    }

    /* renamed from: J */
    public void m26465J(String str) {
        this.f40305E.add(str);
    }

    /* renamed from: K */
    public void m26466K(String str) {
        this.f40306Y.add(str);
    }

    /* renamed from: au */
    public Set<String> m26471au() {
        return this.f40306Y;
    }

    /* renamed from: av */
    public String m26472av() {
        return this.f40307Z;
    }

    /* renamed from: L */
    public void m26467L(String str) {
        this.f40307Z = str;
    }
}
