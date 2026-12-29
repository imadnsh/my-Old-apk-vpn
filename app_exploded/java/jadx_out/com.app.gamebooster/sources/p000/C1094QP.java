package p000;

import android.transition.Transition;
import androidx.fragment.app.AbstractC1813f;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.C1806E;

/* renamed from: QP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1094QP extends AbstractC1813f {

    /* renamed from: b */
    public final Object f12451b;

    /* renamed from: c */
    public final boolean f12452c;

    /* renamed from: d */
    public final Object f12453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1094QP(C1806E c1806e, boolean z, boolean z2) {
        super(c1806e);
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e.f20950c;
        this.f12451b = c1806e.f20948a == 2 ? z ? abstractComponentCallbacksC1822o.getReenterTransition() : abstractComponentCallbacksC1822o.getEnterTransition() : z ? abstractComponentCallbacksC1822o.getReturnTransition() : abstractComponentCallbacksC1822o.getExitTransition();
        this.f12452c = c1806e.f20948a == 2 ? z ? abstractComponentCallbacksC1822o.getAllowReturnTransitionOverlap() : abstractComponentCallbacksC1822o.getAllowEnterTransitionOverlap() : true;
        this.f12453d = z2 ? z ? abstractComponentCallbacksC1822o.getSharedElementReturnTransition() : abstractComponentCallbacksC1822o.getSharedElementEnterTransition() : null;
    }

    /* renamed from: b */
    public final AbstractC8930Fd0 m6011b() {
        Object obj = this.f12451b;
        AbstractC8930Fd0 m6012c = m6012c(obj);
        Object obj2 = this.f12453d;
        AbstractC8930Fd0 m6012c2 = m6012c(obj2);
        if (m6012c == null || m6012c2 == null || m6012c == m6012c2) {
            return m6012c == null ? m6012c2 : m6012c;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f20987a.f20950c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    /* renamed from: c */
    public final AbstractC8930Fd0 m6012c(Object obj) {
        if (obj == null) {
            return null;
        }
        C8822Dd0 c8822Dd0 = AbstractC14065yd0.f61304a;
        if (obj instanceof Transition) {
            return c8822Dd0;
        }
        AbstractC8930Fd0 abstractC8930Fd0 = AbstractC14065yd0.f61305b;
        if (abstractC8930Fd0 != null && abstractC8930Fd0.mo1555g(obj)) {
            return abstractC8930Fd0;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f20987a.f20950c + " is not a valid framework Transition or AndroidX Transition");
    }
}
