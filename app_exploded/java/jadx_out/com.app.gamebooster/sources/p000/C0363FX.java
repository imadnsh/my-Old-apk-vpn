package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: FX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0363FX implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f4294a = 0;

    /* renamed from: b */
    public final Iterator f4295b;

    /* renamed from: c */
    public int f4296c;

    public C0363FX(Iterator it) {
        AbstractC10379bz0.m10865q(it, "iterator");
        this.f4295b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f4294a) {
            case 0:
                break;
            case 1:
                return this.f4295b.hasNext();
            default:
                return this.f4296c > 0 && this.f4295b.hasNext();
        }
        while (true) {
            int i = this.f4296c;
            it = this.f4295b;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.f4296c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f4294a) {
            case 0:
                break;
            case 1:
                int i = this.f4296c;
                this.f4296c = i + 1;
                if (i >= 0) {
                    return new C9018Gu0(i, this.f4295b.next());
                }
                Uv2.m7523p0();
                throw null;
            default:
                int i2 = this.f4296c;
                if (i2 == 0) {
                    throw new NoSuchElementException();
                }
                this.f4296c = i2 - 1;
                return this.f4295b.next();
        }
        while (true) {
            int i3 = this.f4296c;
            it = this.f4295b;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.f4296c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4294a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0363FX(C0434GX c0434gx, byte b) {
        this.f4296c = c0434gx.f5052c;
        this.f4295b = c0434gx.f5051b.iterator();
    }

    public C0363FX(C0434GX c0434gx) {
        this.f4295b = c0434gx.f5051b.iterator();
        this.f4296c = c0434gx.f5052c;
    }
}
