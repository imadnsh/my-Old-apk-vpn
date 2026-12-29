package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;

/* renamed from: sM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13051sM0 implements LW1 {

    /* renamed from: a */
    public final /* synthetic */ int f56925a = 1;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC10608dO1 f56926b;

    /* renamed from: c */
    public final /* synthetic */ Object f56927c;

    public C13051sM0(AbstractC9917Xk1 abstractC9917Xk1, C7946qF c7946qF, C9377Nk1 c9377Nk1) {
        this.f56926b = abstractC9917Xk1;
        this.f56927c = c7946qF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a5, code lost:
    
        if (java.lang.Math.abs(r11) <= java.lang.Math.abs(r10)) goto L87;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.List] */
    @Override // p000.LW1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float mo4413a(float r19) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13051sM0.mo4413a(float):float");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p000.LW1
    /* renamed from: b */
    public final float mo4414b(float f, float f2) {
        switch (this.f56925a) {
            case 0:
                float abs = Math.abs(f2);
                C12398oM0 m35743h = ((C13866xM0) this.f56926b).m35743h();
                int i = 0;
                if (!m35743h.f53941k.isEmpty()) {
                    ?? r0 = m35743h.f53941k;
                    int size = r0.size();
                    Iterator it = ((Iterable) r0).iterator();
                    while (it.hasNext()) {
                        i += ((C12562pM0) it.next()).f54757m;
                    }
                    i /= size;
                }
                float f3 = abs - i;
                if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f3 = 0.0f;
                }
                return Math.signum(f2) * f3;
            default:
                AbstractC9917Xk1 abstractC9917Xk1 = (AbstractC9917Xk1) this.f56926b;
                int m8259n = ((C9215Kk1) abstractC9917Xk1.f17964p.getValue()).f8160c + abstractC9917Xk1.m8259n();
                if (m8259n == 0) {
                    return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                }
                int i2 = f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? abstractC9917Xk1.f17953e + 1 : abstractC9917Xk1.f17953e;
                int m29587r = C10987fk0.m29587r(((int) (f2 / m8259n)) + i2, 0, abstractC9917Xk1.mo8258m());
                abstractC9917Xk1.m8259n();
                int i3 = ((C9215Kk1) abstractC9917Xk1.f17964p.getValue()).f8160c;
                long j = i2;
                long j2 = 1;
                long j3 = j - j2;
                if (j3 < 0) {
                    j3 = 0;
                }
                int i4 = (int) j3;
                long j4 = j + j2;
                if (j4 > 2147483647L) {
                    j4 = 2147483647L;
                }
                int abs2 = Math.abs((C10987fk0.m29587r(C10987fk0.m29587r(m29587r, i4, (int) j4), 0, abstractC9917Xk1.mo8258m()) - i2) * m8259n) - m8259n;
                int i5 = abs2 >= 0 ? abs2 : 0;
                if (i5 == 0) {
                    return i5;
                }
                return Math.signum(f) * i5;
        }
    }

    public C13051sM0(C13866xM0 c13866xM0, MW1 mw1) {
        this.f56926b = c13866xM0;
        this.f56927c = mw1;
    }
}
