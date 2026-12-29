package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import p000.C0134C2;
import p000.C1592Y2;

/* renamed from: androidx.recyclerview.widget.s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1907s extends C0134C2 {

    /* renamed from: d */
    public final RecyclerView f21484d;

    /* renamed from: e */
    public final C1906r f21485e;

    public C1907s(RecyclerView recyclerView) {
        this.f21484d = recyclerView;
        C1906r c1906r = this.f21485e;
        if (c1906r != null) {
            this.f21485e = c1906r;
        } else {
            this.f21485e = new C1906r(this);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: c */
    public final void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        super.mo989c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f21484d.hasPendingAdapterUpdates()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo10306U(accessibilityEvent);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        this.f1542a.onInitializeAccessibilityNodeInfo(view, c1592y2.f18207a);
        RecyclerView recyclerView = this.f21484d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC1900l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f21445b;
        layoutManager.mo317V(recyclerView2.mRecycler, recyclerView2.mState, c1592y2);
    }

    @Override // p000.C0134C2
    /* renamed from: g */
    public final boolean mo993g(View view, int i, Bundle bundle) {
        if (super.mo993g(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f21484d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        AbstractC1900l layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f21445b;
        return layoutManager.mo319i0(recyclerView2.mRecycler, recyclerView2.mState, i, bundle);
    }
}
