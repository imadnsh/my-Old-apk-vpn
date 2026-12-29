package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1891c extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ C1892d f21378a;

    public C1891c(C1892d c1892d) {
        this.f21378a = c1892d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C1892d c1892d = this.f21378a;
        int i3 = c1892d.f21383a;
        int computeVerticalScrollRange = c1892d.f21401s.computeVerticalScrollRange();
        int i4 = c1892d.f21400r;
        c1892d.f21402t = computeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int computeHorizontalScrollRange = c1892d.f21401s.computeHorizontalScrollRange();
        int i5 = c1892d.f21399q;
        boolean z = computeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        c1892d.f21403u = z;
        boolean z2 = c1892d.f21402t;
        if (!z2 && !z) {
            if (c1892d.f21404v != 0) {
                c1892d.m10386f(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            c1892d.f21394l = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
            c1892d.f21393k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
        }
        if (c1892d.f21403u) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i5;
            c1892d.f21397o = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
            c1892d.f21396n = Math.min(i5, (i5 * i5) / computeHorizontalScrollRange);
        }
        int i6 = c1892d.f21404v;
        if (i6 == 0 || i6 == 1) {
            c1892d.m10386f(1);
        }
    }
}
