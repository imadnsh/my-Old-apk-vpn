package p000;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IT1 extends AbstractC1126Qp {

    /* renamed from: a */
    public final /* synthetic */ int f6377a;

    /* renamed from: b */
    public final /* synthetic */ Object f6378b;

    public /* synthetic */ IT1(Object obj, int i) {
        this.f6377a = i;
        this.f6378b = obj;
    }

    /* renamed from: c */
    private final void m3553c(View view, float f) {
    }

    /* renamed from: d */
    private final void m3554d(View view, float f) {
    }

    @Override // p000.AbstractC1126Qp
    /* renamed from: a */
    public final void mo3555a(View view, float f) {
        int reactHeight;
        switch (this.f6377a) {
            case 0:
            case 1:
                break;
            default:
                NM1 nm1 = (NM1) this.f6378b;
                nm1.f10089d = Math.max(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (!nm1.f10088c) {
                    int i = nm1.f10087b;
                    reactHeight = nm1.getReactHeight();
                    nm1.m4966l(i, reactHeight, NM1.m4965k(nm1, nm1.f10089d), nm1.f10090e);
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC1126Qp
    /* renamed from: b */
    public final void mo3556b(int i, View view) {
        int i2;
        int reactHeight;
        switch (this.f6377a) {
            case 0:
                if (i == 4 && Qt2.m6113g(null, view.getRootWindowInsets()).f12764a.mo2450q(8)) {
                    view.requestFocus();
                    InputMethodManager m4129c = ((KT1) this.f6378b).m4129c();
                    if (m4129c != null) {
                        m4129c.hideSoftInputFromWindow(view.getWindowToken(), 0);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                KT1 kt1 = (KT1) this.f6378b;
                DM1 dm1 = kt1.f7965a;
                boolean z = i == 3 || i == 4 || i == 5 || i == 6;
                if (z) {
                    int size = dm1.getSheetDetents().f9369a.size();
                    if (size != 1) {
                        i2 = 2;
                        if (size == 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        throw new IllegalArgumentException(GD0.m2524f(i, "[RNScreens] Invalid state ", size, " for detentCount "));
                                    }
                                    i2 = -1;
                                }
                                i2 = 0;
                            }
                            i2 = 1;
                        } else {
                            if (size != 3) {
                                throw new IllegalArgumentException(GD0.m2524f(i, "[RNScreens] Invalid state ", size, " for detentCount "));
                            }
                            if (i != 3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        if (i != 6) {
                                            throw new IllegalArgumentException(GD0.m2524f(i, "[RNScreens] Invalid state ", size, " for detentCount "));
                                        }
                                        i2 = 1;
                                    }
                                    i2 = -1;
                                }
                                i2 = 0;
                            }
                        }
                    } else {
                        if (i != 3) {
                            if (i != 5) {
                                throw new IllegalArgumentException(GD0.m2524f(i, "[RNScreens] Invalid state ", size, " for detentCount "));
                            }
                            i2 = -1;
                        }
                        i2 = 0;
                    }
                    kt1.f7971g = i2;
                }
                int i3 = kt1.f7971g;
                int m4349E = LV1.m4349E(dm1.f2606e);
                EventDispatcher reactEventDispatcher = dm1.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.mo85g(new LT1(m4349E, dm1.getId(), i3, z));
                }
                if (z) {
                    dm1.m1506e();
                }
                HM1 hm1 = dm1.f2609h;
                if (!(hm1 == null ? true : hm1 instanceof WM1)) {
                    throw new IllegalStateException("[RNScreens] Expected native stack screen.");
                }
                WM1 wm1 = (WM1) hm1;
                if (wm1 != null) {
                    wm1.m7913l();
                }
                if (i == 5) {
                    AbstractComponentCallbacksC1822o fragment = dm1.getFragment();
                    AbstractC10379bz0.m10863o(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
                    ((C10116aN1) fragment).m9244p();
                    return;
                }
                return;
            default:
                NM1 nm1 = (NM1) this.f6378b;
                if (i == 3 || i == 4 || i == 5 || i == 6) {
                    if (i == 3 || i == 4 || i == 6) {
                        int i4 = nm1.f10087b;
                        reactHeight = nm1.getReactHeight();
                        nm1.m4966l(i4, reactHeight, nm1.m4969o(i), nm1.f10090e);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
