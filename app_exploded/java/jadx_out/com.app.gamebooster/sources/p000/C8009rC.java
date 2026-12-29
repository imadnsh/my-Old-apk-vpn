package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import java.util.List;

/* renamed from: rC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8009rC implements InterfaceC13223tQ1 {

    /* renamed from: a */
    public final C11081gG1 f55998a;

    /* renamed from: b */
    public long f55999b;

    public C8009rC(List list, List list2) {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        Assertions.checkArgument(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            m32841n.m29208a(new C7943qC((InterfaceC13223tQ1) list.get(i), (List) list2.get(i)));
        }
        this.f55998a = m32841n.m31341g();
        this.f55999b = C1848C.TIME_UNSET;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            C11081gG1 c11081gG1 = this.f55998a;
            if (i >= c11081gG1.f45493d) {
                break;
            }
            long mo4485c = ((C7943qC) c11081gG1.get(i)).f55393a.mo4485c();
            if (mo4485c != Long.MIN_VALUE) {
                j = Math.min(j, mo4485c);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        int i = 0;
        while (true) {
            C11081gG1 c11081gG1 = this.f55998a;
            if (i >= c11081gG1.f45493d) {
                return false;
            }
            if (((C7943qC) c11081gG1.get(i)).f55393a.isLoading()) {
                return true;
            }
            i++;
        }
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        boolean z;
        boolean z2 = false;
        do {
            long mo4485c = mo4485c();
            if (mo4485c == Long.MIN_VALUE) {
                return z2;
            }
            int i = 0;
            z = false;
            while (true) {
                C11081gG1 c11081gG1 = this.f55998a;
                if (i >= c11081gG1.f45493d) {
                    break;
                }
                long mo4485c2 = ((C7943qC) c11081gG1.get(i)).f55393a.mo4485c();
                boolean z3 = mo4485c2 != Long.MIN_VALUE && mo4485c2 <= c12733qQ0.f55511a;
                if (mo4485c2 == mo4485c || z3) {
                    z |= ((C7943qC) c11081gG1.get(i)).f55393a.mo4491o(c12733qQ0);
                }
                i++;
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            C11081gG1 c11081gG1 = this.f55998a;
            if (i >= c11081gG1.f45493d) {
                break;
            }
            C7943qC c7943qC = (C7943qC) c11081gG1.get(i);
            long mo4492p = c7943qC.f55393a.mo4492p();
            AbstractC12315ns0 abstractC12315ns0 = c7943qC.f55394b;
            if ((abstractC12315ns0.contains(1) || abstractC12315ns0.contains(2) || abstractC12315ns0.contains(4)) && mo4492p != Long.MIN_VALUE) {
                j = Math.min(j, mo4492p);
            }
            if (mo4492p != Long.MIN_VALUE) {
                j2 = Math.min(j2, mo4492p);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.f55999b = j;
            return j;
        }
        if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j3 = this.f55999b;
        return j3 != C1848C.TIME_UNSET ? j3 : j2;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        int i = 0;
        while (true) {
            C11081gG1 c11081gG1 = this.f55998a;
            if (i >= c11081gG1.f45493d) {
                return;
            }
            ((C7943qC) c11081gG1.get(i)).mo4495t(j);
            i++;
        }
    }
}
