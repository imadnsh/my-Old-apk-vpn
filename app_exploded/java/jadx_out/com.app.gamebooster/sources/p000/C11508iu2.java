package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function2;

/* renamed from: iu2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11508iu2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f49630f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC10711e02 f49631g;

    /* renamed from: h */
    public final /* synthetic */ X11 f49632h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11508iu2(InterfaceC10711e02 interfaceC10711e02, X11 x11, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f49631g = interfaceC10711e02;
        this.f49632h = x11;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11508iu2(this.f49631g, this.f49632h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C11508iu2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f49630f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0748L9 c0748l9 = new C0748L9(this.f49632h, 6);
            this.f49630f = 1;
            if (this.f49631g.collect(c0748l9, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        throw new KotlinNothingValueException();
    }
}
