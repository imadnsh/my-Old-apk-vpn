package com.vungle.ads.internal.presenter;

import android.content.Context;
import com.vungle.ads.internal.C6251r0;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.p022ui.view.C6330j;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.presenter.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6212e extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42401a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6212e(C6235u c6235u) {
        super(0);
        this.f42401a = c6235u;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C6330j c6330j;
        C6071m0 c6071m0;
        c6330j = this.f42401a.f42440a;
        Context context = c6330j.getContext();
        AbstractC10379bz0.m10864p(context, "adWidget.context");
        c6071m0 = this.f42401a.f42441b;
        return new C6251r0(context, c6071m0);
    }
}
