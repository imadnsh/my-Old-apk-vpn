package p000;

import java.util.Random;

/* renamed from: L1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0740L1 extends AbstractC10541cy1 {
    @Override // p000.AbstractC10541cy1
    /* renamed from: a */
    public final int mo4226a(int i) {
        return ((-i) >> 31) & (mo4230g().nextInt() >>> (32 - i));
    }

    @Override // p000.AbstractC10541cy1
    /* renamed from: b */
    public final int mo4227b() {
        return mo4230g().nextInt();
    }

    @Override // p000.AbstractC10541cy1
    /* renamed from: c */
    public final int mo4228c(int i) {
        return mo4230g().nextInt(i);
    }

    @Override // p000.AbstractC10541cy1
    /* renamed from: d */
    public final long mo4229d() {
        return mo4230g().nextLong();
    }

    /* renamed from: g */
    public abstract Random mo4230g();
}
