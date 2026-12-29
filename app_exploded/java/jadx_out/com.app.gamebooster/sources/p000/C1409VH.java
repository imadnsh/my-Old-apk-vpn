package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.List;

/* renamed from: VH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1409VH implements O22 {

    /* renamed from: c */
    public static final C1192Rr f16177c = new C1192Rr(new C0658Jr(4), X61.f17411b);

    /* renamed from: a */
    public final AbstractC12315ns0 f16178a;

    /* renamed from: b */
    public final long[] f16179b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1409VH(p000.C11081gG1 r19) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1409VH.<init>(gG1):void");
    }

    @Override // p000.O22
    /* renamed from: a */
    public final int mo1406a(long j) {
        int binarySearchCeil = Util.binarySearchCeil(this.f16179b, j, false, false);
        if (binarySearchCeil < this.f16178a.size()) {
            return binarySearchCeil;
        }
        return -1;
    }

    @Override // p000.O22
    /* renamed from: b */
    public final List mo1407b(long j) {
        int binarySearchFloor = Util.binarySearchFloor(this.f16179b, j, true, false);
        if (binarySearchFloor != -1) {
            return (AbstractC12315ns0) this.f16178a.get(binarySearchFloor);
        }
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        return C11081gG1.f45491e;
    }

    @Override // p000.O22
    /* renamed from: c */
    public final long mo1408c(int i) {
        Assertions.checkArgument(i < this.f16178a.size());
        return this.f16179b[i];
    }

    @Override // p000.O22
    /* renamed from: d */
    public final int mo1409d() {
        return this.f16178a.size();
    }
}
