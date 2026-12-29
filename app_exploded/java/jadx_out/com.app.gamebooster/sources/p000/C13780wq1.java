package p000;

/* renamed from: wq1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13780wq1 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ XE1 f59986i;

    /* renamed from: j */
    public final /* synthetic */ C13943xq1 f59987j;

    /* renamed from: k */
    public final /* synthetic */ C8808Cx0 f59988k;

    /* renamed from: l */
    public final /* synthetic */ long f59989l;

    /* renamed from: m */
    public final /* synthetic */ long f59990m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13780wq1(XE1 xe1, C13943xq1 c13943xq1, C8808Cx0 c8808Cx0, long j, long j2) {
        super(0);
        this.f59986i = xe1;
        this.f59987j = c13943xq1;
        this.f59988k = c8808Cx0;
        this.f59989l = j;
        this.f59990m = j2;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C13943xq1 c13943xq1 = this.f59987j;
        this.f59986i.f17533a = c13943xq1.getPositionProvider().mo3985l(this.f59988k, this.f59989l, c13943xq1.getParentLayoutDirection(), this.f59990m);
        return Ti2.f14964a;
    }
}
