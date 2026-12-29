package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Oy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9459Oy1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f11287f;

    /* renamed from: g */
    public final /* synthetic */ C9513Py1 f11288g;

    /* renamed from: h */
    public final /* synthetic */ String[] f11289h;

    /* renamed from: i */
    public final /* synthetic */ int f11290i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC10671dn1 f11291j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9459Oy1(C9513Py1 c9513Py1, String[] strArr, int i, InterfaceC10671dn1 interfaceC10671dn1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11288g = c9513Py1;
        this.f11289h = strArr;
        this.f11290i = i;
        this.f11291j = interfaceC10671dn1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9459Oy1(this.f11288g, this.f11289h, this.f11290i, this.f11291j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9459Oy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11287f;
        C9513Py1 c9513Py1 = this.f11288g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C1079QA c1079qa = c9513Py1.f12081n;
            this.f11287f = 1;
            if (c1079qa.m32633s(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        c9513Py1.f12074g.requestPermissions(this.f11289h, this.f11290i, this.f11291j);
        return Ti2.f14964a;
    }
}
