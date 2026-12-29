package p000;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: yv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14119yv0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9128Iv0 f61501f;

    /* renamed from: g */
    public final /* synthetic */ C6552fG f61502g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14119yv0(C9128Iv0 c9128Iv0, C6552fG c6552fG, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61501f = c9128Iv0;
        this.f61502g = c6552fG;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14119yv0(this.f61501f, this.f61502g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C14119yv0 c14119yv0 = (C14119yv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c14119yv0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9128Iv0 c9128Iv0 = this.f61501f;
        EnumC13305tv0 enumC13305tv0 = c9128Iv0.f6694d;
        ArrayList arrayList = c9128Iv0.f6696f;
        int ordinal = enumC13305tv0.ordinal();
        C6552fG c6552fG = this.f61502g;
        if (ordinal == 0) {
            c6552fG.invoke();
        } else if (ordinal == 1) {
            arrayList.add(c6552fG);
            c9128Iv0.f6697g = true;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(c6552fG);
            c9128Iv0.f6697g = true;
            if (!c9128Iv0.f6698h) {
                c9128Iv0.f6698h = true;
                c9128Iv0.f6703m = AbstractC13263th0.m34687G(c9128Iv0.f6693c, null, null, new C9020Gv0(c9128Iv0, null), 3);
            }
        }
        return Ti2.f14964a;
    }
}
