package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: qQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12734qQ1 extends AbstractC12897rQ1 implements Iterator, InterfaceC8489yF, InterfaceC13687wE0 {

    /* renamed from: a */
    public int f55514a;

    /* renamed from: b */
    public Object f55515b;

    /* renamed from: c */
    public Iterator f55516c;

    /* renamed from: d */
    public InterfaceC8489yF f55517d;

    @Override // p000.AbstractC12897rQ1
    /* renamed from: b */
    public final void mo33531b(InterfaceC8489yF interfaceC8489yF, Object obj) {
        this.f55515b = obj;
        this.f55514a = 3;
        this.f55517d = interfaceC8489yF;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC10379bz0.m10865q(interfaceC8489yF, "frame");
    }

    /* renamed from: c */
    public final RuntimeException m33532c() {
        int i = this.f55514a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f55514a);
    }

    @Override // p000.InterfaceC8489yF
    /* renamed from: getContext */
    public final InterfaceC0481HG get$context() {
        return C12505p00.f54523a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.f55514a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw m33532c();
                }
                Iterator it = this.f55516c;
                AbstractC10379bz0.m10862n(it);
                if (it.hasNext()) {
                    this.f55514a = 2;
                    return true;
                }
                this.f55516c = null;
            }
            this.f55514a = 5;
            InterfaceC8489yF interfaceC8489yF = this.f55517d;
            AbstractC10379bz0.m10862n(interfaceC8489yF);
            this.f55517d = null;
            interfaceC8489yF.resumeWith(Ti2.f14964a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f55514a;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.f55514a = 1;
            Iterator it = this.f55516c;
            AbstractC10379bz0.m10862n(it);
            return it.next();
        }
        if (i != 3) {
            throw m33532c();
        }
        this.f55514a = 0;
        Object obj = this.f55515b;
        this.f55515b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p000.InterfaceC8489yF
    public final void resumeWith(Object obj) {
        AbstractC13426uh0.m34954S(obj);
        this.f55514a = 4;
    }
}
