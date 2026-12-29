package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;

/* renamed from: i41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11374i41 implements InterfaceC7640lu, Rq2 {

    /* renamed from: a */
    public final C7770nu f46864a;

    /* renamed from: b */
    public final /* synthetic */ C11537j41 f46865b;

    public C11374i41(C11537j41 c11537j41, C7770nu c7770nu) {
        this.f46865b = c11537j41;
        this.f46864a = c7770nu;
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: a */
    public final C7894pV mo30167a(Object obj, InterfaceC9040He0 interfaceC9040He0) {
        C11537j41 c11537j41 = this.f46865b;
        C8490yG c8490yG = new C8490yG(c11537j41, this);
        C7894pV m32856E = this.f46864a.m32856E((Ti2) obj, c8490yG);
        if (m32856E != null) {
            C11537j41.f49756h.set(c11537j41, null);
        }
        return m32856E;
    }

    @Override // p000.Rq2
    /* renamed from: b */
    public final void mo6479b(AbstractC10446cP1 abstractC10446cP1, int i) {
        this.f46864a.mo6479b(abstractC10446cP1, i);
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: f */
    public final void mo30168f(Object obj, Function1 function1) {
        this.f46864a.mo30168f((Ti2) obj, function1);
    }

    @Override // p000.InterfaceC8489yF
    /* renamed from: getContext */
    public final InterfaceC0481HG get$context() {
        return this.f46864a.f53604e;
    }

    @Override // p000.InterfaceC7640lu
    public final boolean isActive() {
        return this.f46864a.isActive();
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: j */
    public final boolean mo30169j(Throwable th) {
        return this.f46864a.mo30169j(th);
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: o */
    public final void mo30170o(Object obj, InterfaceC9040He0 interfaceC9040He0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C11537j41.f49756h;
        C11537j41 c11537j41 = this.f46865b;
        atomicReferenceFieldUpdater.set(c11537j41, null);
        this.f46864a.mo30168f(Ti2.f14964a, new C11599jV0(3, c11537j41, this));
    }

    @Override // p000.InterfaceC7640lu
    /* renamed from: q */
    public final void mo30171q(Object obj) {
        this.f46864a.mo30171q(obj);
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        this.f46864a.resumeWith(obj);
    }
}
