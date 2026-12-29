package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: ka1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11773ka1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C12754qa1 f50993f;

    /* renamed from: g */
    public final /* synthetic */ C12757qb1 f50994g;

    /* renamed from: h */
    public final /* synthetic */ TE1 f50995h;

    /* renamed from: i */
    public final /* synthetic */ H91 f50996i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11773ka1(C12754qa1 c12754qa1, C12757qb1 c12757qb1, TE1 te1, H91 h91, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f50993f = c12754qa1;
        this.f50994g = c12757qb1;
        this.f50995h = te1;
        this.f50996i = h91;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11773ka1(this.f50993f, this.f50994g, this.f50995h, this.f50996i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C11773ka1 c11773ka1 = (C11773ka1) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c11773ka1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C13569va1 c13569va1 = (C13569va1) this.f50993f.f55671f;
        C12757qb1 c12757qb1 = this.f50994g;
        AbstractC10379bz0.m10865q(c12757qb1, "notificationReceivedEvent");
        C8201tt c8201tt = c13569va1.f59166k;
        C8815Da1 c8815Da1 = new C8815Da1(c12757qb1);
        c8201tt.getClass();
        C11829kt0 c11829kt0 = c8201tt.f58057a;
        if (c11829kt0 == null) {
            return Ti2.f14964a;
        }
        c8815Da1.invoke(c11829kt0);
        throw null;
    }
}
