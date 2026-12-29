package p000;

import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import com.app.gamebooster.MainActivity;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Type;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GU1 implements InterfaceC8000r3, InterfaceC12867rC0, LB0, InterfaceC7970qd {

    /* renamed from: a */
    public final Object f5026a;

    public /* synthetic */ GU1(Object obj) {
        this.f5026a = obj;
    }

    /* renamed from: a */
    public JSONObject m2631a(View view) {
        int[] iArr = (int[]) this.f5026a;
        if (view == null) {
            return Ux2.m7541a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return Ux2.m7541a(iArr[0], iArr[1], width, height);
    }

    /* renamed from: b */
    public Object m2632b(PB0 pb0, Type type) {
        C9696Ti0 c9696Ti0 = ((De2) this.f5026a).f2800c;
        c9696Ti0.getClass();
        Rg2<?> rg2 = Rg2.get(type);
        if (pb0 == null) {
            return null;
        }
        return c9696Ti0.m7072b(new CC0(pb0), rg2);
    }

    /* renamed from: c */
    public PB0 m2633c(Object obj) {
        C9696Ti0 c9696Ti0 = ((De2) this.f5026a).f2800c;
        c9696Ti0.getClass();
        if (obj == null) {
            return C10418cC0.f22312a;
        }
        Class<?> cls = obj.getClass();
        EC0 ec0 = new EC0();
        c9696Ti0.m7082l(obj, cls, ec0);
        return ec0.m1837i0();
    }

    @Override // p000.InterfaceC7970qd
    public InterfaceC11877l90 get(int i) {
        return (InterfaceC11877l90) this.f5026a;
    }

    @Override // p000.InterfaceC8000r3
    /* renamed from: n */
    public boolean mo2634n(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f5026a;
        if (!swipeDismissBehavior.mo16378s(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.f26966d;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        view.offsetLeftAndRight(width);
        view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        return true;
    }

    public GU1(int i) {
        switch (i) {
            case 3:
                this.f5026a = new SparseArray();
                break;
            case 7:
                this.f5026a = new int[2];
                break;
            default:
                this.f5026a = new C10900f91();
                break;
        }
    }

    public GU1(MainActivity mainActivity) {
        this.f5026a = Build.VERSION.SDK_INT >= 31 ? new C12258nY1(mainActivity) : new C11569jG0(mainActivity);
    }
}
