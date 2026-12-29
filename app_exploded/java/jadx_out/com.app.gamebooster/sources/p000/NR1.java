package p000;

import androidx.glance.session.SessionWorker;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NR1 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f10131f;

    /* renamed from: g */
    public final /* synthetic */ SessionWorker f10132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NR1(SessionWorker sessionWorker, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10132g = sessionWorker;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        NR1 nr1 = new NR1(this.f10132g, interfaceC8489yF);
        nr1.f10131f = obj;
        return nr1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NR1) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C13551vR1 c13551vR1 = (C13551vR1) this.f10131f;
        return (C1437Vg) c13551vR1.f59059a.get(this.f10132g.f21149e);
    }
}
