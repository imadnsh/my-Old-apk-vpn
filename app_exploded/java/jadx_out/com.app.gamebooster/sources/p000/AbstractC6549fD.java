package p000;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: fD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6549fD {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44819a = AtomicReferenceFieldUpdater.newUpdater(AbstractC6549fD.class, Object.class, "_next$volatile");

    /* renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f44820b = AtomicReferenceFieldUpdater.newUpdater(AbstractC6549fD.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC6549fD(AbstractC10446cP1 abstractC10446cP1) {
        this._prev$volatile = abstractC10446cP1;
    }

    /* renamed from: b */
    public final void m29399b() {
        f44820b.set(this, null);
    }

    /* renamed from: c */
    public final AbstractC6549fD m29400c() {
        Object obj = f44819a.get(this);
        if (obj == AbstractC13032sC2.f56798b) {
            return null;
        }
        return (AbstractC6549fD) obj;
    }

    /* renamed from: d */
    public abstract boolean mo11035d();

    /* renamed from: e */
    public final void m29401e() {
        AbstractC6549fD m29400c;
        if (m29400c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f44820b;
            AbstractC6549fD abstractC6549fD = (AbstractC6549fD) atomicReferenceFieldUpdater.get(this);
            while (abstractC6549fD != null && abstractC6549fD.mo11035d()) {
                abstractC6549fD = (AbstractC6549fD) atomicReferenceFieldUpdater.get(abstractC6549fD);
            }
            AbstractC6549fD m29400c2 = m29400c();
            AbstractC10379bz0.m10862n(m29400c2);
            while (m29400c2.mo11035d() && (m29400c = m29400c2.m29400c()) != null) {
                m29400c2 = m29400c;
            }
            while (true) {
                Object obj = atomicReferenceFieldUpdater.get(m29400c2);
                AbstractC6549fD abstractC6549fD2 = ((AbstractC6549fD) obj) == null ? null : abstractC6549fD;
                while (!atomicReferenceFieldUpdater.compareAndSet(m29400c2, obj, abstractC6549fD2)) {
                    if (atomicReferenceFieldUpdater.get(m29400c2) != obj) {
                        break;
                    }
                }
            }
            if (abstractC6549fD != null) {
                f44819a.set(abstractC6549fD, m29400c2);
            }
            if (!m29400c2.mo11035d() || m29400c2.m29400c() == null) {
                if (abstractC6549fD == null || !abstractC6549fD.mo11035d()) {
                    return;
                }
            }
        }
    }
}
