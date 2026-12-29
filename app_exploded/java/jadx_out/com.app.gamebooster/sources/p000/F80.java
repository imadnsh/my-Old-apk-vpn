package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F80 implements InterfaceC8823Dd1 {

    /* renamed from: a */
    public H80 f4042a;

    /* renamed from: b */
    public C9568Qz0 f4043b;

    /* renamed from: c */
    public long f4044c;

    /* renamed from: d */
    public long f4045d;

    @Override // p000.InterfaceC8823Dd1
    /* renamed from: a */
    public final long mo1569a(InterfaceC12520p50 interfaceC12520p50) {
        long j = this.f4045d;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.f4045d = -1L;
        return j2;
    }

    @Override // p000.InterfaceC8823Dd1
    /* renamed from: b */
    public final VO1 mo1570b() {
        Assertions.checkState(this.f4044c != -1);
        return new C6649gl(this.f4042a, this.f4044c, 1);
    }

    @Override // p000.InterfaceC8823Dd1
    /* renamed from: c */
    public final void mo1571c(long j) {
        long[] jArr = (long[]) this.f4043b.f12837a;
        this.f4045d = jArr[Util.binarySearchFloor(jArr, j, true, true)];
    }
}
