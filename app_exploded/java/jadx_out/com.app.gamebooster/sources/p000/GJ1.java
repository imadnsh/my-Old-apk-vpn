package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GJ1 implements Iterator {

    /* renamed from: a */
    public final Stack f4882a = new Stack();

    /* renamed from: b */
    public OP0 f4883b;

    public GJ1(AbstractC8331vs abstractC8331vs) {
        while (abstractC8331vs instanceof IJ1) {
            IJ1 ij1 = (IJ1) abstractC8331vs;
            this.f4882a.push(ij1);
            abstractC8331vs = ij1.f6301c;
        }
        this.f4883b = (OP0) abstractC8331vs;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final OP0 next() {
        OP0 op0;
        OP0 op02 = this.f4883b;
        if (op02 == null) {
            throw new NoSuchElementException();
        }
        while (true) {
            Stack stack = this.f4882a;
            if (!stack.isEmpty()) {
                Object obj = ((IJ1) stack.pop()).f6302d;
                while (obj instanceof IJ1) {
                    IJ1 ij1 = (IJ1) obj;
                    stack.push(ij1);
                    obj = ij1.f6301c;
                }
                op0 = (OP0) obj;
                if (op0.f10882b.length != 0) {
                    break;
                }
            } else {
                op0 = null;
                break;
            }
        }
        this.f4883b = op0;
        return op02;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4883b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
