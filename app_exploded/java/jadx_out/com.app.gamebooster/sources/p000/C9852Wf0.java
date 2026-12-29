package p000;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* renamed from: Wf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9852Wf0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f17092a;

    /* renamed from: b */
    public int f17093b;

    /* renamed from: c */
    public Object f17094c;

    /* renamed from: d */
    public final Object f17095d;

    public C9852Wf0(Object obj, Map map) {
        this.f17092a = 3;
        this.f17094c = obj;
        this.f17095d = map;
    }

    /* renamed from: a */
    public void m7982a() {
        Object invoke;
        B70 b70 = (B70) this.f17095d;
        if (this.f17093b == -2) {
            invoke = ((InterfaceC13254te0) b70.f868b).invoke();
        } else {
            Function1 function1 = (Function1) b70.f869c;
            Object obj = this.f17094c;
            AbstractC10379bz0.m10862n(obj);
            invoke = function1.invoke(obj);
        }
        this.f17094c = invoke;
        this.f17093b = invoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f17092a) {
            case 0:
                if (this.f17093b < 0) {
                    m7982a();
                }
                if (this.f17093b == 1) {
                }
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                if (this.f17093b < ((Map) this.f17095d).size()) {
                }
                break;
            default:
                U12 u12 = (U12) this.f17095d;
                Iterator it = (Iterator) this.f17094c;
                while (this.f17093b < u12.f15148b && it.hasNext()) {
                    it.next();
                    this.f17093b++;
                }
                if (this.f17093b >= u12.f15149c || !it.hasNext()) {
                }
                break;
        }
        return ((C12734qQ1) this.f17094c).hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f17092a) {
            case 0:
                if (this.f17093b < 0) {
                    m7982a();
                }
                if (this.f17093b == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f17094c;
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f17093b = -1;
                return obj;
            case 1:
                return ((C12734qQ1) this.f17094c).next();
            case 2:
                return ((C12734qQ1) this.f17094c).next();
            case 3:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f17094c;
                this.f17093b++;
                Object obj3 = ((Map) this.f17095d).get(obj2);
                if (obj3 == null) {
                    throw new ConcurrentModificationException(AbstractC9327Mm1.m4810q(obj2, "Hash code of an element (", ") has changed after it was added to the persistent set."));
                }
                this.f17094c = ((TO0) obj3).f14682b;
                return obj2;
            default:
                U12 u12 = (U12) this.f17095d;
                Iterator it = (Iterator) this.f17094c;
                while (this.f17093b < u12.f15148b && it.hasNext()) {
                    it.next();
                    this.f17093b++;
                }
                int i = this.f17093b;
                if (i >= u12.f15149c) {
                    throw new NoSuchElementException();
                }
                this.f17093b = i + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f17092a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.f17093b;
                if (i != -1) {
                    ((H31) this.f17095d).f5445b.m2077h(i);
                    this.f17093b = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.f17093b;
                if (i2 != -1) {
                    ((R31) this.f17095d).f12877b.m5531m(i2);
                    this.f17093b = -1;
                    return;
                }
                return;
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C9852Wf0(U12 u12) {
        this.f17092a = 4;
        this.f17095d = u12;
        this.f17094c = u12.f15147a.iterator();
    }

    public C9852Wf0(B70 b70) {
        this.f17092a = 0;
        this.f17095d = b70;
        this.f17093b = -2;
    }

    public C9852Wf0(R31 r31) {
        this.f17092a = 2;
        this.f17095d = r31;
        this.f17093b = -1;
        this.f17094c = AbstractC10379bz0.m10831N(new Q31(r31, this, null));
    }

    public C9852Wf0(H31 h31) {
        this.f17092a = 1;
        this.f17095d = h31;
        this.f17093b = -1;
        this.f17094c = AbstractC10379bz0.m10831N(new G31(h31, this, null));
    }
}
