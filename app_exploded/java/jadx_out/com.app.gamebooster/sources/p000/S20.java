package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S20 {

    /* renamed from: a */
    public final AtomicReference f13595a = new AtomicReference(C10522cs0.f42856b);

    /* renamed from: b */
    public C7473jU f13596b = new C7473jU(5, false);

    /* renamed from: a */
    public final ListenableFuture m6603a(InterfaceC0048Ai interfaceC0048Ai, Executor executor) {
        interfaceC0048Ai.getClass();
        executor.getClass();
        R20 r20 = new R20(Q20.f12160a);
        r20.f12867b = executor;
        r20.f12866a = this;
        C11197gz2 c11197gz2 = new C11197gz2(13, r20, interfaceC0048Ai);
        C12083mS1 c12083mS1 = new C12083mS1();
        ListenableFuture listenableFuture = (ListenableFuture) this.f13595a.getAndSet(c12083mS1);
        Ye2 ye2 = new Ye2();
        ye2.f18740b = new Xe2(ye2, c11197gz2);
        listenableFuture.addListener(ye2, r20);
        ListenableFuture m33870e = AbstractC12931rf0.m33870e(ye2);
        RunnableC8319vg runnableC8319vg = new RunnableC8319vg(ye2, c12083mS1, listenableFuture, m33870e, r20, 5);
        EnumC1490WT enumC1490WT = EnumC1490WT.f16950a;
        m33870e.addListener(runnableC8319vg, enumC1490WT);
        ye2.addListener(runnableC8319vg, enumC1490WT);
        return m33870e;
    }
}
