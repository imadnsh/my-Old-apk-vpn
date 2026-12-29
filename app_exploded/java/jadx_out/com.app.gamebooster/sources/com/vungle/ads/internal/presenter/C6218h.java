package com.vungle.ads.internal.presenter;

import com.vungle.ads.MraidTemplateError;
import p000.EI0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.presenter.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6218h extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ C6235u f42408a;

    /* renamed from: b */
    public final /* synthetic */ MraidTemplateError f42409b;

    /* renamed from: c */
    public final /* synthetic */ boolean f42410c;

    /* renamed from: d */
    public final /* synthetic */ String f42411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6218h(C6235u c6235u, MraidTemplateError mraidTemplateError, boolean z, String str) {
        super(0);
        this.f42408a = c6235u;
        this.f42409b = mraidTemplateError;
        this.f42410c = z;
        this.f42411d = str;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        this.f42408a.m28263a(this.f42409b, this.f42410c, this.f42411d);
        return Ti2.f14964a;
    }
}
