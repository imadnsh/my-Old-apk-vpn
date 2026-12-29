package p000;

import java.util.Arrays;

/* renamed from: hi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11309hi2 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public int[] f46527a;

    /* renamed from: b */
    public int f46528b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        int[] copyOf = Arrays.copyOf(this.f46527a, this.f46528b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return new C11146gi2(copyOf);
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        int[] iArr = this.f46527a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f46527a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f46528b;
    }
}
