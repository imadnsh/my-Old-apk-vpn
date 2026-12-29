package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: sa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13079sa0 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f57060f = 1;

    /* renamed from: g */
    public int f57061g;

    /* renamed from: h */
    public /* synthetic */ A90 f57062h;

    /* renamed from: i */
    public /* synthetic */ Object f57063i;

    /* renamed from: j */
    public final /* synthetic */ P32 f57064j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13079sa0(InterfaceC8489yF interfaceC8489yF, InterfaceC9094Ie0 interfaceC9094Ie0) {
        super(3, interfaceC8489yF);
        this.f57064j = (P32) interfaceC9094Ie0;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Ie0, P32] */
    /* JADX WARN: Type inference failed for: r1v1, types: [He0, P32] */
    /* JADX WARN: Type inference failed for: r1v2, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        A90 a90 = (A90) obj;
        switch (this.f57060f) {
            case 0:
                C13079sa0 c13079sa0 = new C13079sa0((InterfaceC8489yF) obj3, (InterfaceC9094Ie0) this.f57064j);
                c13079sa0.f57062h = a90;
                c13079sa0.f57063i = (Object[]) obj2;
                return c13079sa0.invokeSuspend(Ti2.f14964a);
            case 1:
                C13079sa0 c13079sa02 = new C13079sa0((InterfaceC9040He0) this.f57064j, (InterfaceC8489yF) obj3);
                c13079sa02.f57062h = a90;
                c13079sa02.f57063i = (Object[]) obj2;
                return c13079sa02.invokeSuspend(Ti2.f14964a);
            default:
                C13079sa0 c13079sa03 = new C13079sa0((Function2) this.f57064j, (InterfaceC8489yF) obj3);
                c13079sa03.f57062h = a90;
                c13079sa03.f57063i = obj2;
                return c13079sa03.invokeSuspend(Ti2.f14964a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [Ie0, P32] */
    /* JADX WARN: Type inference failed for: r3v4, types: [He0, P32] */
    /* JADX WARN: Type inference failed for: r3v7, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        A90 a90;
        A90 a902;
        A90 a903;
        switch (this.f57060f) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                int i = this.f57061g;
                if (i == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    a90 = this.f57062h;
                    Object[] objArr = (Object[]) this.f57063i;
                    Object obj2 = objArr[0];
                    Object obj3 = objArr[1];
                    Object obj4 = objArr[2];
                    this.f57062h = a90;
                    this.f57061g = 1;
                    obj = this.f57064j.invoke(obj2, obj3, obj4, this);
                    if (obj == enumC1281TG) {
                        return enumC1281TG;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                        return Ti2.f14964a;
                    }
                    a90 = this.f57062h;
                    AbstractC13426uh0.m34954S(obj);
                }
                this.f57062h = null;
                this.f57061g = 2;
                if (a90.emit(obj, this) == enumC1281TG) {
                    return enumC1281TG;
                }
                return Ti2.f14964a;
            case 1:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                int i2 = this.f57061g;
                if (i2 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    a902 = this.f57062h;
                    Object[] objArr2 = (Object[]) this.f57063i;
                    Object obj5 = objArr2[0];
                    Object obj6 = objArr2[1];
                    this.f57062h = a902;
                    this.f57061g = 1;
                    obj = this.f57064j.invoke(obj5, obj6, this);
                    if (obj == enumC1281TG2) {
                        return enumC1281TG2;
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                        return Ti2.f14964a;
                    }
                    a902 = this.f57062h;
                    AbstractC13426uh0.m34954S(obj);
                }
                this.f57062h = null;
                this.f57061g = 2;
                if (a902.emit(obj, this) == enumC1281TG2) {
                    return enumC1281TG2;
                }
                return Ti2.f14964a;
            default:
                EnumC1281TG enumC1281TG3 = EnumC1281TG.f14601a;
                int i3 = this.f57061g;
                if (i3 == 0) {
                    AbstractC13426uh0.m34954S(obj);
                    a903 = this.f57062h;
                    Object obj7 = this.f57063i;
                    this.f57062h = a903;
                    this.f57061g = 1;
                    obj = this.f57064j.invoke(obj7, this);
                    if (obj == enumC1281TG3) {
                        return enumC1281TG3;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                        return Ti2.f14964a;
                    }
                    a903 = this.f57062h;
                    AbstractC13426uh0.m34954S(obj);
                }
                this.f57062h = null;
                this.f57061g = 2;
                if (a903.emit(obj, this) == enumC1281TG3) {
                    return enumC1281TG3;
                }
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13079sa0(InterfaceC9040He0 interfaceC9040He0, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f57064j = (P32) interfaceC9040He0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13079sa0(Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f57064j = (P32) function2;
    }
}
