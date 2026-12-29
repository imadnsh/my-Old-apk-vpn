package com.applovin.impl;

import android.os.Bundle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.applovin.impl.z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2868z2 {

    /* renamed from: a */
    private final StringBuilder f26409a = new StringBuilder();

    /* renamed from: a */
    public C2868z2 m15845a(String str, Object obj) {
        return m15846a(str, obj, "");
    }

    /* renamed from: b */
    public C2868z2 m15848b(String str) {
        this.f26409a.append(str);
        return this;
    }

    public String toString() {
        return this.f26409a.toString();
    }

    /* renamed from: a */
    public C2868z2 m15846a(String str, Object obj, String str2) {
        StringBuilder sb = this.f26409a;
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append(str2);
        return this;
    }

    /* renamed from: b */
    public C2868z2 m15847b(AbstractC2770b abstractC2770b) {
        m15845a("Target", abstractC2770b.m14346Z()).m15845a("close_style", abstractC2770b.m14390q()).m15846a("close_delay_graphic", Long.valueOf(abstractC2770b.m14394s()), "s");
        if (abstractC2770b instanceof C2769a) {
            C2769a c2769a = (C2769a) abstractC2770b;
            m15845a("HTML", c2769a.m14245h1().substring(0, Math.min(c2769a.m14245h1().length(), 64)));
        }
        if (abstractC2770b.hasVideoUrl()) {
            m15846a("close_delay", Long.valueOf(abstractC2770b.m14371f0()), "s").m15845a("skip_style", abstractC2770b.m14342X()).m15845a("Streaming", Boolean.valueOf(abstractC2770b.mo14235D0())).m15845a("Video Location", abstractC2770b.mo14237K());
        }
        return this;
    }

    /* renamed from: a */
    public C2868z2 m15844a(String str) {
        StringBuilder sb = this.f26409a;
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(str);
        return this;
    }

    /* renamed from: a */
    public C2868z2 m15838a() {
        this.f26409a.append("\n========================================");
        return this;
    }

    /* renamed from: a */
    public C2868z2 m15842a(AbstractC2770b abstractC2770b) {
        boolean z = abstractC2770b instanceof C2827u7;
        m15845a("Format", abstractC2770b.getAdZone().m15265d() != null ? abstractC2770b.getAdZone().m15265d().getLabel() : null).m15845a("Ad ID", Long.valueOf(abstractC2770b.getAdIdNumber())).m15845a("Zone ID", abstractC2770b.getAdZone().m15266e()).m15845a("Ad Class", z ? "VastAd" : "AdServerAd");
        String dspName = abstractC2770b.getDspName();
        if (StringUtils.isValidString(dspName)) {
            m15845a("DSP Name", dspName);
        }
        if (z) {
            m15845a("VAST DSP", ((C2827u7) abstractC2770b).m15317n1());
        }
        return this;
    }

    /* renamed from: a */
    public C2868z2 m15841a(AbstractC2546c3 abstractC2546c3) {
        return m15845a(AndroidInitializeBoldSDK.MSG_NETWORK, abstractC2546c3.m13572c()).m15845a("Adapter Version", abstractC2546c3.m11916A()).m15845a("Format", abstractC2546c3.getFormat().getLabel()).m15845a("Ad Unit ID", abstractC2546c3.getAdUnitId()).m15845a("Placement", abstractC2546c3.getPlacement()).m15845a("Network Placement", abstractC2546c3.m11935U()).m15845a("Serve ID", abstractC2546c3.m11934T()).m15845a("Creative ID", StringUtils.isValidString(abstractC2546c3.getCreativeId()) ? abstractC2546c3.getCreativeId() : "None").m15845a("Ad Domain", StringUtils.isValidString(abstractC2546c3.m11962v()) ? abstractC2546c3.m11962v() : "None").m15845a("DSP Name", StringUtils.isValidString(abstractC2546c3.getDspName()) ? abstractC2546c3.getDspName() : "None").m15845a("DSP ID", StringUtils.isValidString(abstractC2546c3.getDspId()) ? abstractC2546c3.getDspId() : "None").m15845a("Server Parameters", abstractC2546c3.m13588l());
    }

    /* renamed from: a */
    public C2868z2 m15840a(AppLovinAdView appLovinAdView) {
        return m15845a("Size", appLovinAdView.getSize().getWidth() + "x" + appLovinAdView.getSize().getHeight()).m15845a("Alpha", Float.valueOf(appLovinAdView.getAlpha())).m15845a("Visibility", AbstractC2621j8.m12749a(appLovinAdView.getVisibility()));
    }

    /* renamed from: a */
    public C2868z2 m15843a(C2782l c2782l) {
        return m15845a("Muted", Boolean.valueOf(c2782l.m14700p0().isMuted()));
    }

    /* renamed from: a */
    public C2868z2 m15839a(Bundle bundle) {
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                m15845a(str, bundle.get(str));
            }
        }
        return this;
    }
}
