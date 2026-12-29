package com.ironsource;

import com.ironsource.InterfaceC3726Y8;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Ie */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3445Ie implements InterfaceC3726Y8, InterfaceC3726Y8.a {

    /* renamed from: a */
    private C3427He f28621a;

    /* renamed from: b */
    private boolean f28622b;

    @Override // com.ironsource.InterfaceC3726Y8
    /* renamed from: a */
    public C5133mb mo18648a() {
        C3427He c3427He = this.f28621a;
        if (c3427He != null) {
            return new C5133mb(c3427He);
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3726Y8
    /* renamed from: b */
    public C4996fa mo18650b() {
        C3427He c3427He = this.f28621a;
        if (c3427He != null) {
            return new C4996fa(c3427He);
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3726Y8
    /* renamed from: c */
    public boolean mo18651c() {
        return this.f28622b;
    }

    @Override // com.ironsource.InterfaceC3726Y8.a
    /* renamed from: d */
    public void mo18652d() {
        this.f28622b = true;
    }

    @Override // com.ironsource.InterfaceC3726Y8.a
    /* renamed from: a */
    public void mo18649a(C3427He c3427He) {
        AbstractC10379bz0.m10865q(c3427He, "sdkConfig");
        this.f28621a = c3427He;
    }
}
