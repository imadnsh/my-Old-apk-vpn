package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import p000.C0134C2;
import p000.C0941O5;
import p000.C1592Y2;

/* renamed from: androidx.recyclerview.widget.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1906r extends C0134C2 {

    /* renamed from: d */
    public final C1907s f21482d;

    /* renamed from: e */
    public final WeakHashMap f21483e = new WeakHashMap();

    public C1906r(C1907s c1907s) {
        this.f21482d = c1907s;
    }

    @Override // p000.C0134C2
    /* renamed from: a */
    public final boolean mo987a(View view, AccessibilityEvent accessibilityEvent) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        return c0134c2 != null ? c0134c2.mo987a(view, accessibilityEvent) : this.f1542a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // p000.C0134C2
    /* renamed from: b */
    public final C0941O5 mo988b(View view) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        return c0134c2 != null ? c0134c2.mo988b(view) : super.mo988b(view);
    }

    @Override // p000.C0134C2
    /* renamed from: c */
    public final void mo989c(View view, AccessibilityEvent accessibilityEvent) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            c0134c2.mo989c(view, accessibilityEvent);
        } else {
            super.mo989c(view, accessibilityEvent);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        C1907s c1907s = this.f21482d;
        RecyclerView recyclerView = c1907s.f21484d;
        RecyclerView recyclerView2 = c1907s.f21484d;
        boolean hasPendingAdapterUpdates = recyclerView.hasPendingAdapterUpdates();
        View.AccessibilityDelegate accessibilityDelegate = this.f1542a;
        if (hasPendingAdapterUpdates || recyclerView2.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        recyclerView2.getLayoutManager().m10417W(c1592y2, view);
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            c0134c2.mo990d(c1592y2, view);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: e */
    public final void mo991e(View view, AccessibilityEvent accessibilityEvent) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            c0134c2.mo991e(view, accessibilityEvent);
        } else {
            super.mo991e(view, accessibilityEvent);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: f */
    public final boolean mo992f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(viewGroup);
        return c0134c2 != null ? c0134c2.mo992f(viewGroup, view, accessibilityEvent) : this.f1542a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // p000.C0134C2
    /* renamed from: g */
    public final boolean mo993g(View view, int i, Bundle bundle) {
        C1907s c1907s = this.f21482d;
        RecyclerView recyclerView = c1907s.f21484d;
        RecyclerView recyclerView2 = c1907s.f21484d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView2.getLayoutManager() == null) {
            return super.mo993g(view, i, bundle);
        }
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            if (c0134c2.mo993g(view, i, bundle)) {
                return true;
            }
        } else if (super.mo993g(view, i, bundle)) {
            return true;
        }
        C1901m c1901m = recyclerView2.getLayoutManager().f21445b.mRecycler;
        return false;
    }

    @Override // p000.C0134C2
    /* renamed from: h */
    public final void mo994h(View view, int i) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            c0134c2.mo994h(view, i);
        } else {
            super.mo994h(view, i);
        }
    }

    @Override // p000.C0134C2
    /* renamed from: i */
    public final void mo995i(View view, AccessibilityEvent accessibilityEvent) {
        C0134C2 c0134c2 = (C0134C2) this.f21483e.get(view);
        if (c0134c2 != null) {
            c0134c2.mo995i(view, accessibilityEvent);
        } else {
            super.mo995i(view, accessibilityEvent);
        }
    }
}
