package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.HashMap;
import p000.AbstractC12637pp2;
import p000.AbstractC9777Uv1;
import p000.C14161z90;
import p000.C1574Xm;
import p000.C7662mE;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Flow extends AbstractC12637pp2 {

    /* renamed from: j */
    public final C14161z90 f20782j;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16794a = new int[32];
        this.f16800g = new HashMap();
        this.f16796c = context;
        super.mo7876g(attributeSet);
        C14161z90 c14161z90 = new C14161z90();
        c14161z90.f61687s0 = 0;
        c14161z90.f61688t0 = 0;
        c14161z90.f61689u0 = 0;
        c14161z90.f61690v0 = 0;
        c14161z90.f61691w0 = 0;
        c14161z90.f61692x0 = 0;
        c14161z90.f61693y0 = false;
        c14161z90.f61694z0 = 0;
        c14161z90.f61659A0 = 0;
        c14161z90.f61660B0 = new C1574Xm();
        c14161z90.f61661C0 = null;
        c14161z90.f61662D0 = -1;
        c14161z90.f61663E0 = -1;
        c14161z90.f61664F0 = -1;
        c14161z90.f61665G0 = -1;
        c14161z90.f61666H0 = -1;
        c14161z90.f61667I0 = -1;
        c14161z90.f61668J0 = 0.5f;
        c14161z90.f61669K0 = 0.5f;
        c14161z90.f61670L0 = 0.5f;
        c14161z90.f61671M0 = 0.5f;
        c14161z90.f61672N0 = 0.5f;
        c14161z90.f61673O0 = 0.5f;
        c14161z90.f61674P0 = 0;
        c14161z90.f61675Q0 = 0;
        c14161z90.f61676R0 = 2;
        c14161z90.f61677S0 = 2;
        c14161z90.f61678T0 = 0;
        c14161z90.f61679U0 = -1;
        c14161z90.f61680V0 = 0;
        c14161z90.f61681W0 = new ArrayList();
        c14161z90.f61682X0 = null;
        c14161z90.f61683Y0 = null;
        c14161z90.f61684Z0 = null;
        c14161z90.f61686b1 = 0;
        this.f20782j = c14161z90;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15860b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 0) {
                    this.f20782j.f61680V0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 1) {
                    C14161z90 c14161z902 = this.f20782j;
                    int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c14161z902.f61687s0 = dimensionPixelSize;
                    c14161z902.f61688t0 = dimensionPixelSize;
                    c14161z902.f61689u0 = dimensionPixelSize;
                    c14161z902.f61690v0 = dimensionPixelSize;
                } else if (index == 18) {
                    C14161z90 c14161z903 = this.f20782j;
                    int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                    c14161z903.f61689u0 = dimensionPixelSize2;
                    c14161z903.f61691w0 = dimensionPixelSize2;
                    c14161z903.f61692x0 = dimensionPixelSize2;
                } else if (index == 19) {
                    this.f20782j.f61690v0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 2) {
                    this.f20782j.f61691w0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 3) {
                    this.f20782j.f61687s0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 4) {
                    this.f20782j.f61692x0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 5) {
                    this.f20782j.f61688t0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 54) {
                    this.f20782j.f61678T0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 44) {
                    this.f20782j.f61662D0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 53) {
                    this.f20782j.f61663E0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 38) {
                    this.f20782j.f61664F0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 46) {
                    this.f20782j.f61666H0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 40) {
                    this.f20782j.f61665G0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 48) {
                    this.f20782j.f61667I0 = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 42) {
                    this.f20782j.f61668J0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 37) {
                    this.f20782j.f61670L0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 45) {
                    this.f20782j.f61672N0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 39) {
                    this.f20782j.f61671M0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 47) {
                    this.f20782j.f61673O0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 51) {
                    this.f20782j.f61669K0 = obtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == 41) {
                    this.f20782j.f61676R0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 50) {
                    this.f20782j.f61677S0 = obtainStyledAttributes.getInt(index, 2);
                } else if (index == 43) {
                    this.f20782j.f61674P0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 52) {
                    this.f20782j.f61675Q0 = obtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == 49) {
                    this.f20782j.f61679U0 = obtainStyledAttributes.getInt(index, -1);
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f16797d = this.f20782j;
        m7878i();
    }

    @Override // p000.AbstractC1474WD
    /* renamed from: h */
    public final void mo7877h(C7662mE c7662mE, boolean z) {
        C14161z90 c14161z90 = this.f20782j;
        int i = c14161z90.f61689u0;
        if (i > 0 || c14161z90.f61690v0 > 0) {
            if (z) {
                c14161z90.f61691w0 = c14161z90.f61690v0;
                c14161z90.f61692x0 = i;
            } else {
                c14161z90.f61691w0 = i;
                c14161z90.f61692x0 = c14161z90.f61690v0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0759  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v46 */
    @Override // p000.AbstractC12637pp2
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo9549j(p000.C14161z90 r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.helper.widget.Flow.mo9549j(z90, int, int):void");
    }

    @Override // p000.AbstractC1474WD, android.view.View
    public final void onMeasure(int i, int i2) {
        mo9549j(this.f20782j, i, i2);
    }

    public void setFirstHorizontalBias(float f) {
        this.f20782j.f61670L0 = f;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i) {
        this.f20782j.f61664F0 = i;
        requestLayout();
    }

    public void setFirstVerticalBias(float f) {
        this.f20782j.f61671M0 = f;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i) {
        this.f20782j.f61665G0 = i;
        requestLayout();
    }

    public void setHorizontalAlign(int i) {
        this.f20782j.f61676R0 = i;
        requestLayout();
    }

    public void setHorizontalBias(float f) {
        this.f20782j.f61668J0 = f;
        requestLayout();
    }

    public void setHorizontalGap(int i) {
        this.f20782j.f61674P0 = i;
        requestLayout();
    }

    public void setHorizontalStyle(int i) {
        this.f20782j.f61662D0 = i;
        requestLayout();
    }

    public void setLastHorizontalBias(float f) {
        this.f20782j.f61672N0 = f;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i) {
        this.f20782j.f61666H0 = i;
        requestLayout();
    }

    public void setLastVerticalBias(float f) {
        this.f20782j.f61673O0 = f;
        requestLayout();
    }

    public void setLastVerticalStyle(int i) {
        this.f20782j.f61667I0 = i;
        requestLayout();
    }

    public void setMaxElementsWrap(int i) {
        this.f20782j.f61679U0 = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        this.f20782j.f61680V0 = i;
        requestLayout();
    }

    public void setPadding(int i) {
        C14161z90 c14161z90 = this.f20782j;
        c14161z90.f61687s0 = i;
        c14161z90.f61688t0 = i;
        c14161z90.f61689u0 = i;
        c14161z90.f61690v0 = i;
        requestLayout();
    }

    public void setPaddingBottom(int i) {
        this.f20782j.f61688t0 = i;
        requestLayout();
    }

    public void setPaddingLeft(int i) {
        this.f20782j.f61691w0 = i;
        requestLayout();
    }

    public void setPaddingRight(int i) {
        this.f20782j.f61692x0 = i;
        requestLayout();
    }

    public void setPaddingTop(int i) {
        this.f20782j.f61687s0 = i;
        requestLayout();
    }

    public void setVerticalAlign(int i) {
        this.f20782j.f61677S0 = i;
        requestLayout();
    }

    public void setVerticalBias(float f) {
        this.f20782j.f61669K0 = f;
        requestLayout();
    }

    public void setVerticalGap(int i) {
        this.f20782j.f61675Q0 = i;
        requestLayout();
    }

    public void setVerticalStyle(int i) {
        this.f20782j.f61663E0 = i;
        requestLayout();
    }

    public void setWrapMode(int i) {
        this.f20782j.f61678T0 = i;
        requestLayout();
    }
}
