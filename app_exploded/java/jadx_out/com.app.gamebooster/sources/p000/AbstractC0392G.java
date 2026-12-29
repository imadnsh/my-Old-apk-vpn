package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: G */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC0392G implements InterfaceC8521yh {

    /* renamed from: a */
    public final /* synthetic */ int f4716a;

    /* renamed from: b */
    public Object f4717b;

    /* renamed from: c */
    public Object f4718c;

    /* renamed from: d */
    public Object f4719d;

    public /* synthetic */ AbstractC0392G() {
        this.f4716a = 0;
    }

    /* renamed from: a */
    public A32 m2469a() {
        AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) this.f4717b;
        abstractC13372uJ1.assertNotMainThread();
        return ((AtomicBoolean) this.f4718c).compareAndSet(false, true) ? (A32) ((C13497v42) this.f4719d).getValue() : abstractC13372uJ1.compileStatement(mo2471i());
    }

    /* renamed from: b */
    public void m2470b() {
        ((ArrayList) this.f4718c).clear();
        this.f4719d = this.f4717b;
        mo2473k();
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: h */
    public Object mo243h() {
        return this.f4719d;
    }

    /* renamed from: i */
    public abstract String mo2471i();

    /* renamed from: j */
    public abstract C9576Rc0 mo2472j();

    /* renamed from: k */
    public abstract void mo2473k();

    /* renamed from: l */
    public void m2474l(A32 a32) {
        AbstractC10379bz0.m10865q(a32, "statement");
        if (a32 == ((A32) ((C13497v42) this.f4719d).getValue())) {
            ((AtomicBoolean) this.f4718c).set(false);
        }
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: n */
    public void mo248n(Object obj) {
        ((ArrayList) this.f4718c).add(this.f4719d);
        this.f4719d = obj;
    }

    @Override // p000.InterfaceC8521yh
    /* renamed from: r */
    public void mo252r() {
        this.f4719d = ((ArrayList) this.f4718c).remove(r0.size() - 1);
    }

    public String toString() {
        switch (this.f4716a) {
            case 2:
                return getClass().getSimpleName() + ": " + mo2472j();
            default:
                return super.toString();
        }
    }

    public AbstractC0392G(InterfaceC12681q41 interfaceC12681q41, QU1 qu1, IX1 ix1) {
        this.f4716a = 2;
        this.f4717b = interfaceC12681q41;
        this.f4718c = qu1;
        this.f4719d = ix1;
    }

    public AbstractC0392G(AbstractC13372uJ1 abstractC13372uJ1) {
        this.f4716a = 3;
        AbstractC10379bz0.m10865q(abstractC13372uJ1, "database");
        this.f4717b = abstractC13372uJ1;
        this.f4718c = new AtomicBoolean(false);
        this.f4719d = AbstractC13019s81.m34078U(new C7684ma(this, 24));
    }

    public AbstractC0392G(Object obj) {
        this.f4716a = 1;
        this.f4717b = obj;
        this.f4718c = new ArrayList();
        this.f4719d = obj;
    }
}
