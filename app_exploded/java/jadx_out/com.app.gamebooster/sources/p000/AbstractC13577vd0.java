package p000;

import android.util.Log;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.Violation;

/* renamed from: vd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13577vd0 {

    /* renamed from: a */
    public static final C13414ud0 f59223a = C13414ud0.f58568a;

    /* renamed from: a */
    public static C13414ud0 m35177a(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        while (abstractComponentCallbacksC1822o != null) {
            if (abstractComponentCallbacksC1822o.isAdded()) {
                AbstractC10379bz0.m10864p(abstractComponentCallbacksC1822o.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            abstractComponentCallbacksC1822o = abstractComponentCallbacksC1822o.getParentFragment();
        }
        return f59223a;
    }

    /* renamed from: b */
    public static void m35178b(Violation violation) {
        if (AbstractC1831x.m9841M(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(violation.f21021a.getClass().getName()), violation);
        }
    }

    /* renamed from: c */
    public static final void m35179c(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o, String str) {
        AbstractC10379bz0.m10865q(abstractComponentCallbacksC1822o, "fragment");
        AbstractC10379bz0.m10865q(str, "previousFragmentId");
        m35178b(new FragmentReuseViolation(abstractComponentCallbacksC1822o, "Attempting to reuse fragment " + abstractComponentCallbacksC1822o + " with previous ID " + str));
        m35177a(abstractComponentCallbacksC1822o).getClass();
    }
}
