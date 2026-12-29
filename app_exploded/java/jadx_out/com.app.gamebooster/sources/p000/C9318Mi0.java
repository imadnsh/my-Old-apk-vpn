package p000;

import java.util.Iterator;

/* renamed from: Mi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9318Mi0 implements Iterator, InterfaceC13687wE0 {

    /* renamed from: a */
    public final C11113gW1 f9567a;

    /* renamed from: b */
    public final int f9568b;

    /* renamed from: c */
    public int f9569c;

    /* renamed from: d */
    public final int f9570d;

    public C9318Mi0(C11113gW1 c11113gW1, int i, int i2) {
        this.f9567a = c11113gW1;
        this.f9568b = i2;
        this.f9569c = i;
        this.f9570d = c11113gW1.f45634h;
        if (c11113gW1.f45633g) {
            AbstractC11439iW1.m30314f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9569c < this.f9568b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C11113gW1 c11113gW1 = this.f9567a;
        int i = c11113gW1.f45634h;
        int i2 = this.f9570d;
        if (i != i2) {
            AbstractC11439iW1.m30314f();
        }
        int i3 = this.f9569c;
        this.f9569c = AbstractC11439iW1.m30309a(i3, c11113gW1.f45627a) + i3;
        return new C11276hW1(c11113gW1, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
