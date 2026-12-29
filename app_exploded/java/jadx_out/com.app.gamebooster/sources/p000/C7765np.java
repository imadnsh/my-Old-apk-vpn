package p000;

import java.util.Arrays;

/* renamed from: np */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7765np extends AbstractC9391Nr1 {

    /* renamed from: a */
    public boolean[] f53462a;

    /* renamed from: b */
    public int f53463b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        boolean[] copyOf = Arrays.copyOf(this.f53462a, this.f53463b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        boolean[] zArr = this.f53462a;
        if (zArr.length < i) {
            int length = zArr.length * 2;
            if (i < length) {
                i = length;
            }
            boolean[] copyOf = Arrays.copyOf(zArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f53462a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f53463b;
    }
}
