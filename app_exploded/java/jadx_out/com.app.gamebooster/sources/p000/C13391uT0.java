package p000;

import java.util.Arrays;

/* renamed from: uT0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13391uT0 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public long[] f58456a;

    /* renamed from: b */
    public int f58457b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        long[] copyOf = Arrays.copyOf(this.f58456a, this.f58457b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        long[] jArr = this.f58456a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f58456a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f58457b;
    }
}
