package p000;

import java.text.CharacterIterator;

/* renamed from: bw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1984bw implements CharacterIterator {

    /* renamed from: a */
    public final CharSequence f22160a;

    /* renamed from: b */
    public final int f22161b;

    /* renamed from: c */
    public int f22162c = 0;

    public C1984bw(int i, CharSequence charSequence) {
        this.f22160a = charSequence;
        this.f22161b = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.f22162c;
        if (i == this.f22161b) {
            return (char) 65535;
        }
        return this.f22160a.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f22162c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f22161b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f22162c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.f22161b;
        if (i == 0) {
            this.f22162c = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f22162c = i2;
        return this.f22160a.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.f22162c + 1;
        this.f22162c = i;
        int i2 = this.f22161b;
        if (i < i2) {
            return this.f22160a.charAt(i);
        }
        this.f22162c = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.f22162c;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f22162c = i2;
        return this.f22160a.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.f22161b || i < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f22162c = i;
        return current();
    }
}
