package p000;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: Jy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9189Jy1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f7538f;

    /* renamed from: g */
    public final /* synthetic */ C9513Py1 f7539g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9189Jy1(C9513Py1 c9513Py1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7539g = c9513Py1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9189Jy1(this.f7539g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9189Jy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7538f;
        C9513Py1 c9513Py1 = this.f7539g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1079QA c1079qa = c9513Py1.f12081n;
            this.f7538f = 1;
            if (c1079qa.m32633s(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        Iterator it = c9513Py1.f12075h.iterator();
        while (it.hasNext()) {
            ((InterfaceC9567Qy1) it.next()).getClass();
        }
        c9513Py1.m5789b();
        c9513Py1.f12074g.onPause();
        return Ti2.f14964a;
    }
}
