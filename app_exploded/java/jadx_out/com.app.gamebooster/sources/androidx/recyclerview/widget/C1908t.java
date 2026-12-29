package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1908t extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    public boolean f21486a = false;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1909u f21487b;

    public C1908t(AbstractC1909u abstractC1909u) {
        this.f21487b = abstractC1909u;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && this.f21486a) {
            this.f21486a = false;
            this.f21487b.m10455d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.f21486a = true;
    }
}
