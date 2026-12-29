package com.vungle.ads.internal.p022ui;

import android.content.Intent;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.ui.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6301c extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f42630a;

    /* renamed from: b */
    public final /* synthetic */ int f42631b;

    /* renamed from: c */
    public final /* synthetic */ Intent f42632c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6301c(int i, int i2, Intent intent) {
        super(0);
        this.f42630a = i;
        this.f42631b = i2;
        this.f42632c = intent;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("onActivityResult: ");
        m17298a.append(this.f42630a);
        m17298a.append(", ");
        m17298a.append(this.f42631b);
        m17298a.append(", ");
        m17298a.append(this.f42632c);
        return m17298a.toString();
    }
}
