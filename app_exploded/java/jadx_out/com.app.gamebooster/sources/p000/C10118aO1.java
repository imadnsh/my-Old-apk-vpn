package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: aO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10118aO1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f20032f;

    /* renamed from: g */
    public final /* synthetic */ C10444cO1 f20033g;

    /* renamed from: h */
    public final /* synthetic */ float f20034h;

    /* renamed from: i */
    public final /* synthetic */ float f20035i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10118aO1(C10444cO1 c10444cO1, float f, float f2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f20033g = c10444cO1;
        this.f20034h = f;
        this.f20035i = f2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10118aO1(this.f20033g, this.f20034h, this.f20035i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10118aO1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f20032f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C11912lO1 c11912lO1 = this.f20033g.f22491z;
            long floatToRawIntBits = (Float.floatToRawIntBits(this.f20034h) << 32) | (Float.floatToRawIntBits(this.f20035i) & 4294967295L);
            this.f20032f = 1;
            if (RN1.m6368a(c11912lO1, floatToRawIntBits, this) == enumC1281TG) {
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
