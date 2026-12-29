package p000;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

/* renamed from: vs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8331vs implements Iterable {

    /* renamed from: a */
    public static final OP0 f59375a = new OP0(new byte[0]);

    /* renamed from: a */
    public static AbstractC8331vs m35226a(Iterator it, int i) {
        if (i == 1) {
            return (AbstractC8331vs) it.next();
        }
        int i2 = i >>> 1;
        return m35226a(it, i2).m35228b(m35226a(it, i - i2));
    }

    /* renamed from: m */
    public static C8200ts m35227m() {
        return new C8200ts();
    }

    /* renamed from: b */
    public final AbstractC8331vs m35228b(AbstractC8331vs abstractC8331vs) {
        int size = size();
        int size2 = abstractC8331vs.size();
        if (size + size2 >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append("+");
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = IJ1.f6299h;
        IJ1 ij1 = this instanceof IJ1 ? (IJ1) this : null;
        if (abstractC8331vs.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC8331vs;
        }
        int size3 = abstractC8331vs.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC8331vs.size();
            byte[] bArr = new byte[size4 + size5];
            m35229d(0, bArr, 0, size4);
            abstractC8331vs.m35229d(0, bArr, size4, size5);
            return new OP0(bArr);
        }
        if (ij1 != null) {
            AbstractC8331vs abstractC8331vs2 = ij1.f6302d;
            if (abstractC8331vs.size() + abstractC8331vs2.size() < 128) {
                int size6 = abstractC8331vs2.size();
                int size7 = abstractC8331vs.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC8331vs2.m35229d(0, bArr2, 0, size6);
                abstractC8331vs.m35229d(0, bArr2, size6, size7);
                return new IJ1(ij1.f6301c, new OP0(bArr2));
            }
        }
        if (ij1 != null) {
            AbstractC8331vs abstractC8331vs3 = ij1.f6302d;
            AbstractC8331vs abstractC8331vs4 = ij1.f6301c;
            if (abstractC8331vs4.mo3446j() > abstractC8331vs3.mo3446j() && ij1.f6304f > abstractC8331vs.mo3446j()) {
                return new IJ1(abstractC8331vs4, new IJ1(abstractC8331vs3, abstractC8331vs));
            }
        }
        if (size3 >= IJ1.f6299h[Math.max(mo3446j(), abstractC8331vs.mo3446j()) + 1]) {
            return new IJ1(this, abstractC8331vs);
        }
        Q71 q71 = new Q71(28);
        q71.m5900k(this);
        q71.m5900k(abstractC8331vs);
        Stack stack = (Stack) q71.f12243a;
        AbstractC8331vs abstractC8331vs5 = (AbstractC8331vs) stack.pop();
        while (!stack.isEmpty()) {
            abstractC8331vs5 = new IJ1((AbstractC8331vs) stack.pop(), abstractC8331vs5);
        }
        return abstractC8331vs5;
    }

    /* renamed from: d */
    public final void m35229d(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i3 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i3);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i4 = i + i3;
        if (i4 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i4);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i5 = i2 + i3;
        if (i5 <= bArr.length) {
            if (i3 > 0) {
                mo3445f(i, bArr, i2, i3);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i5);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    /* renamed from: f */
    public abstract void mo3445f(int i, byte[] bArr, int i2, int i3);

    /* renamed from: j */
    public abstract int mo3446j();

    /* renamed from: k */
    public abstract boolean mo3447k();

    /* renamed from: l */
    public abstract boolean mo3448l();

    /* renamed from: n */
    public abstract int mo3449n(int i, int i2, int i3);

    /* renamed from: o */
    public abstract int mo3450o(int i, int i2, int i3);

    /* renamed from: q */
    public abstract int mo3451q();

    /* renamed from: r */
    public abstract String mo3452r();

    /* renamed from: s */
    public final String m35230s() {
        try {
            return mo3452r();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public abstract int size();

    /* renamed from: t */
    public abstract void mo3453t(OutputStream outputStream, int i, int i2);

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
