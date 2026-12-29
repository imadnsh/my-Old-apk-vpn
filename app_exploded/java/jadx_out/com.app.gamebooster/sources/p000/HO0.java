package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HO0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final CharSequence f5692a;

    /* renamed from: b */
    public int f5693b;

    /* renamed from: c */
    public int f5694c;

    /* renamed from: d */
    public int f5695d;

    /* renamed from: e */
    public int f5696e;

    public HO0(CharSequence charSequence) {
        AbstractC10379bz0.m10865q(charSequence, "string");
        this.f5692a = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.f5693b;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.f5696e < 0) {
            this.f5693b = 2;
            return false;
        }
        CharSequence charSequence = this.f5692a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i4 = this.f5694c; i4 < length2; i4++) {
            char charAt = charSequence.charAt(i4);
            if (charAt == '\n' || charAt == '\r') {
                i = (charAt == '\r' && (i2 = i4 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.f5693b = 1;
                this.f5696e = i;
                this.f5695d = length;
                return true;
            }
        }
        i = -1;
        this.f5693b = 1;
        this.f5696e = i;
        this.f5695d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5693b = 0;
        int i = this.f5695d;
        int i2 = this.f5694c;
        this.f5694c = this.f5696e + i;
        return this.f5692a.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
