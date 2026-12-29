package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.vungle.ads.internal.presenter.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6204a {

    /* renamed from: a */
    public final InterfaceC6206b f42380a;

    /* renamed from: b */
    public C6124w3 f42381b;

    /* renamed from: c */
    public boolean f42382c;

    public C6204a(InterfaceC6206b interfaceC6206b, C6124w3 c6124w3) {
        this.f42380a = interfaceC6206b;
        this.f42381b = c6124w3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public final void m28227a(String str, String str2, String str3) {
        C6124w3 c6124w3;
        InterfaceC6206b interfaceC6206b;
        InterfaceC6206b interfaceC6206b2;
        InterfaceC6206b interfaceC6206b3;
        InterfaceC6206b interfaceC6206b4;
        AbstractC10379bz0.m10865q(str, "s");
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m34593k = AbstractC13186t92.m34593k("s=", str, ", value=", str2, ", id=");
        m34593k.append(str3);
        AbstractC6363v.m28583a("AdEventListener", m34593k.toString());
        switch (str.hashCode()) {
            case -1912374177:
                if (str.equals("successfulView") && (c6124w3 = this.f42381b) != null && c6124w3.m28055j() && !this.f42382c) {
                    this.f42382c = true;
                    InterfaceC6206b interfaceC6206b5 = this.f42380a;
                    if (interfaceC6206b5 != null) {
                        interfaceC6206b5.onAdRewarded(str3);
                        break;
                    }
                }
                break;
            case -1627831289:
                if (str.equals("adViewed") && (interfaceC6206b = this.f42380a) != null) {
                    interfaceC6206b.onAdImpression(str3);
                    break;
                }
                break;
            case 100571:
                if (str.equals("end") && (interfaceC6206b2 = this.f42380a) != null) {
                    interfaceC6206b2.onAdEnd(str3);
                    break;
                }
                break;
            case 3417674:
                if (str.equals("open")) {
                    if (!AbstractC10379bz0.m10859k(str2, "adClick")) {
                        if (AbstractC10379bz0.m10859k(str2, "adLeftApplication") && (interfaceC6206b3 = this.f42380a) != null) {
                            interfaceC6206b3.onAdLeftApplication(str3);
                            break;
                        }
                    } else {
                        InterfaceC6206b interfaceC6206b6 = this.f42380a;
                        if (interfaceC6206b6 != null) {
                            interfaceC6206b6.onAdClick(str3);
                            break;
                        }
                    }
                }
                break;
            case 109757538:
                if (str.equals("start") && (interfaceC6206b4 = this.f42380a) != null) {
                    interfaceC6206b4.onAdStart(str3);
                    break;
                }
                break;
        }
    }

    /* renamed from: a */
    public final void m28226a(VungleError vungleError, String str) {
        AbstractC10379bz0.m10865q(vungleError, "error");
        InterfaceC6206b interfaceC6206b = this.f42380a;
        if (interfaceC6206b != null) {
            interfaceC6206b.onFailure(vungleError);
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("AdEventListener", "AdEventListener#PlayAdCallback " + str, vungleError);
        }
    }
}
