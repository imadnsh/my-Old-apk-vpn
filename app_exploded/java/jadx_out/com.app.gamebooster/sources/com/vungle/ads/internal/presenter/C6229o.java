package com.vungle.ads.internal.presenter;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.presenter.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6229o extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ String f42431a;

    /* renamed from: b */
    public final /* synthetic */ String f42432b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6229o(String str, String str2) {
        super(0);
        this.f42431a = str;
        this.f42432b = str2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        StringBuilder m17298a = AbstractC3251l.m17298a("Blocked sub-frame MRAID command: ");
        m17298a.append(this.f42431a);
        m17298a.append(' ');
        m17298a.append(this.f42432b);
        return m17298a.toString();
    }
}
