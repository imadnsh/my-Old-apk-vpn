package p000;

import java.util.List;
import java.util.RandomAccess;

/* renamed from: k1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7508k1 extends AbstractC7581l1 implements RandomAccess {

    /* renamed from: a */
    public final AbstractC7581l1 f50538a;

    /* renamed from: b */
    public final int f50539b;

    /* renamed from: c */
    public final int f50540c;

    public C7508k1(AbstractC7581l1 abstractC7581l1, int i, int i2) {
        this.f50538a = abstractC7581l1;
        this.f50539b = i;
        C6667h1 c6667h1 = AbstractC7581l1.Companion;
        int size = abstractC7581l1.size();
        c6667h1.getClass();
        C6667h1.m29976d(i, i2, size);
        this.f50540c = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC7581l1.Companion.getClass();
        C6667h1.m29974b(i, this.f50540c);
        return this.f50538a.get(this.f50539b + i);
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        return this.f50540c;
    }

    @Override // p000.AbstractC7581l1, java.util.List
    public final List subList(int i, int i2) {
        AbstractC7581l1.Companion.getClass();
        C6667h1.m29976d(i, i2, this.f50540c);
        int i3 = this.f50539b;
        return new C7508k1(this.f50538a, i + i3, i3 + i2);
    }
}
