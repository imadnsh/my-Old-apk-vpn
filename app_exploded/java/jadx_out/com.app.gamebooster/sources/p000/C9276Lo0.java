package p000;

import android.net.Network;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: Lo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9276Lo0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8953f;

    /* renamed from: g */
    public final /* synthetic */ List f8954g;

    /* renamed from: h */
    public final /* synthetic */ Network f8955h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9276Lo0(List list, Network network, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8954g = list;
        this.f8955h = network;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9276Lo0(this.f8954g, this.f8955h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9276Lo0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8953f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C9492Po0 c9492Po0 = C9492Po0.f11890a;
        this.f8953f = 1;
        Object m5706d = c9492Po0.m5706d(this.f8954g, this.f8955h, 1, this);
        return m5706d == enumC1281TG ? enumC1281TG : m5706d;
    }
}
