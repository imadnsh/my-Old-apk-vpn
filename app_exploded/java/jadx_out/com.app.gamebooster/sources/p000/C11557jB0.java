package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: jB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11557jB0 implements InterfaceC13791wu0 {

    /* renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f49858b = AtomicIntegerFieldUpdater.newUpdater(C11557jB0.class, "_isCompleting$volatile");

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f49859c = AtomicReferenceFieldUpdater.newUpdater(C11557jB0.class, Object.class, "_rootCause$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f49860d = AtomicReferenceFieldUpdater.newUpdater(C11557jB0.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* renamed from: a */
    public final C12204n91 f49861a;

    public C11557jB0(C12204n91 c12204n91, Throwable th) {
        this.f49861a = c12204n91;
        this._rootCause$volatile = th;
    }

    /* renamed from: a */
    public final void m31447a(Throwable th) {
        Throwable m31448c = m31448c();
        if (m31448c == null) {
            f49859c.set(this, th);
            return;
        }
        if (th == m31448c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f49860d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p000.InterfaceC13791wu0
    /* renamed from: b */
    public final C12204n91 mo28790b() {
        return this.f49861a;
    }

    /* renamed from: c */
    public final Throwable m31448c() {
        return (Throwable) f49859c.get(this);
    }

    /* renamed from: d */
    public final boolean m31449d() {
        return m31448c() != null;
    }

    /* renamed from: e */
    public final ArrayList m31450e(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f49860d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable m31448c = m31448c();
        if (m31448c != null) {
            arrayList.add(0, m31448c);
        }
        if (th != null && !th.equals(m31448c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0677K8.f7681j);
        return arrayList;
    }

    @Override // p000.InterfaceC13791wu0
    public final boolean isActive() {
        return m31448c() == null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(m31449d());
        sb.append(", completing=");
        sb.append(f49858b.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(m31448c());
        sb.append(", exceptions=");
        sb.append(f49860d.get(this));
        sb.append(", list=");
        sb.append(this.f49861a);
        sb.append(']');
        return sb.toString();
    }
}
