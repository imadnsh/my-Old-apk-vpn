package com.vungle.ads.internal.ilrd.provider;

import p000.C12890rN0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.ilrd.provider.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5968c extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ LevelPlayImpressionSubscriber f41865a;

    /* renamed from: b */
    public final /* synthetic */ C12890rN0 f41866b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5968c(LevelPlayImpressionSubscriber levelPlayImpressionSubscriber, C12890rN0 c12890rN0) {
        super(0);
        this.f41865a = levelPlayImpressionSubscriber;
        this.f41866b = c12890rN0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        return LevelPlayImpressionSubscriber.m27816a(this.f41865a, this.f41866b);
    }
}
