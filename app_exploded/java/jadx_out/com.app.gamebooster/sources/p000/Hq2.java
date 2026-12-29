package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Hq2 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Nq2 f6007f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6007f = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Hq2(this.f6007f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Hq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Nq2 nq2 = this.f6007f;
        if (nq2.f10471c.f51874f.f58302a.getValue() == EnumC11822kq2.f51184c) {
            long longValue = ((Number) nq2.f10473e.invoke()).longValue() - nq2.f10485q;
            nq2.f10472d.getClass();
            if (longValue > C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
