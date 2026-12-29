package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FY1 implements Iterator {

    /* renamed from: b */
    public String f4300b;

    /* renamed from: c */
    public final CharSequence f4301c;

    /* renamed from: d */
    public final AbstractC1651Yv f4302d;

    /* renamed from: e */
    public final boolean f4303e;

    /* renamed from: g */
    public int f4305g;

    /* renamed from: h */
    public final /* synthetic */ C13316ty2 f4306h;

    /* renamed from: a */
    public int f4299a = 2;

    /* renamed from: f */
    public int f4304f = 0;

    public FY1(C13316ty2 c13316ty2, C1253Sp c1253Sp, CharSequence charSequence) {
        this.f4306h = c13316ty2;
        this.f4302d = (AbstractC1651Yv) c1253Sp.f14143d;
        this.f4303e = c1253Sp.f14142c;
        this.f4305g = c1253Sp.f14141b;
        this.f4301c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        String str;
        CharSequence charSequence;
        AbstractC1651Yv abstractC1651Yv;
        int i2 = this.f4299a;
        if (i2 == 4) {
            throw new IllegalStateException();
        }
        int m4582A = AbstractC0804Lz.m4582A(i2);
        if (m4582A == 0) {
            return true;
        }
        if (m4582A == 2) {
            return false;
        }
        this.f4299a = 4;
        int i3 = this.f4304f;
        while (true) {
            i = this.f4304f;
            if (i == -1) {
                this.f4299a = 3;
                str = null;
                break;
            }
            C1717Zv c1717Zv = (C1717Zv) this.f4306h.f58126a;
            CharSequence charSequence2 = this.f4301c;
            int length = charSequence2.length();
            Cg2.m1289B(i, length);
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                }
                if (c1717Zv.mo8730a(charSequence2.charAt(i))) {
                    break;
                }
                i++;
            }
            charSequence = this.f4301c;
            if (i == -1) {
                i = charSequence.length();
                this.f4304f = -1;
            } else {
                this.f4304f = i + 1;
            }
            int i4 = this.f4304f;
            if (i4 == i3) {
                int i5 = i4 + 1;
                this.f4304f = i5;
                if (i5 > charSequence.length()) {
                    this.f4304f = -1;
                }
            } else {
                while (true) {
                    abstractC1651Yv = this.f4302d;
                    if (i3 >= i || !abstractC1651Yv.mo8730a(charSequence.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                while (i > i3 && abstractC1651Yv.mo8730a(charSequence.charAt(i - 1))) {
                    i--;
                }
                if (!this.f4303e || i3 != i) {
                    break;
                }
                i3 = this.f4304f;
            }
        }
        int i6 = this.f4305g;
        if (i6 == 1) {
            i = charSequence.length();
            this.f4304f = -1;
            while (i > i3 && abstractC1651Yv.mo8730a(charSequence.charAt(i - 1))) {
                i--;
            }
        } else {
            this.f4305g = i6 - 1;
        }
        str = charSequence.subSequence(i3, i).toString();
        this.f4300b = str;
        if (this.f4299a == 3) {
            return false;
        }
        this.f4299a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f4299a = 2;
        String str = this.f4300b;
        this.f4300b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
