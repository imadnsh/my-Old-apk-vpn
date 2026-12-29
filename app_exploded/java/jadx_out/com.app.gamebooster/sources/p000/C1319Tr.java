package p000;

import java.util.Arrays;

/* renamed from: Tr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1319Tr extends AbstractC9391Nr1 {

    /* renamed from: a */
    public byte[] f15018a;

    /* renamed from: b */
    public int f15019b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        byte[] copyOf = Arrays.copyOf(this.f15018a, this.f15019b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return copyOf;
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        byte[] bArr = this.f15018a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f15018a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f15019b;
    }
}
