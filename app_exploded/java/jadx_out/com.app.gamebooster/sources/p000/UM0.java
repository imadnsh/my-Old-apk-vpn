package p000;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UM0 extends AbstractC8978Ga2 {

    /* renamed from: l */
    public final /* synthetic */ int f15356l;

    /* renamed from: m */
    public final SideSheetBehavior f15357m;

    public /* synthetic */ UM0(SideSheetBehavior sideSheetBehavior, int i) {
        this.f15356l = i;
        this.f15357m = sideSheetBehavior;
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: H */
    public final int mo2724H() {
        switch (this.f15356l) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f15357m;
                return Math.max(0, sideSheetBehavior.f27156n + sideSheetBehavior.f27157o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f15357m;
                return Math.max(0, (sideSheetBehavior2.f27155m - sideSheetBehavior2.f27154l) - sideSheetBehavior2.f27157o);
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: J */
    public final int mo2725J() {
        switch (this.f15356l) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f15357m;
                return (-sideSheetBehavior.f27154l) - sideSheetBehavior.f27157o;
            default:
                return this.f15357m.f27155m;
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: M */
    public final int mo2726M() {
        switch (this.f15356l) {
            case 0:
                return this.f15357m.f27157o;
            default:
                return this.f15357m.f27155m;
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: N */
    public final int mo2727N() {
        switch (this.f15356l) {
            case 0:
                return -this.f15357m.f27154l;
            default:
                return mo2724H();
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: O */
    public final int mo2728O(View view) {
        switch (this.f15356l) {
            case 0:
                return view.getRight() + this.f15357m.f27157o;
            default:
                return view.getLeft() - this.f15357m.f27157o;
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: P */
    public final int mo2729P(CoordinatorLayout coordinatorLayout) {
        switch (this.f15356l) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: R */
    public final int mo2730R() {
        switch (this.f15356l) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: W */
    public final boolean mo2731W(float f) {
        switch (this.f15356l) {
            case 0:
                if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                }
                break;
            default:
                if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                }
                break;
        }
        return false;
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: Y */
    public final boolean mo2732Y(View view) {
        switch (this.f15356l) {
            case 0:
                if (view.getRight() < (mo2724H() - mo2725J()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (mo2724H() + this.f15357m.f27155m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: a0 */
    public final boolean mo2733a0(float f, float f2) {
        switch (this.f15356l) {
            case 0:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500) {
                }
                break;
            default:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500) {
                }
                break;
        }
        return false;
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: i */
    public final int mo2734i(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f15356l) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: j */
    public final float mo2735j(int i) {
        switch (this.f15356l) {
            case 0:
                float mo2725J = mo2725J();
                return (i - mo2725J) / (mo2724H() - mo2725J);
            default:
                float f = this.f15357m.f27155m;
                return (f - i) / (f - mo2724H());
        }
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: p0 */
    public final boolean mo2736p0(View view, float f) {
        switch (this.f15356l) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f15357m;
                float abs = Math.abs((f * sideSheetBehavior.f27153k) + left);
                sideSheetBehavior.getClass();
                if (abs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f15357m;
                float abs2 = Math.abs((f * sideSheetBehavior2.f27153k) + right);
                sideSheetBehavior2.getClass();
                if (abs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // p000.AbstractC8978Ga2
    /* renamed from: q0 */
    public final void mo2737q0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        switch (this.f15356l) {
            case 0:
                if (i <= this.f15357m.f27155m) {
                    marginLayoutParams.leftMargin = i2;
                    break;
                }
                break;
            default:
                int i3 = this.f15357m.f27155m;
                if (i <= i3) {
                    marginLayoutParams.rightMargin = i3 - i;
                    break;
                }
                break;
        }
    }
}
