package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class G52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f4772f;

    /* renamed from: g */
    public final /* synthetic */ P32 f4773g;

    /* renamed from: h */
    public final /* synthetic */ C8851Dr1 f4774h;

    /* renamed from: i */
    public final /* synthetic */ C9765Up1 f4775i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public G52(InterfaceC9040He0 interfaceC9040He0, C8851Dr1 c8851Dr1, C9765Up1 c9765Up1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4773g = (P32) interfaceC9040He0;
        this.f4774h = c8851Dr1;
        this.f4775i = c9765Up1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new G52(this.f4773g, this.f4774h, this.f4775i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((G52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4772f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13089sd1 c13089sd1 = new C13089sd1(this.f4775i.f15746c);
            this.f4772f = 1;
            if (this.f4773g.invoke(this.f4774h, c13089sd1, this) == enumC1281TG) {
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
