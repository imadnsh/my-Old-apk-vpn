package com.vungle.ads.internal.load;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.model.C6111u0;
import com.vungle.ads.internal.model.C6124w3;
import java.io.Serializable;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.load.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5984b implements Serializable {

    /* renamed from: a */
    public final C6124w3 f41885a;

    /* renamed from: b */
    public final C6111u0 f41886b;

    /* renamed from: c */
    public final VungleAdSize f41887c;

    /* renamed from: d */
    public final VungleCSBData f41888d;

    /* renamed from: e */
    public final String f41889e;

    public /* synthetic */ C5984b(C6124w3 c6124w3, C6111u0 c6111u0, VungleAdSize vungleAdSize) {
        this(c6124w3, c6111u0, vungleAdSize, null, null);
    }

    /* renamed from: a */
    public final C6111u0 m27825a() {
        return this.f41886b;
    }

    /* renamed from: b */
    public final VungleCSBData m27826b() {
        return this.f41888d;
    }

    /* renamed from: c */
    public final String m27827c() {
        return this.f41889e;
    }

    /* renamed from: d */
    public final C6124w3 m27828d() {
        return this.f41885a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5984b.class.equals(obj.getClass())) {
            C5984b c5984b = (C5984b) obj;
            if (!AbstractC10379bz0.m10859k(this.f41885a.m28047b(), c5984b.f41885a.m28047b()) || !AbstractC10379bz0.m10859k(this.f41887c, c5984b.f41887c) || !AbstractC10379bz0.m10859k(this.f41889e, c5984b.f41889e)) {
                return false;
            }
            C6111u0 c6111u0 = this.f41886b;
            if (c6111u0 != null) {
                if (!c6111u0.equals(c5984b.f41886b)) {
                    return false;
                }
            } else if (c5984b.f41886b != null) {
                return false;
            }
            VungleCSBData vungleCSBData = this.f41888d;
            VungleCSBData vungleCSBData2 = c5984b.f41888d;
            if (vungleCSBData != null) {
                return vungleCSBData.equals(vungleCSBData2);
            }
            if (vungleCSBData2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f41885a.f42219a.hashCode() * 31;
        VungleAdSize vungleAdSize = this.f41887c;
        int hashCode2 = (hashCode + (vungleAdSize != null ? vungleAdSize.hashCode() : 0)) * 31;
        C6111u0 c6111u0 = this.f41886b;
        int hashCode3 = (hashCode2 + (c6111u0 != null ? c6111u0.hashCode() : 0)) * 31;
        VungleCSBData vungleCSBData = this.f41888d;
        int hashCode4 = (hashCode3 + (vungleCSBData != null ? vungleCSBData.hashCode() : 0)) * 31;
        String str = this.f41889e;
        return hashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder m17298a = AbstractC3251l.m17298a("AdRequest{placementId='");
        m17298a.append(this.f41885a.f42219a);
        m17298a.append("', adMarkup=");
        m17298a.append(this.f41886b);
        m17298a.append(", requestAdSize=");
        m17298a.append(this.f41887c);
        m17298a.append(", csbData=");
        m17298a.append(this.f41888d);
        m17298a.append(", mediationPartnerName='");
        return AbstractC0804Lz.m4595l(this.f41889e, "'}", m17298a);
    }

    public C5984b(C6124w3 c6124w3, C6111u0 c6111u0, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData, String str) {
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        this.f41885a = c6124w3;
        this.f41886b = c6111u0;
        this.f41887c = vungleAdSize;
        this.f41888d = vungleCSBData;
        this.f41889e = str;
    }
}
