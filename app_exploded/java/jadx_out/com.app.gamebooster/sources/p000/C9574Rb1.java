package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Rb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9574Rb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ TE1 f13228f;

    /* renamed from: g */
    public final /* synthetic */ C12920rb1 f13229g;

    /* renamed from: h */
    public final /* synthetic */ int f13230h;

    /* renamed from: i */
    public final /* synthetic */ boolean f13231i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9574Rb1(TE1 te1, C12920rb1 c12920rb1, int i, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13228f = te1;
        this.f13229g = c12920rb1;
        this.f13230h = i;
        this.f13231i = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9574Rb1(this.f13228f, this.f13229g, this.f13230h, this.f13231i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9574Rb1 c9574Rb1 = (C9574Rb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9574Rb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f13228f.f14597a = C12920rb1.m33840a(this.f13229g, this.f13230h, this.f13231i);
        return Ti2.f14964a;
    }
}
