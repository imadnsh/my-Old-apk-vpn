package p000;

/* renamed from: x20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13815x20 extends AbstractC0685KG {

    /* renamed from: e */
    public static final /* synthetic */ int f60071e = 0;

    /* renamed from: b */
    public long f60072b;

    /* renamed from: c */
    public boolean f60073c;

    /* renamed from: d */
    public C1181Rh f60074d;

    /* renamed from: k0 */
    public final void m35635k0(boolean z) {
        long j = this.f60072b - (z ? 4294967296L : 1L);
        this.f60072b = j;
        if (j <= 0 && this.f60073c) {
            shutdown();
        }
    }

    /* renamed from: l0 */
    public final void m35636l0(AbstractC0360FU abstractC0360FU) {
        C1181Rh c1181Rh = this.f60074d;
        if (c1181Rh == null) {
            c1181Rh = new C1181Rh();
            this.f60074d = c1181Rh;
        }
        c1181Rh.addLast(abstractC0360FU);
    }

    /* renamed from: m0 */
    public abstract Thread mo9062m0();

    /* renamed from: n0 */
    public final void m35637n0(boolean z) {
        this.f60072b = (z ? 4294967296L : 1L) + this.f60072b;
        if (z) {
            return;
        }
        this.f60073c = true;
    }

    /* renamed from: o0 */
    public abstract long mo35300o0();

    /* renamed from: p0 */
    public final boolean m35638p0() {
        C1181Rh c1181Rh = this.f60074d;
        if (c1181Rh == null) {
            return false;
        }
        AbstractC0360FU abstractC0360FU = (AbstractC0360FU) (c1181Rh.isEmpty() ? null : c1181Rh.removeFirst());
        if (abstractC0360FU == null) {
            return false;
        }
        abstractC0360FU.run();
        return true;
    }

    /* renamed from: q0 */
    public void mo29764q0(long j, AbstractRunnableC13326u20 abstractRunnableC13326u20) {
        RunnableC6625gO.f45570i.m35304v0(j, abstractRunnableC13326u20);
    }

    public abstract void shutdown();
}
