package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: hP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11262hP1 implements InterfaceC6526eu, InterfaceC11425iP1, Rq2 {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f46259f = AtomicReferenceFieldUpdater.newUpdater(C11262hP1.class, Object.class, "state$volatile");

    /* renamed from: a */
    public final InterfaceC0481HG f46260a;

    /* renamed from: c */
    public Object f46262c;
    private volatile /* synthetic */ Object state$volatile = AbstractC10379bz0.f22182d;

    /* renamed from: b */
    public ArrayList f46261b = new ArrayList(2);

    /* renamed from: d */
    public int f46263d = -1;

    /* renamed from: e */
    public Object f46264e = AbstractC10379bz0.f22185g;

    public C11262hP1(InterfaceC0481HG interfaceC0481HG) {
        this.f46260a = interfaceC0481HG;
    }

    @Override // p000.InterfaceC6526eu
    /* renamed from: a */
    public final void mo28933a(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46259f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == AbstractC10379bz0.f22183e) {
                return;
            }
            C7894pV c7894pV = AbstractC10379bz0.f22184f;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c7894pV)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.f46261b;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C10936fP1) it.next()).m29426a();
            }
            this.f46264e = AbstractC10379bz0.f22185g;
            this.f46261b = null;
            return;
        }
    }

    @Override // p000.Rq2
    /* renamed from: b */
    public final void mo6479b(AbstractC10446cP1 abstractC10446cP1, int i) {
        this.f46262c = abstractC10446cP1;
        this.f46263d = i;
    }

    /* renamed from: c */
    public final Object m30053c(AbstractC0017AF abstractC0017AF) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46259f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        C10936fP1 c10936fP1 = (C10936fP1) obj;
        Object obj2 = this.f46264e;
        ArrayList arrayList = this.f46261b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C10936fP1 c10936fP12 = (C10936fP1) it.next();
                if (c10936fP12 != c10936fP1) {
                    c10936fP12.m29426a();
                }
            }
            atomicReferenceFieldUpdater.set(this, AbstractC10379bz0.f22183e);
            this.f46264e = AbstractC10379bz0.f22185g;
            this.f46261b = null;
        }
        Object invoke = c10936fP1.f44956c.invoke(c10936fP1.f44954a, c10936fP1.f44957d, obj2);
        InterfaceC1345UG interfaceC1345UG = c10936fP1.f44958e;
        return c10936fP1.f44957d == AbstractC10379bz0.f22186h ? ((Function1) interfaceC1345UG).invoke(abstractC0017AF) : ((Function2) interfaceC1345UG).invoke(invoke, abstractC0017AF);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m30054d(p000.AbstractC0017AF r11) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11262hP1.m30054d(AF):java.lang.Object");
    }

    /* renamed from: e */
    public final C10936fP1 m30055e(Object obj) {
        ArrayList arrayList = this.f46261b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C10936fP1) next).f44954a == obj) {
                obj2 = next;
                break;
            }
        }
        C10936fP1 c10936fP1 = (C10936fP1) obj2;
        if (c10936fP1 != null) {
            return c10936fP1;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* renamed from: f */
    public final void m30056f(C10936fP1 c10936fP1, boolean z) {
        Object obj = c10936fP1.f44954a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46259f;
        if (atomicReferenceFieldUpdater.get(this) instanceof C10936fP1) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.f46261b;
            AbstractC10379bz0.m10862n(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((C10936fP1) it.next()).f44954a == obj) {
                        throw new IllegalStateException(AbstractC8323vk.m35201l(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        c10936fP1.f44955b.invoke(obj, this, c10936fP1.f44957d);
        if (this.f46264e != AbstractC10379bz0.f22185g) {
            atomicReferenceFieldUpdater.set(this, c10936fP1);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.f46261b;
            AbstractC10379bz0.m10862n(arrayList2);
            arrayList2.add(c10936fP1);
        }
        c10936fP1.f44960g = this.f46262c;
        c10936fP1.f44961h = this.f46263d;
        this.f46262c = null;
        this.f46263d = -1;
    }

    /* renamed from: g */
    public final int m30057g(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46259f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof InterfaceC7640lu)) {
                if (AbstractC10379bz0.m10859k(obj3, AbstractC10379bz0.f22183e) || (obj3 instanceof C10936fP1)) {
                    return 3;
                }
                if (AbstractC10379bz0.m10859k(obj3, AbstractC10379bz0.f22184f)) {
                    return 2;
                }
                if (AbstractC10379bz0.m10859k(obj3, AbstractC10379bz0.f22182d)) {
                    List m7483R = Uv2.m7483R(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, m7483R)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList m34811g1 = AbstractC8207tz.m34811g1((Collection) obj3, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, m34811g1)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                return 1;
            }
            C10936fP1 m30055e = m30055e(obj);
            if (m30055e != null) {
                InterfaceC9040He0 interfaceC9040He0 = m30055e.f44959f;
                InterfaceC9040He0 interfaceC9040He02 = interfaceC9040He0 != null ? (InterfaceC9040He0) interfaceC9040He0.invoke(this, m30055e.f44957d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, m30055e)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                InterfaceC7640lu interfaceC7640lu = (InterfaceC7640lu) obj3;
                this.f46264e = obj2;
                C7894pV mo30167a = interfaceC7640lu.mo30167a(Ti2.f14964a, interfaceC9040He02);
                if (mo30167a == null) {
                    this.f46264e = AbstractC10379bz0.f22185g;
                    return 2;
                }
                interfaceC7640lu.mo30171q(mo30167a);
                return 0;
            }
            continue;
        }
    }
}
