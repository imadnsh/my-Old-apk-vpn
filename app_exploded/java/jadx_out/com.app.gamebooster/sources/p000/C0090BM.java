package p000;

import java.util.Collections;
import java.util.List;

/* renamed from: BM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0090BM extends AbstractC0286EM {

    /* renamed from: k */
    public final C9771Us1 f997k;

    /* renamed from: l */
    public final GU1 f998l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0090BM(C0351FM c0351fm, AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1, C9771Us1 c9771Us1, GU1 gu1, int i) {
        super(c0351fm, abstractC7491jm, interfaceC13623vs1, i);
        AbstractC10379bz0.m10865q(abstractC7491jm, "consumer");
        AbstractC10379bz0.m10865q(gu1, "progressiveJpegConfig");
        this.f997k = c9771Us1;
        this.f998l = gu1;
        this.f3310i = 0;
    }

    @Override // p000.AbstractC0286EM
    /* renamed from: n */
    public final int mo157n(F00 f00) {
        AbstractC10379bz0.m10865q(f00, "encodedImage");
        return this.f997k.f15780f;
    }

    @Override // p000.AbstractC0286EM
    /* renamed from: o */
    public final C13296ts0 mo158o() {
        int i = this.f997k.f15779e;
        Object obj = this.f998l.f5026a;
        boolean z = i >= 0;
        C13296ts0 c13296ts0 = new C13296ts0();
        c13296ts0.f58035a = i;
        c13296ts0.f58036b = z;
        c13296ts0.f58037c = false;
        return c13296ts0;
    }

    @Override // p000.AbstractC0286EM
    /* renamed from: r */
    public final synchronized boolean mo159r(F00 f00, int i) {
        int i2;
        if (f00 == null) {
            return false;
        }
        try {
            boolean m29746e = this.f3309h.m29746e(f00, i);
            if (!AbstractC7491jm.m31764b(i)) {
                if (AbstractC7491jm.m31765l(i, 8)) {
                }
                return m29746e;
            }
            if (!AbstractC7491jm.m31765l(i, 4) && F00.m2048G(f00)) {
                f00.m2053H();
                if (f00.f3894b == AbstractC0225DO.f2634a) {
                    if (!this.f997k.m7444b(f00)) {
                        return false;
                    }
                    int i3 = this.f997k.f15779e;
                    int i4 = this.f3310i;
                    if (i3 <= i4) {
                        return false;
                    }
                    Object obj = this.f998l.f5026a;
                    List list = Collections.EMPTY_LIST;
                    if (list != null && !list.isEmpty()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= list.size()) {
                                i2 = Integer.MAX_VALUE;
                                break;
                            }
                            if (((Integer) list.get(i5)).intValue() > i4) {
                                i2 = ((Integer) list.get(i5)).intValue();
                                break;
                            }
                            i5++;
                        }
                        if (i3 >= i2 && !this.f997k.f15781g) {
                            return false;
                        }
                        this.f3310i = i3;
                    }
                    i2 = i4 + 1;
                    if (i3 >= i2) {
                    }
                    this.f3310i = i3;
                }
            }
            return m29746e;
        } catch (Throwable th) {
            throw th;
        }
    }
}
