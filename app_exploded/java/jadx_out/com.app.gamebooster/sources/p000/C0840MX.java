package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: MX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0840MX implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f9386a;

    /* renamed from: b */
    public final Iterator f9387b;

    /* renamed from: c */
    public int f9388c;

    /* renamed from: d */
    public Object f9389d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC12571pQ1 f9390e;

    public C0840MX(U70 u70) {
        this.f9386a = 1;
        this.f9390e = u70;
        this.f9387b = u70.f15208a.iterator();
        this.f9388c = -1;
    }

    /* renamed from: a */
    public void m4739a() {
        Object next;
        U70 u70 = (U70) this.f9390e;
        do {
            Iterator it = this.f9387b;
            if (!it.hasNext()) {
                this.f9388c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) u70.f15210c.invoke(next)).booleanValue() != u70.f15209b);
        this.f9389d = next;
        this.f9388c = 1;
    }

    /* renamed from: b */
    public void m4740b() {
        Iterator it = this.f9387b;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((C0904NX) this.f9390e).f10235c.invoke(next)).booleanValue()) {
                this.f9388c = 1;
                this.f9389d = next;
                return;
            }
        }
        this.f9388c = 0;
    }

    /* renamed from: c */
    public void m4741c() {
        Object next;
        do {
            Iterator it = this.f9387b;
            if (!it.hasNext()) {
                this.f9388c = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((C0904NX) this.f9390e).f10235c.invoke(next)).booleanValue());
        this.f9389d = next;
        this.f9388c = 1;
    }

    /* renamed from: d */
    public boolean m4742d() {
        Iterator it;
        Iterator it2 = (Iterator) this.f9389d;
        if (it2 != null && it2.hasNext()) {
            this.f9388c = 1;
            return true;
        }
        do {
            Iterator it3 = this.f9387b;
            if (!it3.hasNext()) {
                this.f9388c = 2;
                this.f9389d = null;
                return false;
            }
            Object next = it3.next();
            U80 u80 = (U80) this.f9390e;
            it = (Iterator) u80.f15231c.invoke(u80.f15230b.invoke(next));
        } while (!it.hasNext());
        this.f9389d = it;
        this.f9388c = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f9386a) {
            case 0:
                if (this.f9388c == -1) {
                    m4741c();
                }
                return this.f9388c == 1 || this.f9387b.hasNext();
            case 1:
                if (this.f9388c == -1) {
                    m4739a();
                }
                return this.f9388c == 1;
            case 2:
                int i = this.f9388c;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return m4742d();
            default:
                if (this.f9388c == -1) {
                    m4740b();
                }
                return this.f9388c == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f9386a) {
            case 0:
                if (this.f9388c == -1) {
                    m4741c();
                }
                if (this.f9388c != 1) {
                    return this.f9387b.next();
                }
                Object obj = this.f9389d;
                this.f9389d = null;
                this.f9388c = 0;
                return obj;
            case 1:
                if (this.f9388c == -1) {
                    m4739a();
                }
                if (this.f9388c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f9389d;
                this.f9389d = null;
                this.f9388c = -1;
                return obj2;
            case 2:
                int i = this.f9388c;
                if (i == 2) {
                    throw new NoSuchElementException();
                }
                if (i == 0 && !m4742d()) {
                    throw new NoSuchElementException();
                }
                this.f9388c = 0;
                Iterator it = (Iterator) this.f9389d;
                AbstractC10379bz0.m10862n(it);
                return it.next();
            default:
                if (this.f9388c == -1) {
                    m4740b();
                }
                if (this.f9388c == 0) {
                    throw new NoSuchElementException();
                }
                Object obj3 = this.f9389d;
                this.f9389d = null;
                this.f9388c = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f9386a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0840MX(U80 u80) {
        this.f9386a = 2;
        this.f9390e = u80;
        this.f9387b = u80.f15229a.iterator();
    }

    public C0840MX(C0904NX c0904nx, byte b) {
        this.f9386a = 3;
        this.f9390e = c0904nx;
        this.f9387b = c0904nx.f10234b.iterator();
        this.f9388c = -1;
    }

    public C0840MX(C0904NX c0904nx) {
        this.f9386a = 0;
        this.f9390e = c0904nx;
        this.f9387b = c0904nx.f10234b.iterator();
        this.f9388c = -1;
    }
}
