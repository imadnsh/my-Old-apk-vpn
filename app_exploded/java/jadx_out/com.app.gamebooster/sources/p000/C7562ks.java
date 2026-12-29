package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: ks */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7562ks implements Iterator {

    /* renamed from: a */
    public final /* synthetic */ int f51190a = 3;

    /* renamed from: b */
    public int f51191b = 0;

    /* renamed from: c */
    public final int f51192c;

    /* renamed from: d */
    public final /* synthetic */ Iterable f51193d;

    public C7562ks(C8065rs c8065rs) {
        this.f51193d = c8065rs;
        this.f51192c = c8065rs.size();
    }

    /* renamed from: a */
    public byte m32084a() {
        try {
            byte[] bArr = ((OP0) this.f51193d).f10882b;
            int i = this.f51191b;
            this.f51191b = i + 1;
            return bArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f51190a) {
            case 0:
                if (this.f51191b < this.f51192c) {
                }
                break;
            case 1:
                if (this.f51191b < this.f51192c) {
                }
                break;
            case 2:
                if (this.f51191b < this.f51192c) {
                }
                break;
            default:
                if (this.f51191b < this.f51192c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f51190a) {
            case 0:
                int i = this.f51191b;
                if (i >= this.f51192c) {
                    throw new NoSuchElementException();
                }
                this.f51191b = i + 1;
                return Byte.valueOf(((C7985qs) this.f51193d).mo32335j(i));
            case 1:
                int i2 = this.f51191b;
                if (i2 >= this.f51192c) {
                    throw new NoSuchElementException();
                }
                this.f51191b = i2 + 1;
                return Byte.valueOf(((C8065rs) this.f51193d).mo32546l(i2));
            case 2:
                int i3 = this.f51191b;
                if (i3 >= this.f51192c) {
                    throw new NoSuchElementException();
                }
                this.f51191b = i3 + 1;
                return Byte.valueOf(((C8129ss) this.f51193d).mo32839k(i3));
            default:
                return Byte.valueOf(m32084a());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f51190a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C7562ks(C8129ss c8129ss) {
        this.f51193d = c8129ss;
        this.f51192c = c8129ss.size();
    }

    public C7562ks(C7985qs c7985qs) {
        this.f51193d = c7985qs;
        this.f51192c = c7985qs.size();
    }

    public C7562ks(OP0 op0) {
        this.f51193d = op0;
        this.f51192c = op0.f10882b.length;
    }
}
