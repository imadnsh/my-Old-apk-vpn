package p000;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NT1 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public short[] f10148a;

    /* renamed from: b */
    public int f10149b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        short[] copyOf = Arrays.copyOf(this.f10148a, this.f10149b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        short[] sArr = this.f10148a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f10148a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f10149b;
    }
}
