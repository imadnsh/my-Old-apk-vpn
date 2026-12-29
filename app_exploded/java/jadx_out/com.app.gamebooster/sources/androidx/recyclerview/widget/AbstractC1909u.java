package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import p000.CE1;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1909u extends CE1 {

    /* renamed from: a */
    public RecyclerView f21488a;

    /* renamed from: b */
    public final C1908t f21489b = new C1908t(this);

    /* renamed from: a */
    public final void m10454a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f21488a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        C1908t c1908t = this.f21489b;
        if (recyclerView2 != null) {
            recyclerView2.removeOnScrollListener(c1908t);
            this.f21488a.setOnFlingListener(null);
        }
        this.f21488a = recyclerView;
        if (recyclerView != null) {
            if (recyclerView.getOnFlingListener() != null) {
                throw new IllegalStateException("An instance of OnFlingListener already set.");
            }
            this.f21488a.addOnScrollListener(c1908t);
            this.f21488a.setOnFlingListener(this);
            new Scroller(this.f21488a.getContext(), new DecelerateInterpolator());
            m10455d();
        }
    }

    /* renamed from: b */
    public abstract int[] mo5684b(AbstractC1900l abstractC1900l, View view);

    /* renamed from: c */
    public abstract View mo1645c(AbstractC1900l abstractC1900l);

    /* renamed from: d */
    public final void m10455d() {
        AbstractC1900l layoutManager;
        View mo1645c;
        RecyclerView recyclerView = this.f21488a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (mo1645c = mo1645c(layoutManager)) == null) {
            return;
        }
        int[] mo5684b = mo5684b(layoutManager, mo1645c);
        int i = mo5684b[0];
        if (i == 0 && mo5684b[1] == 0) {
            return;
        }
        this.f21488a.smoothScrollBy(i, mo5684b[1]);
    }
}
