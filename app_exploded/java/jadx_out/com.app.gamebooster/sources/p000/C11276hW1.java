package p000;

import java.util.Iterator;

/* renamed from: hW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11276hW1 implements InterfaceC0477HC, Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final C11113gW1 f46331a;

    /* renamed from: b */
    public final int f46332b;

    /* renamed from: c */
    public final int f46333c;

    public C11276hW1(C11113gW1 c11113gW1, int i, int i2) {
        this.f46331a = c11113gW1;
        this.f46332b = i;
        this.f46333c = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11276hW1)) {
            return false;
        }
        C11276hW1 c11276hW1 = (C11276hW1) obj;
        return c11276hW1.f46332b == this.f46332b && c11276hW1.f46333c == this.f46333c && AbstractC10379bz0.m10859k(c11276hW1.f46331a, this.f46331a);
    }

    public final int hashCode() {
        return (this.f46331a.hashCode() * 31) + this.f46332b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C11113gW1 c11113gW1 = this.f46331a;
        if (c11113gW1.f45634h != this.f46333c) {
            AbstractC11439iW1.m30314f();
        }
        int i = this.f46332b;
        c11113gW1.m29794l(i);
        return new C9318Mi0(c11113gW1, i + 1, c11113gW1.f45627a[(i * 5) + 3] + i);
    }
}
