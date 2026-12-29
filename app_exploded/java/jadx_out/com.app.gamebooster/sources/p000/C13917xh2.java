package p000;

import java.util.Arrays;

/* renamed from: xh2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13917xh2 extends AbstractC9391Nr1 {

    /* renamed from: a */
    public byte[] f60519a;

    /* renamed from: b */
    public int f60520b;

    @Override // p000.AbstractC9391Nr1
    /* renamed from: a */
    public final Object mo4983a() {
        byte[] copyOf = Arrays.copyOf(this.f60519a, this.f60520b);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        return new C13754wh2(copyOf);
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: b */
    public final void mo4984b(int i) {
        byte[] bArr = this.f60519a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f60519a = copyOf;
        }
    }

    @Override // p000.AbstractC9391Nr1
    /* renamed from: d */
    public final int mo4985d() {
        return this.f60520b;
    }
}
