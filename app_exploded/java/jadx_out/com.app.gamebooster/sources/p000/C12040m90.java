package p000;

import java.util.Arrays;

/* renamed from: m90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12040m90 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public float[] f52155a;

    /* renamed from: b */
    public int f52156b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        float[] copyOf = Arrays.copyOf(this.f52155a, this.f52156b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        float[] fArr = this.f52155a;
        if (fArr.length < i) {
            int length = fArr.length * 2;
            if (i < length) {
                i = length;
            }
            float[] copyOf = Arrays.copyOf(fArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f52155a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f52156b;
    }
}
