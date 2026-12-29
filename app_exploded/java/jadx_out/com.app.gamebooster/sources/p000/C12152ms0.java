package p000;

import java.util.List;

/* renamed from: ms0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12152ms0 extends AbstractC7581l1 {

    /* renamed from: a */
    public final AbstractC0669K1 f52799a;

    /* renamed from: b */
    public final int f52800b;

    /* renamed from: c */
    public final int f52801c;

    public C12152ms0(AbstractC0669K1 abstractC0669K1, int i, int i2) {
        this.f52799a = abstractC0669K1;
        this.f52800b = i;
        AbstractC13100sh0.m34373v(i, i2, abstractC0669K1.size());
        this.f52801c = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC13100sh0.m34371t(i, this.f52801c);
        return this.f52799a.get(this.f52800b + i);
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f52801c;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final List subList(int i, int i2) {
        AbstractC13100sh0.m34373v(i, i2, this.f52801c);
        int i3 = this.f52800b;
        return new C12152ms0(this.f52799a, i + i3, i3 + i2);
    }
}
