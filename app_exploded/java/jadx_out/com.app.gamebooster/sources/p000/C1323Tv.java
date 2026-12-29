package p000;

import java.util.Arrays;

/* renamed from: Tv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1323Tv extends AbstractC9391Nr1 {

    /* renamed from: a */
    public char[] f15080a;

    /* renamed from: b */
    public int f15081b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        char[] copyOf = Arrays.copyOf(this.f15080a, this.f15081b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        char[] cArr = this.f15080a;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f15080a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f15081b;
    }
}
