package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: K */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C0667K extends AbstractRunnableC0805M {
    @Override // p000.AbstractRunnableC0805M
    /* renamed from: h */
    public final Object mo3943h(Object obj, Throwable th) {
        InterfaceC0245Di interfaceC0245Di = (InterfaceC0245Di) obj;
        ListenableFuture apply = interfaceC0245Di.apply(th);
        Cg2.m1288A(interfaceC0245Di, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", apply);
        return apply;
    }

    @Override // p000.AbstractRunnableC0805M
    /* renamed from: i */
    public final void mo3944i(Object obj) {
        setFuture((ListenableFuture) obj);
    }
}
