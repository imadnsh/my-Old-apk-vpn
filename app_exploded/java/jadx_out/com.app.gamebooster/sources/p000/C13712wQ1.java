package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: wQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13712wQ1 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f59725a;

    /* renamed from: b */
    public final Object f59726b;

    /* renamed from: c */
    public boolean f59727c = true;

    public /* synthetic */ C13712wQ1(Object obj, int i) {
        this.f59725a = i;
        this.f59726b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f59725a) {
        }
        return this.f59727c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f59725a) {
            case 0:
                if (!this.f59727c) {
                    throw new NoSuchElementException();
                }
                this.f59727c = false;
                return this.f59726b;
            case 1:
                if (!this.f59727c) {
                    throw new NoSuchElementException();
                }
                this.f59727c = false;
                return this.f59726b;
            default:
                if (!this.f59727c) {
                    throw new NoSuchElementException();
                }
                this.f59727c = false;
                return ((C12603pe1) this.f59726b).f54951a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f59725a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
