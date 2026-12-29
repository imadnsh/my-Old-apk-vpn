package p000;

import com.app.gamebooster.Utils;
import kotlin.jvm.functions.Function2;

/* renamed from: Gv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9020Gv0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f5355f;

    /* renamed from: g */
    public final /* synthetic */ C9128Iv0 f5356g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9020Gv0(C9128Iv0 c9128Iv0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f5356g = c9128Iv0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9020Gv0(this.f5356g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9020Gv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f5355f;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        do {
            C9128Iv0 c9128Iv0 = this.f5356g;
            if (c9128Iv0.f6694d != EnumC13305tv0.f58071c || !c9128Iv0.f6697g) {
                c9128Iv0.f6698h = false;
                c9128Iv0.f6703m = null;
                return Ti2.f14964a;
            }
            Utils.appCancelLoad();
            this.f5355f = 1;
        } while (FB1.m2152Y(100L, this) != enumC1281TG);
        return enumC1281TG;
    }
}
