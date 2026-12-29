package p000;

import android.content.Intent;
import kotlin.jvm.functions.Function2;

/* renamed from: Fy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8973Fy1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f4667f;

    /* renamed from: g */
    public final /* synthetic */ C9513Py1 f4668g;

    /* renamed from: h */
    public final /* synthetic */ int f4669h;

    /* renamed from: i */
    public final /* synthetic */ int f4670i;

    /* renamed from: j */
    public final /* synthetic */ Intent f4671j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8973Fy1(C9513Py1 c9513Py1, int i, int i2, Intent intent, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4668g = c9513Py1;
        this.f4669h = i;
        this.f4670i = i2;
        this.f4671j = intent;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8973Fy1(this.f4668g, this.f4669h, this.f4670i, this.f4671j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8973Fy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4667f;
        C9513Py1 c9513Py1 = this.f4668g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1079QA c1079qa = c9513Py1.f12081n;
            this.f4667f = 1;
            if (c1079qa.m32633s(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        boolean z = HA1.f5544a;
        Ti2 ti2 = Ti2.f14964a;
        Intent intent = this.f4671j;
        int i2 = this.f4670i;
        int i3 = this.f4669h;
        if (z || c9513Py1.f12074g.getReactInstanceManager().m32602e() != null) {
            c9513Py1.f12074g.onActivityResult(i3, i2, intent);
            return ti2;
        }
        c9513Py1.f12074g.getReactInstanceManager().f52988r.add(new C8919Ey1(c9513Py1, i3, i2, intent));
        return ti2;
    }
}
