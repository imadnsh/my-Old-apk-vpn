package p000;

import java.util.Arrays;

/* renamed from: mi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12124mi2 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public long[] f52651a;

    /* renamed from: b */
    public int f52652b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        long[] copyOf = Arrays.copyOf(this.f52651a, this.f52652b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return new C11961li2(copyOf);
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        long[] jArr = this.f52651a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f52651a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f52652b;
    }
}
