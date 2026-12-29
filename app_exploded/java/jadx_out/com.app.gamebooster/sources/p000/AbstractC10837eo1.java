package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: eo1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10837eo1 {

    /* renamed from: a */
    public int f44409a;

    /* renamed from: b */
    public int f44410b;

    /* renamed from: c */
    public long f44411c;

    /* renamed from: d */
    public long f44412d = AbstractC11000fo1.f45211a;

    /* renamed from: e */
    public long f44413e = 0;

    public AbstractC10837eo1() {
        long j = 0;
        this.f44411c = (j & 4294967295L) | (j << 32);
    }

    /* renamed from: i0 */
    public int mo29121i0() {
        return (int) (this.f44411c & 4294967295L);
    }

    /* renamed from: l0 */
    public int mo29123l0() {
        return (int) (this.f44411c >> 32);
    }

    /* renamed from: n0 */
    public final void m29199n0() {
        this.f44409a = C10987fk0.m29587r((int) (this.f44411c >> 32), C7945qE.m33515j(this.f44412d), C7945qE.m33513h(this.f44412d));
        this.f44410b = C10987fk0.m29587r((int) (this.f44411c & 4294967295L), C7945qE.m33514i(this.f44412d), C7945qE.m33512g(this.f44412d));
        int i = this.f44409a;
        long j = this.f44411c;
        this.f44413e = (((i - ((int) (j >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j & 4294967295L))) / 2));
    }

    /* renamed from: q0 */
    public abstract void mo1423q0(long j, float f, Function1 function1);

    /* renamed from: r0 */
    public final void m29200r0(long j) {
        if (C9024Gx0.m2832a(this.f44411c, j)) {
            return;
        }
        this.f44411c = j;
        m29199n0();
    }

    /* renamed from: s0 */
    public final void m29201s0(long j) {
        if (C7945qE.m33507b(this.f44412d, j)) {
            return;
        }
        this.f44412d = j;
        m29199n0();
    }

    /* renamed from: t */
    public Object mo3081t() {
        return null;
    }
}
