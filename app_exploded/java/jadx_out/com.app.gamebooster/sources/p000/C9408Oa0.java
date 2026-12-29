package p000;

import java.util.ArrayList;
import kotlin.jvm.functions.Function2;

/* renamed from: Oa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9408Oa0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10976f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9672Sx0 f10977g;

    /* renamed from: h */
    public final /* synthetic */ V31 f10978h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9408Oa0(InterfaceC9672Sx0 interfaceC9672Sx0, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10977g = interfaceC9672Sx0;
        this.f10978h = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9408Oa0(this.f10977g, this.f10978h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9408Oa0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10976f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        ArrayList arrayList = new ArrayList();
        C12577pT1 c12577pT1 = ((C13167t31) this.f10977g).f57524a;
        C8029rW c8029rW = new C8029rW(arrayList, this.f10978h, 1);
        this.f10976f = 1;
        c12577pT1.collect(c8029rW, this);
        return enumC1281TG;
    }
}
