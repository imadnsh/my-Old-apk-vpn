package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class QZ0 implements InterfaceC1282TH {

    /* renamed from: b */
    public static final C1404VC f12531b = new C1404VC(new C1192Rr(new C0658Jr(15), X61.f17411b), new C1192Rr(new C0658Jr(16), X61.f17412c));

    /* renamed from: a */
    public final ArrayList f12532a = new ArrayList();

    @Override // p000.InterfaceC1282TH
    /* renamed from: c */
    public final boolean mo3980c(C1346UH c1346uh, long j) {
        long j2 = c1346uh.f15308b;
        Assertions.checkArgument(j2 != C1848C.TIME_UNSET);
        Assertions.checkArgument(c1346uh.f15309c != C1848C.TIME_UNSET);
        boolean z = j2 <= j && j < c1346uh.f15310d;
        ArrayList arrayList = this.f12532a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((C1346UH) arrayList.get(size)).f15308b) {
                arrayList.add(size + 1, c1346uh);
                return z;
            }
        }
        arrayList.add(0, c1346uh);
        return z;
    }

    @Override // p000.InterfaceC1282TH
    public final void clear() {
        this.f12532a.clear();
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: e */
    public final AbstractC12315ns0 mo3981e(long j) {
        ArrayList arrayList = this.f12532a;
        if (!arrayList.isEmpty()) {
            if (j >= ((C1346UH) arrayList.get(0)).f15308b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    C1346UH c1346uh = (C1346UH) arrayList.get(i);
                    if (j >= c1346uh.f15308b && j < c1346uh.f15310d) {
                        arrayList2.add(c1346uh);
                    }
                    if (j < c1346uh.f15308b) {
                        break;
                    }
                }
                C11081gG1 m32849y = AbstractC12315ns0.m32849y(f12531b, arrayList2);
                C11500is0 m32841n = AbstractC12315ns0.m32841n();
                for (int i2 = 0; i2 < m32849y.f45493d; i2++) {
                    m32841n.m29211d(((C1346UH) m32849y.get(i2)).f15307a);
                }
                return m32841n.m31341g();
            }
        }
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        return C11081gG1.f45491e;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: g */
    public final long mo3982g(long j) {
        ArrayList arrayList = this.f12532a;
        if (arrayList.isEmpty()) {
            return C1848C.TIME_UNSET;
        }
        if (j < ((C1346UH) arrayList.get(0)).f15308b) {
            return C1848C.TIME_UNSET;
        }
        long j2 = ((C1346UH) arrayList.get(0)).f15308b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j3 = ((C1346UH) arrayList.get(i)).f15308b;
            long j4 = ((C1346UH) arrayList.get(i)).f15310d;
            if (j4 > j) {
                if (j3 > j) {
                    break;
                }
                j2 = Math.max(j2, j3);
            } else {
                j2 = Math.max(j2, j4);
            }
        }
        return j2;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: j */
    public final long mo3983j(long j) {
        int i = 0;
        long j2 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f12532a;
            if (i >= arrayList.size()) {
                break;
            }
            long j3 = ((C1346UH) arrayList.get(i)).f15308b;
            long j4 = ((C1346UH) arrayList.get(i)).f15310d;
            if (j < j3) {
                j2 = j2 == C1848C.TIME_UNSET ? j3 : Math.min(j2, j3);
            } else {
                if (j < j4) {
                    j2 = j2 == C1848C.TIME_UNSET ? j4 : Math.min(j2, j4);
                }
                i++;
            }
        }
        if (j2 != C1848C.TIME_UNSET) {
            return j2;
        }
        return Long.MIN_VALUE;
    }

    @Override // p000.InterfaceC1282TH
    /* renamed from: m */
    public final void mo3986m(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f12532a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((C1346UH) arrayList.get(i)).f15308b;
            if (j > j2 && j > ((C1346UH) arrayList.get(i)).f15310d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
