package p000;

import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U12 implements InterfaceC12571pQ1, InterfaceC0773LX {

    /* renamed from: a */
    public final InterfaceC12571pQ1 f15147a;

    /* renamed from: b */
    public final int f15148b;

    /* renamed from: c */
    public final int f15149c;

    public U12(InterfaceC12571pQ1 interfaceC12571pQ1, int i, int i2) {
        AbstractC10379bz0.m10865q(interfaceC12571pQ1, "sequence");
        this.f15147a = interfaceC12571pQ1;
        this.f15148b = i;
        this.f15149c = i2;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "startIndex should be non-negative, but is ").toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i2, "endIndex should be non-negative, but is ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(GD0.m2524f(i2, "endIndex should be not less than startIndex, but was ", i, " < ").toString());
        }
    }

    @Override // p000.InterfaceC0773LX
    /* renamed from: a */
    public final InterfaceC12571pQ1 mo2654a(int i) {
        int i2 = this.f15149c;
        int i3 = this.f15148b;
        return i >= i2 - i3 ? C13809x00.f60063a : new U12(this.f15147a, i3 + i, i2);
    }

    @Override // p000.InterfaceC0773LX
    /* renamed from: b */
    public final InterfaceC12571pQ1 mo2655b(int i) {
        int i2 = this.f15149c;
        int i3 = this.f15148b;
        return i >= i2 - i3 ? this : new U12(this.f15147a, i3, i + i3);
    }

    @Override // p000.InterfaceC12571pQ1
    public final Iterator iterator() {
        return new C9852Wf0(this);
    }
}
