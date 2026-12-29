package p000;

/* renamed from: s20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13000s20 extends AbstractRunnableC13326u20 {

    /* renamed from: c */
    public final C7770nu f56643c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC13652w20 f56644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13000s20(AbstractC13652w20 abstractC13652w20, long j, C7770nu c7770nu) {
        super(j);
        this.f56644d = abstractC13652w20;
        this.f56643c = c7770nu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56643c.m32855C(this.f56644d);
    }

    @Override // p000.AbstractRunnableC13326u20
    public final String toString() {
        return super.toString() + this.f56643c;
    }
}
