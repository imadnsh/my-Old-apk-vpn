package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: kP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7532kP implements InterfaceC8823Dd1 {

    /* renamed from: a */
    public final C8769Cd1 f50803a;

    /* renamed from: b */
    public final long f50804b;

    /* renamed from: c */
    public final long f50805c;

    /* renamed from: d */
    public final AbstractC11040g12 f50806d;

    /* renamed from: e */
    public int f50807e;

    /* renamed from: f */
    public long f50808f;

    /* renamed from: g */
    public long f50809g;

    /* renamed from: h */
    public long f50810h;

    /* renamed from: i */
    public long f50811i;

    /* renamed from: j */
    public long f50812j;

    /* renamed from: k */
    public long f50813k;

    /* renamed from: l */
    public long f50814l;

    public C7532kP(AbstractC11040g12 abstractC11040g12, long j, long j2, long j3, long j4, boolean z) {
        Assertions.checkArgument(j >= 0 && j2 > j);
        this.f50806d = abstractC11040g12;
        this.f50804b = j;
        this.f50805c = j2;
        if (j3 == j2 - j || z) {
            this.f50808f = j4;
            this.f50807e = 4;
        } else {
            this.f50807e = 0;
        }
        this.f50803a = new C8769Cd1();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    @Override // p000.InterfaceC8823Dd1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo1569a(p000.InterfaceC12520p50 r28) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C7532kP.mo1569a(p50):long");
    }

    @Override // p000.InterfaceC8823Dd1
    /* renamed from: b */
    public final VO1 mo1570b() {
        if (this.f50808f != 0) {
            return new C7468jP(this);
        }
        return null;
    }

    @Override // p000.InterfaceC8823Dd1
    /* renamed from: c */
    public final void mo1571c(long j) {
        this.f50810h = Util.constrainValue(j, 0L, this.f50808f - 1);
        this.f50807e = 2;
        this.f50811i = this.f50804b;
        this.f50812j = this.f50805c;
        this.f50813k = 0L;
        this.f50814l = this.f50808f;
    }
}
