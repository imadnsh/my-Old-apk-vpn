package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: lB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C11883lB0 extends C10319bf0 implements InterfaceC9040He0 {

    /* renamed from: b */
    public static final C11883lB0 f51400b = new C11883lB0(3, C12209nB0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C12209nB0 c12209nB0 = (C12209nB0) obj;
        InterfaceC11425iP1 interfaceC11425iP1 = (InterfaceC11425iP1) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C12209nB0.f53001a;
        c12209nB0.getClass();
        while (true) {
            Object obj4 = C12209nB0.f53001a.get(c12209nB0);
            if (!(obj4 instanceof InterfaceC13791wu0)) {
                if (!(obj4 instanceof C1339UA)) {
                    obj4 = AbstractC0677K8.m4006C0(obj4);
                }
                ((C11262hP1) interfaceC11425iP1).f46264e = obj4;
            } else if (c12209nB0.m32629c0(obj4) >= 0) {
                ((C11262hP1) interfaceC11425iP1).f46262c = AbstractC13426uh0.m34938B(c12209nB0, true, new C11720kB0(c12209nB0, interfaceC11425iP1));
                break;
            }
        }
        return Ti2.f14964a;
    }
}
