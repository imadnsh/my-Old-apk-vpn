package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: fj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10985fj1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45153f;

    /* renamed from: g */
    public final /* synthetic */ C11637jj1 f45154g;

    /* renamed from: h */
    public final /* synthetic */ long f45155h;

    /* renamed from: i */
    public final /* synthetic */ P32 f45156i;

    /* renamed from: j */
    public final /* synthetic */ EnumC12289nj1 f45157j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10985fj1(C11637jj1 c11637jj1, long j, Function1 function1, EnumC12289nj1 enumC12289nj1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45154g = c11637jj1;
        this.f45155h = j;
        this.f45156i = (P32) function1;
        this.f45157j = enumC12289nj1;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [P32, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10985fj1(this.f45154g, this.f45155h, this.f45156i, this.f45157j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10985fj1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [P32, kotlin.jvm.functions.Function1] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45153f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C6556fK c6556fK = new C6556fK(new C11474ij1(this.f45155h, null));
            C0714Kc c0714Kc = new C0714Kc((Function1) this.f45156i, this.f45154g, this.f45157j);
            this.f45153f = 1;
            if (c6556fK.collect(c0714Kc, this) == enumC1281TG) {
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
