package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: dz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10706dz0 extends AbstractC0017AF {

    /* renamed from: f */
    public int f43722f;

    /* renamed from: g */
    public final /* synthetic */ Function2 f43723g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC8489yF f43724h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10706dz0(InterfaceC8489yF interfaceC8489yF, InterfaceC0481HG interfaceC0481HG, Function2 function2, InterfaceC8489yF interfaceC8489yF2) {
        super(interfaceC8489yF, interfaceC0481HG);
        this.f43723g = function2;
        this.f43724h = interfaceC8489yF2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f43722f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f43722f = 2;
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        this.f43722f = 1;
        AbstractC13426uh0.m34954S(obj);
        Function2 function2 = this.f43723g;
        AbstractC10379bz0.m10863o(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        Cg2.m1340p(2, function2);
        return function2.invoke(this.f43724h, this);
    }
}
