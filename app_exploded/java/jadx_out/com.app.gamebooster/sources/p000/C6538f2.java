package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: f2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6538f2 extends AbstractRunnableC6668h2 {
    @Override // p000.AbstractRunnableC6668h2
    /* renamed from: h */
    public final Object mo29276h(Object obj, Object obj2) {
        InterfaceC0245Di interfaceC0245Di = (InterfaceC0245Di) obj;
        ListenableFuture apply = interfaceC0245Di.apply(obj2);
        Cg2.m1288A(interfaceC0245Di, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", apply);
        return apply;
    }

    @Override // p000.AbstractRunnableC6668h2
    /* renamed from: i */
    public final void mo29277i(Object obj) {
        setFuture((ListenableFuture) obj);
    }
}
