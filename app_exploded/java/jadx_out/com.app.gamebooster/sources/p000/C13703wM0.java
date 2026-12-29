package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: wM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13703wM0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C13866xM0 f59672f;

    /* renamed from: g */
    public final /* synthetic */ int f59673g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13703wM0(C13866xM0 c13866xM0, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59672f = c13866xM0;
        this.f59673g = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13703wM0(this.f59672f, this.f59673g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C13703wM0 c13703wM0 = (C13703wM0) create((FN1) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c13703wM0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f59672f.m35745k(this.f59673g);
        return Ti2.f14964a;
    }
}
