package com.vungle.ads.internal.model;

import com.adjust.sdk.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.C13488v12;
import p000.C1372Uh;
import p000.C8125sp;
import p000.C8916Ex0;
import p000.C9009Gp1;
import p000.I00;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7592lC;
import p000.InterfaceC9798Vf0;

/* renamed from: com.vungle.ads.internal.model.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6040g implements InterfaceC9798Vf0 {

    /* renamed from: a */
    public static final C6040g f41991a;

    /* renamed from: b */
    public static final /* synthetic */ C9009Gp1 f41992b;

    static {
        C6040g c6040g = new C6040g();
        f41991a = c6040g;
        C9009Gp1 c9009Gp1 = new C9009Gp1("com.vungle.ads.internal.model.AdPayload.AdUnit", c6040g, 30);
        c9009Gp1.m2796k("id", true);
        c9009Gp1.m2796k("ad_type", true);
        c9009Gp1.m2796k(FirebaseAnalytics.Param.AD_SOURCE, true);
        c9009Gp1.m2796k("expiry", true);
        c9009Gp1.m2796k("expiry_duration", true);
        c9009Gp1.m2796k("deeplink_url", true);
        c9009Gp1.m2796k("click_coordinates_enabled", true);
        c9009Gp1.m2796k("ad_load_optimization", true);
        c9009Gp1.m2796k("mediation_name", true);
        c9009Gp1.m2796k(Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH, true);
        c9009Gp1.m2796k("sleep", true);
        c9009Gp1.m2796k("error_code", true);
        c9009Gp1.m2796k("tpat", true);
        c9009Gp1.m2796k("vm_url", true);
        c9009Gp1.m2796k("vm_version", true);
        c9009Gp1.m2796k("ad_market_id", true);
        c9009Gp1.m2796k("notification", true);
        c9009Gp1.m2796k("load_ad", true);
        c9009Gp1.m2796k("viewability", true);
        c9009Gp1.m2796k("template_type", true);
        c9009Gp1.m2796k("template_settings", true);
        c9009Gp1.m2796k("creative_id", true);
        c9009Gp1.m2796k("app_id", true);
        c9009Gp1.m2796k("show_close", true);
        c9009Gp1.m2796k("show_close_incentivized", true);
        c9009Gp1.m2796k("ad_size", true);
        c9009Gp1.m2796k("webview_settings", true);
        c9009Gp1.m2796k("use_preloading", true);
        c9009Gp1.m2796k("max_download_retry_attempts", true);
        c9009Gp1.m2796k("embedded_browser_configs", true);
        f41992b = c9009Gp1;
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] childSerializers() {
        C13488v12 c13488v12 = C13488v12.f58779a;
        InterfaceC14014yF0 m10824G = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G2 = AbstractC10379bz0.m10824G(c13488v12);
        InterfaceC14014yF0 m10824G3 = AbstractC10379bz0.m10824G(c13488v12);
        C8916Ex0 c8916Ex0 = C8916Ex0.f3867a;
        InterfaceC14014yF0 m10824G4 = AbstractC10379bz0.m10824G(c8916Ex0);
        InterfaceC14014yF0 m10824G5 = AbstractC10379bz0.m10824G(c8916Ex0);
        InterfaceC14014yF0 m10824G6 = AbstractC10379bz0.m10824G(c13488v12);
        C8125sp c8125sp = C8125sp.f57232a;
        return new InterfaceC14014yF0[]{m10824G, m10824G2, m10824G3, m10824G4, m10824G5, m10824G6, AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(C6005a0.f41941a), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(new C1372Uh(c13488v12, 0)), AbstractC10379bz0.m10824G(new C1372Uh(c13488v12, 0)), AbstractC10379bz0.m10824G(C6011b0.f41952a), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(C6125x.f42222a), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c13488v12), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(C6022d.f41969a), AbstractC10379bz0.m10824G(C6046h0.f41997a), AbstractC10379bz0.m10824G(c8125sp), AbstractC10379bz0.m10824G(c8916Ex0), AbstractC10379bz0.m10824G(C6105t.f42180a)};
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // p000.InterfaceC14014yF0
    public final java.lang.Object deserialize(p000.InterfaceC0415GM r66) {
        /*
            Method dump skipped, instructions count: 1522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.C6040g.deserialize(GM):java.lang.Object");
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f41992b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C6050i c6050i = (C6050i) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c6050i, "value");
        C9009Gp1 c9009Gp1 = f41992b;
        InterfaceC7592lC mo3397c = i00.mo3397c(c9009Gp1);
        C6050i.m27901a(c6050i, mo3397c, c9009Gp1);
        mo3397c.mo3508b(c9009Gp1);
    }

    @Override // p000.InterfaceC9798Vf0
    public final InterfaceC14014yF0[] typeParametersSerializers() {
        return AbstractC11188gw2.f45938b;
    }
}
