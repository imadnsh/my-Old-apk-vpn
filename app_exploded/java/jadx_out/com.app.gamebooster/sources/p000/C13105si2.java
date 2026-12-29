package p000;

import java.util.Arrays;

/* renamed from: si2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13105si2 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public short[] f57173a;

    /* renamed from: b */
    public int f57174b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        short[] copyOf = Arrays.copyOf(this.f57173a, this.f57174b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return new C12942ri2(copyOf);
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        short[] sArr = this.f57173a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f57173a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f57174b;
    }
}
