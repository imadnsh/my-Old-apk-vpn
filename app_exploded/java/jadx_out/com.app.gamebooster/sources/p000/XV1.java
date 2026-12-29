package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XV1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17710f;

    /* renamed from: g */
    public /* synthetic */ Object f17711g;

    /* renamed from: h */
    public final /* synthetic */ C10297bW1 f17712h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XV1(C10297bW1 c10297bW1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17712h = c10297bW1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        XV1 xv1 = new XV1(this.f17712h, interfaceC8489yF);
        xv1.f17711g = obj;
        return xv1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((XV1) create((InterfaceC9981Yp1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17710f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9981Yp1 interfaceC9981Yp1 = (InterfaceC9981Yp1) this.f17711g;
            C10297bW1 c10297bW1 = this.f17712h;
            C0527Hy c0527Hy = new C0527Hy(c10297bW1, null, 1);
            TV1 tv1 = new TV1(c10297bW1, 2);
            this.f17710f = 1;
            if (AbstractC10402c62.m10987d(interfaceC9981Yp1, null, c0527Hy, tv1, this, 3) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
