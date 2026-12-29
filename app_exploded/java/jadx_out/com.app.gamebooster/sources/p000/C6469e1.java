package p000;

/* renamed from: e1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6469e1 extends IK1 {

    /* renamed from: f */
    public final /* synthetic */ int f43748f = 1;

    /* renamed from: g */
    public final /* synthetic */ C12212nC0 f43749g;

    /* renamed from: h */
    public final /* synthetic */ String f43750h;

    /* renamed from: i */
    public final Object f43751i;

    public C6469e1(C12212nC0 c12212nC0, String str) {
        this.f43749g = c12212nC0;
        this.f43750h = str;
        this.f43751i = c12212nC0.f53012b.f57602b;
    }

    /* renamed from: A0 */
    public void m28994A0(String str) {
        AbstractC10379bz0.m10865q(str, "s");
        this.f43749g.mo32647N(new YB0(str, false, null), this.f43750h);
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: D */
    public void mo3394D(int i) {
        switch (this.f43748f) {
            case 1:
                m28994A0(Integer.toUnsignedString(i));
                break;
            default:
                super.mo3394D(i);
                break;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: E */
    public void mo3395E(String str) {
        switch (this.f43748f) {
            case 0:
                AbstractC10379bz0.m10865q(str, "value");
                this.f43749g.mo32647N(new YB0(str, false, (AQ1) this.f43751i), this.f43750h);
                break;
            default:
                super.mo3395E(str);
                break;
        }
    }

    @Override // p000.I00
    /* renamed from: a */
    public final C14084yj1 mo3396a() {
        switch (this.f43748f) {
            case 0:
                return this.f43749g.f53012b.f57602b;
            default:
                return (C14084yj1) this.f43751i;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: h */
    public void mo3399h(byte b) {
        switch (this.f43748f) {
            case 1:
                m28994A0(C13591vh2.m35185a(b));
                break;
            default:
                super.mo3399h(b);
                break;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: r */
    public void mo3402r(long j) {
        switch (this.f43748f) {
            case 1:
                m28994A0(Long.toUnsignedString(j));
                break;
            default:
                super.mo3402r(j);
                break;
        }
    }

    @Override // p000.IK1, p000.I00
    /* renamed from: w */
    public void mo3406w(short s) {
        switch (this.f43748f) {
            case 1:
                m28994A0(C12779qi2.m33670a(s));
                break;
            default:
                super.mo3406w(s);
                break;
        }
    }

    public C6469e1(C12212nC0 c12212nC0, String str, AQ1 aq1) {
        this.f43749g = c12212nC0;
        this.f43750h = str;
        this.f43751i = aq1;
    }
}
