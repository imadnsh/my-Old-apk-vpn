package com.vungle.ads.internal;

import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.load.InterfaceC5983a;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5979l implements InitializationListener {

    /* renamed from: a */
    public final /* synthetic */ AbstractC6295u f41878a;

    /* renamed from: b */
    public final /* synthetic */ String f41879b;

    /* renamed from: c */
    public final /* synthetic */ String f41880c;

    /* renamed from: d */
    public final /* synthetic */ VungleCSBData f41881d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC5983a f41882e;

    public C5979l(AbstractC6295u abstractC6295u, InterfaceC5983a interfaceC5983a, String str, String str2, VungleCSBData vungleCSBData) {
        this.f41878a = abstractC6295u;
        this.f41879b = str;
        this.f41880c = str2;
        this.f41881d = vungleCSBData;
        this.f41882e = interfaceC5983a;
    }

    @Override // com.vungle.ads.InitializationListener
    public final void onError(VungleError vungleError) {
        AbstractC10379bz0.m10865q(vungleError, "vungleError");
        this.f41882e.onFailure(vungleError);
    }

    @Override // com.vungle.ads.InitializationListener
    public final void onSuccess() {
        this.f41878a.m28396b(this.f41879b, this.f41880c, this.f41881d, this.f41882e);
    }
}
