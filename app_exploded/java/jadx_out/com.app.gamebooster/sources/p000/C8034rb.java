package p000;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: rb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8034rb extends AbstractC12320nt2 {

    /* renamed from: a */
    public final /* synthetic */ int f56221a;

    /* renamed from: b */
    public final /* synthetic */ ViewGroup f56222b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8034rb(ViewGroup viewGroup, int i) {
        super(1);
        this.f56221a = i;
        this.f56222b = viewGroup;
    }

    @Override // p000.AbstractC12320nt2
    public void onEnd(C13464ut2 c13464ut2) {
        switch (this.f56221a) {
            case 2:
                ((NM1) this.f56222b).f10088c = false;
                break;
        }
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        int reactHeight;
        switch (this.f56221a) {
            case 0:
                return ((En2) this.f56222b).m36164n(qt2);
            case 1:
                C8507yT c8507yT = (C8507yT) this.f56222b;
                if (c8507yT.f61163d) {
                    return qt2;
                }
                View childAt = c8507yT.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, c8507yT.getWidth() - childAt.getRight());
                int max4 = Math.max(0, c8507yT.getHeight() - childAt.getBottom());
                return (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) ? qt2 : qt2.f12764a.mo2448n(max, max2, max3, max4);
            default:
                AbstractC10379bz0.m10865q(qt2, "insets");
                AbstractC10379bz0.m10865q(list, "runningAnimations");
                Mt2 mt2 = qt2.f12764a;
                int i = mt2.mo2445g(8).f14255d;
                int i2 = mt2.mo2445g(2).f14255d;
                NM1 nm1 = (NM1) this.f56222b;
                nm1.f10090e = i - i2;
                int i3 = nm1.f10087b;
                reactHeight = nm1.getReactHeight();
                nm1.m4966l(i3, reactHeight, NM1.m4965k(nm1, nm1.f10089d), nm1.f10090e);
                return qt2;
        }
    }

    @Override // p000.AbstractC12320nt2
    public final C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        switch (this.f56221a) {
            case 0:
                C8806Cw0 c8806Cw0 = (C8806Cw0) ((En2) this.f56222b).f61284z.f20651G.f55489d;
                if (!c8806Cw0.mo8553k()) {
                    return c12157mt2;
                }
                long m2126A0 = FB1.m2126A0(c8806Cw0.mo8551W(0L));
                int i = (int) (m2126A0 >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (m2126A0 & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long mo8555o = AbstractC13263th0.m34729v(c8806Cw0).mo8555o();
                int i3 = (int) (mo8555o >> 32);
                int i4 = (int) (mo8555o & 4294967295L);
                long j = c8806Cw0.f44411c;
                long m2126A02 = FB1.m2126A0(c8806Cw0.mo8551W((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i5 = i3 - ((int) (m2126A02 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & m2126A02));
                int i7 = i6 >= 0 ? i6 : 0;
                return (i == 0 && i2 == 0 && i5 == 0 && i7 == 0) ? c12157mt2 : new C12157mt2(AbstractC8515yb.m36163m(c12157mt2.f52807a, i, i2, i5, i7), AbstractC8515yb.m36163m(c12157mt2.f52808b, i, i2, i5, i7));
            case 1:
                C8507yT c8507yT = (C8507yT) this.f56222b;
                if (c8507yT.f61163d) {
                    return c12157mt2;
                }
                View childAt = c8507yT.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, c8507yT.getWidth() - childAt.getRight());
                int max4 = Math.max(0, c8507yT.getHeight() - childAt.getBottom());
                if (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) {
                    return c12157mt2;
                }
                C9670Sw0 m6813c = C9670Sw0.m6813c(max, max2, max3, max4);
                int i8 = m6813c.f14252a;
                C9670Sw0 c9670Sw0 = c12157mt2.f52807a;
                int i9 = m6813c.f14253b;
                int i10 = m6813c.f14254c;
                int i11 = m6813c.f14255d;
                return new C12157mt2(Qt2.m6112e(c9670Sw0, i8, i9, i10, i11), Qt2.m6112e(c12157mt2.f52808b, i8, i9, i10, i11));
            default:
                ((NM1) this.f56222b).f10088c = true;
                return c12157mt2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8034rb(NM1 nm1) {
        super(0);
        this.f56221a = 2;
        this.f56222b = nm1;
    }
}
