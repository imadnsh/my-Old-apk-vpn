package p000;

import java.util.Arrays;

/* renamed from: nx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12330nx0 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public int[] f53645a;

    /* renamed from: b */
    public int f53646b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        int[] copyOf = Arrays.copyOf(this.f53645a, this.f53646b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        int[] iArr = this.f53645a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f53645a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f53646b;
    }
}
