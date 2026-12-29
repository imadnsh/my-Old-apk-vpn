package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: cz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10543cz0 extends AbstractC11085gI1 {

    /* renamed from: f */
    public int f42960f;

    /* renamed from: g */
    public final /* synthetic */ Function2 f42961g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC8489yF f42962h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10543cz0(InterfaceC8489yF interfaceC8489yF, InterfaceC8489yF interfaceC8489yF2, Function2 function2) {
        super(interfaceC8489yF);
        this.f42961g = function2;
        this.f42962h = interfaceC8489yF2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f42960f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f42960f = 2;
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        this.f42960f = 1;
        AbstractC13426uh0.m34954S(obj);
        Function2 function2 = this.f42961g;
        AbstractC10379bz0.m10863o(function2, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        Cg2.m1340p(2, function2);
        return function2.invoke(this.f42962h, this);
    }
}
