package p000;

import com.adjust.sdk.Constants;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IJ1 extends AbstractC8331vs {

    /* renamed from: h */
    public static final int[] f6299h;

    /* renamed from: b */
    public final int f6300b;

    /* renamed from: c */
    public final AbstractC8331vs f6301c;

    /* renamed from: d */
    public final AbstractC8331vs f6302d;

    /* renamed from: e */
    public final int f6303e;

    /* renamed from: f */
    public final int f6304f;

    /* renamed from: g */
    public int f6305g = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 1;
        while (i > 0) {
            arrayList.add(Integer.valueOf(i));
            int i3 = i2 + i;
            i2 = i;
            i = i3;
        }
        arrayList.add(Integer.MAX_VALUE);
        f6299h = new int[arrayList.size()];
        int i4 = 0;
        while (true) {
            int[] iArr = f6299h;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            i4++;
        }
    }

    public IJ1(AbstractC8331vs abstractC8331vs, AbstractC8331vs abstractC8331vs2) {
        this.f6301c = abstractC8331vs;
        this.f6302d = abstractC8331vs2;
        int size = abstractC8331vs.size();
        this.f6303e = size;
        this.f6300b = abstractC8331vs2.size() + size;
        this.f6304f = Math.max(abstractC8331vs.mo3446j(), abstractC8331vs2.mo3446j()) + 1;
    }

    public final boolean equals(Object obj) {
        int mo3451q;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8331vs) {
            AbstractC8331vs abstractC8331vs = (AbstractC8331vs) obj;
            int size = abstractC8331vs.size();
            int i = this.f6300b;
            if (i == size) {
                if (i == 0) {
                    return true;
                }
                if (this.f6305g == 0 || (mo3451q = abstractC8331vs.mo3451q()) == 0 || this.f6305g == mo3451q) {
                    GJ1 gj1 = new GJ1(this);
                    OP0 next = gj1.next();
                    GJ1 gj12 = new GJ1(abstractC8331vs);
                    OP0 next2 = gj12.next();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int length = next.f10882b.length - i2;
                        int length2 = next2.f10882b.length - i3;
                        int min = Math.min(length, length2);
                        if (!(i2 == 0 ? next.m5199u(next2, i3, min) : next2.m5199u(next, i2, min))) {
                            break;
                        }
                        i4 += min;
                        if (i4 >= i) {
                            if (i4 == i) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (min == length) {
                            next = gj1.next();
                            i2 = 0;
                        } else {
                            i2 += min;
                        }
                        if (min == length2) {
                            next2 = gj12.next();
                            i3 = 0;
                        } else {
                            i3 += min;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: f */
    public final void mo3445f(int i, byte[] bArr, int i2, int i3) {
        int i4 = i + i3;
        AbstractC8331vs abstractC8331vs = this.f6301c;
        int i5 = this.f6303e;
        if (i4 <= i5) {
            abstractC8331vs.mo3445f(i, bArr, i2, i3);
            return;
        }
        AbstractC8331vs abstractC8331vs2 = this.f6302d;
        if (i >= i5) {
            abstractC8331vs2.mo3445f(i - i5, bArr, i2, i3);
            return;
        }
        int i6 = i5 - i;
        abstractC8331vs.mo3445f(i, bArr, i2, i6);
        abstractC8331vs2.mo3445f(0, bArr, i2 + i6, i3 - i6);
    }

    public final int hashCode() {
        int i = this.f6305g;
        if (i == 0) {
            int i2 = this.f6300b;
            i = mo3449n(i2, 0, i2);
            if (i == 0) {
                i = 1;
            }
            this.f6305g = i;
        }
        return i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new HJ1(this);
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: j */
    public final int mo3446j() {
        return this.f6304f;
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: k */
    public final boolean mo3447k() {
        return this.f6300b >= f6299h[this.f6304f];
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: l */
    public final boolean mo3448l() {
        int mo3450o = this.f6301c.mo3450o(0, 0, this.f6303e);
        AbstractC8331vs abstractC8331vs = this.f6302d;
        return abstractC8331vs.mo3450o(mo3450o, 0, abstractC8331vs.size()) == 0;
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: n */
    public final int mo3449n(int i, int i2, int i3) {
        int i4 = i2 + i3;
        AbstractC8331vs abstractC8331vs = this.f6301c;
        int i5 = this.f6303e;
        if (i4 <= i5) {
            return abstractC8331vs.mo3449n(i, i2, i3);
        }
        AbstractC8331vs abstractC8331vs2 = this.f6302d;
        if (i2 >= i5) {
            return abstractC8331vs2.mo3449n(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return abstractC8331vs2.mo3449n(abstractC8331vs.mo3449n(i, i2, i6), 0, i3 - i6);
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: o */
    public final int mo3450o(int i, int i2, int i3) {
        int i4 = i2 + i3;
        AbstractC8331vs abstractC8331vs = this.f6301c;
        int i5 = this.f6303e;
        if (i4 <= i5) {
            return abstractC8331vs.mo3450o(i, i2, i3);
        }
        AbstractC8331vs abstractC8331vs2 = this.f6302d;
        if (i2 >= i5) {
            return abstractC8331vs2.mo3450o(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return abstractC8331vs2.mo3450o(abstractC8331vs.mo3450o(i, i2, i6), 0, i3 - i6);
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: q */
    public final int mo3451q() {
        return this.f6305g;
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: r */
    public final String mo3452r() {
        byte[] bArr;
        int i = this.f6300b;
        if (i == 0) {
            bArr = AbstractC12499oy0.f54446a;
        } else {
            byte[] bArr2 = new byte[i];
            mo3445f(0, bArr2, 0, i);
            bArr = bArr2;
        }
        return new String(bArr, Constants.ENCODING);
    }

    @Override // p000.AbstractC8331vs
    public final int size() {
        return this.f6300b;
    }

    @Override // p000.AbstractC8331vs
    /* renamed from: t */
    public final void mo3453t(OutputStream outputStream, int i, int i2) {
        int i3 = i + i2;
        AbstractC8331vs abstractC8331vs = this.f6301c;
        int i4 = this.f6303e;
        if (i3 <= i4) {
            abstractC8331vs.mo3453t(outputStream, i, i2);
            return;
        }
        AbstractC8331vs abstractC8331vs2 = this.f6302d;
        if (i >= i4) {
            abstractC8331vs2.mo3453t(outputStream, i - i4, i2);
            return;
        }
        int i5 = i4 - i;
        abstractC8331vs.mo3453t(outputStream, i, i5);
        abstractC8331vs2.mo3453t(outputStream, 0, i2 - i5);
    }
}
