package p000;

import android.widget.AbsListView;

/* renamed from: pP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12568pP0 implements AbsListView.OnScrollListener {

    /* renamed from: a */
    public final /* synthetic */ C12894rP0 f54798a;

    public C12568pP0(C12894rP0 c12894rP0) {
        this.f54798a = c12894rP0;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        C12894rP0 c12894rP0 = this.f54798a;
        RunnableC12404oP0 runnableC12404oP0 = c12894rP0.f56137r;
        if (i != 1 || c12894rP0.f56145z.getInputMethodMode() == 2 || c12894rP0.f56145z.getContentView() == null) {
            return;
        }
        c12894rP0.f56141v.removeCallbacks(runnableC12404oP0);
        runnableC12404oP0.run();
    }
}
