package p000;

import androidx.media3.common.util.Assertions;
import java.util.List;

/* renamed from: av */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1918av extends AbstractC0691KM implements O22 {

    /* renamed from: e */
    public O22 f21573e;

    /* renamed from: f */
    public long f21574f;

    /* renamed from: g */
    public final /* synthetic */ int f21575g = 0;

    /* renamed from: h */
    public Object f21576h;

    public /* synthetic */ C1918av() {
    }

    @Override // p000.O22
    /* renamed from: a */
    public final int mo1406a(long j) {
        return ((O22) Assertions.checkNotNull(this.f21573e)).mo1406a(j - this.f21574f);
    }

    @Override // p000.O22
    /* renamed from: b */
    public final List mo1407b(long j) {
        return ((O22) Assertions.checkNotNull(this.f21573e)).mo1407b(j - this.f21574f);
    }

    @Override // p000.O22
    /* renamed from: c */
    public final long mo1408c(int i) {
        return ((O22) Assertions.checkNotNull(this.f21573e)).mo1408c(i) + this.f21574f;
    }

    @Override // p000.O22
    /* renamed from: d */
    public final int mo1409d() {
        return ((O22) Assertions.checkNotNull(this.f21573e)).mo1409d();
    }

    @Override // p000.AbstractC0691KM
    /* renamed from: t */
    public final void mo4113t() {
        super.mo4113t();
        this.f21573e = null;
    }

    @Override // p000.AbstractC0691KM
    /* renamed from: u */
    public final void mo4114u() {
        switch (this.f21575g) {
            case 0:
                AbstractC1983bv abstractC1983bv = (AbstractC1983bv) ((C7647m) this.f21576h).f52007b;
                abstractC1983bv.getClass();
                mo4113t();
                abstractC1983bv.f22140b.add(this);
                break;
            default:
                ((C1095QQ) this.f21576h).m36102m(this);
                break;
        }
    }

    public C1918av(C1095QQ c1095qq) {
        this.f21576h = c1095qq;
    }
}
