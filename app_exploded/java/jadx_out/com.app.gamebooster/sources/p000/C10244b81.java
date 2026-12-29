package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: b81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10244b81 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Q51 f21672f;

    /* renamed from: g */
    public final /* synthetic */ String f21673g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10244b81(Q51 q51, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21672f = q51;
        this.f21673g = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10244b81(this.f21672f, this.f21673g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10244b81 c10244b81 = (C10244b81) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10244b81.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f21672f.invoke(this.f21673g);
        return Ti2.f14964a;
    }
}
