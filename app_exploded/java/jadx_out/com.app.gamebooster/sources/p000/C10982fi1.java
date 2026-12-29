package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: fi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10982fi1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ boolean f45131f;

    /* renamed from: g */
    public final /* synthetic */ V31 f45132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10982fi1(boolean z, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45131f = z;
        this.f45132g = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10982fi1(this.f45131f, this.f45132g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10982fi1 c10982fi1 = (C10982fi1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10982fi1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        if (!this.f45131f) {
            this.f45132g.setValue(null);
        }
        return Ti2.f14964a;
    }
}
