package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: zz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14293zz0 extends AbstractC13434uj2 {

    /* renamed from: a */
    public int f62157a;

    /* renamed from: b */
    public Object f62158b;

    /* renamed from: c */
    public final /* synthetic */ int f62159c;

    /* renamed from: d */
    public final Iterator f62160d;

    /* renamed from: e */
    public final /* synthetic */ Object f62161e;

    public C14293zz0() {
        this.f62157a = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i = this.f62157a;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            return true;
        }
        if (m4582A == 2) {
            return false;
        }
        this.f62157a = 4;
        switch (this.f62159c) {
            case 0:
                do {
                    Iterator it = this.f62160d;
                    if (!it.hasNext()) {
                        this.f62157a = 3;
                        next = null;
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((InterfaceC9551Qq1) this.f62161e).apply(next));
            default:
                do {
                    Iterator it2 = this.f62160d;
                    if (!it2.hasNext()) {
                        this.f62157a = 3;
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                    }
                } while (!((C11268hS1) this.f62161e).f46303b.contains(next));
        }
        this.f62158b = next;
        if (this.f62157a == 3) {
            return false;
        }
        this.f62157a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f62157a = 2;
        Object obj = this.f62158b;
        this.f62158b = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C14293zz0(Iterator it, InterfaceC9551Qq1 interfaceC9551Qq1) {
        this();
        this.f62159c = 0;
        this.f62160d = it;
        this.f62161e = interfaceC9551Qq1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C14293zz0(C11268hS1 c11268hS1) {
        this();
        this.f62159c = 1;
        this.f62161e = c11268hS1;
        this.f62160d = c11268hS1.f46302a.iterator();
    }
}
