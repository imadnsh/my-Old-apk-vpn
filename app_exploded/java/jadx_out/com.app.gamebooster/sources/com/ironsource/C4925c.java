package com.ironsource;

import com.ironsource.C5087k6;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C11574jI1;

/* renamed from: com.ironsource.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4925c implements InterfaceC5380v5<JSONObject> {

    /* renamed from: a */
    private final InterfaceC5194n6 f34568a;

    /* renamed from: b */
    private final String f34569b;

    /* renamed from: c */
    private final InterfaceC3546O7 f34570c;

    /* renamed from: d */
    private final Function1 f34571d;

    /* renamed from: e */
    private C3565P8 f34572e;

    public C4925c(InterfaceC5194n6 interfaceC5194n6, String str, InterfaceC3546O7 interfaceC3546O7, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC5194n6, C5087k6.c.f35392a);
        AbstractC10379bz0.m10865q(str, "destinationPath");
        AbstractC10379bz0.m10865q(interfaceC3546O7, "downloadManager");
        AbstractC10379bz0.m10865q(function1, "onFinish");
        this.f34568a = interfaceC5194n6;
        this.f34569b = str;
        this.f34570c = interfaceC3546O7;
        this.f34571d = function1;
        this.f34572e = new C3565P8(mo21261c(), C5126m4.f35743i);
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21258a(C3565P8 c3565p8) {
        AbstractC10379bz0.m10865q(c3565p8, "file");
        if (AbstractC10379bz0.m10859k(c3565p8.getName(), C5126m4.f35743i)) {
            try {
                mo21263i().invoke(new C11574jI1(m21257c(c3565p8)));
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                mo21263i().invoke(new C11574jI1(AbstractC13426uh0.m34972o(e)));
            }
        }
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: b */
    public void mo21260b(C3565P8 c3565p8) {
        AbstractC10379bz0.m10865q(c3565p8, "<set-?>");
        this.f34572e = c3565p8;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: c */
    public String mo21261c() {
        return this.f34569b;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: d */
    public InterfaceC5194n6 mo21262d() {
        return this.f34568a;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: i */
    public Function1 mo21263i() {
        return this.f34571d;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: k */
    public C3565P8 mo21264k() {
        return this.f34572e;
    }

    @Override // com.ironsource.InterfaceC5380v5
    /* renamed from: l */
    public InterfaceC3546O7 mo21265l() {
        return this.f34570c;
    }

    /* renamed from: c */
    private final JSONObject m21257c(C3565P8 c3565p8) {
        return IronSourceNetworkBridge.jsonObjectInit(IronSourceStorageUtils.readFile(c3565p8));
    }

    @Override // com.ironsource.InterfaceC5094kd
    /* renamed from: a */
    public void mo21259a(C3565P8 c3565p8, C3403G8 c3403g8) {
        AbstractC10379bz0.m10865q(c3403g8, "error");
        mo21263i().invoke(new C11574jI1(AbstractC13426uh0.m34972o(new Exception(AbstractC8323vk.m35202m("Unable to download abTestMap.json: ", c3403g8.m18425b())))));
    }
}
