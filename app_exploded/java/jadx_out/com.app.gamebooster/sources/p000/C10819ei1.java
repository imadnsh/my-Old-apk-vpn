package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ei1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10819ei1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ V31 f44309f;

    /* renamed from: g */
    public final /* synthetic */ V31 f44310g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10819ei1(V31 v31, V31 v312, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44309f = v31;
        this.f44310g = v312;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10819ei1(this.f44309f, this.f44310g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10819ei1 c10819ei1 = (C10819ei1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10819ei1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        V31 v31 = this.f44309f;
        if (((EnumC10884f40) v31.getValue()) != null) {
            this.f44310g.setValue((EnumC10884f40) v31.getValue());
        }
        return Ti2.f14964a;
    }
}
