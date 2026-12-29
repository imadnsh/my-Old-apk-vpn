package p000;

import android.graphics.RectF;
import android.os.Build;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZM1 extends AbstractC12320nt2 {

    /* renamed from: a */
    public final /* synthetic */ int f19225a = 1;

    /* renamed from: b */
    public final Object f19226b;

    /* renamed from: c */
    public final /* synthetic */ Object f19227c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZM1(D42 d42) {
        super(0);
        this.f19227c = d42;
        this.f19226b = new HashMap();
    }

    @Override // p000.AbstractC12320nt2
    public final void onEnd(C13464ut2 c13464ut2) {
        switch (this.f19225a) {
            case 0:
                ((C10116aN1) this.f19227c).getScreen().m1506e();
                return;
            default:
                ArrayList arrayList = ((D42) this.f19227c).f2417b;
                if ((c13464ut2.f58704a.mo34464d() & 519) != 0) {
                    ((HashMap) this.f19226b).remove(c13464ut2);
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        C9233Kt1 c9233Kt1 = (C9233Kt1) arrayList.get(size);
                        int i = c9233Kt1.f8256c;
                        boolean z = i > 0;
                        int i2 = i - 1;
                        c9233Kt1.f8256c = i2;
                        if (z && i2 == 0) {
                            ArrayList arrayList2 = c9233Kt1.f8254a;
                            int size2 = arrayList2.size() - 1;
                            if (size2 >= 0) {
                                throw AbstractC13186t92.m34590h(size2, arrayList2);
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override // p000.AbstractC12320nt2
    public void onPrepare(C13464ut2 c13464ut2) {
        switch (this.f19225a) {
            case 1:
                ArrayList arrayList = ((D42) this.f19227c).f2417b;
                if ((c13464ut2.f58704a.mo34464d() & 519) != 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ((C9233Kt1) arrayList.get(size)).f8256c++;
                    }
                    break;
                }
                break;
            default:
                super.onPrepare(c13464ut2);
                break;
        }
    }

    @Override // p000.AbstractC12320nt2
    public final Qt2 onProgress(Qt2 qt2, List list) {
        switch (this.f19225a) {
            case 0:
                AbstractC10379bz0.m10865q(qt2, "insets");
                AbstractC10379bz0.m10865q(list, "runningAnimations");
                if (Build.VERSION.SDK_INT >= 30) {
                    KT1 kt1 = (KT1) this.f19226b;
                    kt1.f7970f = qt2.f12764a.mo2445g(8).f14255d;
                    if (!kt1.f7968d) {
                        kt1.m4132f(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    }
                }
                return qt2;
            default:
                ArrayList arrayList = ((D42) this.f19227c).f2417b;
                RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
                for (int size = list.size() - 1; size >= 0; size--) {
                    C13464ut2 c13464ut2 = (C13464ut2) list.get(size);
                    Integer num = (Integer) ((HashMap) this.f19226b).get(c13464ut2);
                    if (num != null) {
                        int intValue = num.intValue();
                        float mo34461a = c13464ut2.f58704a.mo34461a();
                        if ((intValue & 1) != 0) {
                            rectF.left = mo34461a;
                        }
                        if ((intValue & 2) != 0) {
                            rectF.top = mo34461a;
                        }
                        if ((intValue & 4) != 0) {
                            rectF.right = mo34461a;
                        }
                        if ((intValue & 8) != 0) {
                            rectF.bottom = mo34461a;
                        }
                    }
                }
                C9670Sw0.m6812b(qt2.f12764a.mo2445g(519), qt2.f12764a.mo2445g(64));
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    ArrayList arrayList2 = ((C9233Kt1) arrayList.get(size2)).f8254a;
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        throw AbstractC13186t92.m34590h(size3, arrayList2);
                    }
                }
                return qt2;
        }
    }

    @Override // p000.AbstractC12320nt2
    public C12157mt2 onStart(C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        switch (this.f19225a) {
            case 1:
                if ((c13464ut2.f58704a.mo34464d() & 519) != 0) {
                    C9670Sw0 c9670Sw0 = c12157mt2.f52808b;
                    C9670Sw0 c9670Sw02 = c12157mt2.f52807a;
                    int i = c9670Sw0.f14252a != c9670Sw02.f14252a ? 1 : 0;
                    if (c9670Sw0.f14253b != c9670Sw02.f14253b) {
                        i |= 2;
                    }
                    if (c9670Sw0.f14254c != c9670Sw02.f14254c) {
                        i |= 4;
                    }
                    if (c9670Sw0.f14255d != c9670Sw02.f14255d) {
                        i |= 8;
                    }
                    ((HashMap) this.f19226b).put(c13464ut2, Integer.valueOf(i));
                    break;
                }
                break;
        }
        return c12157mt2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZM1(KT1 kt1, C10116aN1 c10116aN1) {
        super(0);
        this.f19226b = kt1;
        this.f19227c = c10116aN1;
    }
}
