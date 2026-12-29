package androidx.fragment.app;

import android.view.View;
import p000.AbstractC10150ad0;

/* renamed from: androidx.fragment.app.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1819l extends AbstractC10150ad0 {

    /* renamed from: a */
    public final /* synthetic */ AbstractComponentCallbacksC1822o f21012a;

    public C1819l(AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o) {
        this.f21012a = abstractComponentCallbacksC1822o;
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: b */
    public final View mo9302b(int i) {
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = this.f21012a;
        View view = abstractComponentCallbacksC1822o.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException("Fragment " + abstractComponentCallbacksC1822o + " does not have a view");
    }

    @Override // p000.AbstractC10150ad0
    /* renamed from: c */
    public final boolean mo9303c() {
        return this.f21012a.mView != null;
    }
}
