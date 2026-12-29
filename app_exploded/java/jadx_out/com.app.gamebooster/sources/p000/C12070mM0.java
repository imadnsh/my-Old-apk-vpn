package p000;

/* renamed from: mM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12070mM0 extends AbstractC0000A {

    /* renamed from: c */
    public final C11744kM0 f52359c;

    /* renamed from: d */
    public final HL0 f52360d;

    /* renamed from: e */
    public final long f52361e;

    /* renamed from: f */
    public final /* synthetic */ boolean f52362f;

    /* renamed from: g */
    public final /* synthetic */ HL0 f52363g;

    /* renamed from: h */
    public final /* synthetic */ int f52364h;

    /* renamed from: i */
    public final /* synthetic */ int f52365i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC7587l7 f52366j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC7718n7 f52367k;

    /* renamed from: l */
    public final /* synthetic */ int f52368l;

    /* renamed from: m */
    public final /* synthetic */ int f52369m;

    /* renamed from: n */
    public final /* synthetic */ long f52370n;

    /* renamed from: o */
    public final /* synthetic */ C13866xM0 f52371o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12070mM0(long j, boolean z, C11744kM0 c11744kM0, HL0 hl0, int i, int i2, InterfaceC7587l7 interfaceC7587l7, InterfaceC7718n7 interfaceC7718n7, int i3, int i4, long j2, C13866xM0 c13866xM0) {
        super(7);
        this.f52362f = z;
        this.f52363g = hl0;
        this.f52364h = i;
        this.f52365i = i2;
        this.f52366j = interfaceC7587l7;
        this.f52367k = interfaceC7718n7;
        this.f52368l = i3;
        this.f52369m = i4;
        this.f52370n = j2;
        this.f52371o = c13866xM0;
        this.f52359c = c11744kM0;
        this.f52360d = hl0;
        this.f52361e = AbstractC8158tE.m34612b(z ? C7945qE.m33513h(j) : Integer.MAX_VALUE, z ? Integer.MAX_VALUE : C7945qE.m33512g(j), 5);
    }

    /* renamed from: F0 */
    public final C12562pM0 m32451F0(int i, long j) {
        C11744kM0 c11744kM0 = this.f52359c;
        Object mo1856e = c11744kM0.mo1856e(i);
        Object m2189e0 = c11744kM0.f50786b.m2189e0(i);
        return new C12562pM0(i, m5C0(this.f52360d, i, j), this.f52362f, this.f52366j, this.f52367k, this.f52363g.f5665b.getLayoutDirection(), this.f52368l, this.f52369m, i == this.f52364h + (-1) ? 0 : this.f52365i, this.f52370n, mo1856e, m2189e0, this.f52371o.f60313n, j);
    }
}
