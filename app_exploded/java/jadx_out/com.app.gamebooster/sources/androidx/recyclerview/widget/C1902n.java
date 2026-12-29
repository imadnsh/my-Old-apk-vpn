package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;
import p000.AbstractC13199tE1;
import p000.AbstractC13935xn2;

/* renamed from: androidx.recyclerview.widget.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1902n extends AbstractC13199tE1 {

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f21467b;

    public C1902n(RecyclerView recyclerView) {
        this.f21467b = recyclerView;
    }

    /* renamed from: a */
    public final void m10449a() {
        boolean z = RecyclerView.POST_UPDATES_ON_ANIMATION;
        RecyclerView recyclerView = this.f21467b;
        if (!z || !recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
        } else {
            Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onChanged() {
        RecyclerView recyclerView = this.f21467b;
        recyclerView.assertNotInLayoutOrScroll(null);
        recyclerView.mState.f6979f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (recyclerView.mAdapterHelper.m10367g()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeChanged(int i, int i2, Object obj) {
        RecyclerView recyclerView = this.f21467b;
        recyclerView.assertNotInLayoutOrScroll(null);
        C1889a c1889a = recyclerView.mAdapterHelper;
        ArrayList arrayList = c1889a.f21368b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c1889a.m10368h(4, i, i2, obj));
        c1889a.f21372f |= 4;
        if (arrayList.size() == 1) {
            m10449a();
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeInserted(int i, int i2) {
        RecyclerView recyclerView = this.f21467b;
        recyclerView.assertNotInLayoutOrScroll(null);
        C1889a c1889a = recyclerView.mAdapterHelper;
        ArrayList arrayList = c1889a.f21368b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c1889a.m10368h(1, i, i2, null));
        c1889a.f21372f |= 1;
        if (arrayList.size() == 1) {
            m10449a();
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeMoved(int i, int i2, int i3) {
        RecyclerView recyclerView = this.f21467b;
        recyclerView.assertNotInLayoutOrScroll(null);
        C1889a c1889a = recyclerView.mAdapterHelper;
        ArrayList arrayList = c1889a.f21368b;
        if (i == i2) {
            return;
        }
        arrayList.add(c1889a.m10368h(8, i, i2, null));
        c1889a.f21372f |= 8;
        if (arrayList.size() == 1) {
            m10449a();
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onItemRangeRemoved(int i, int i2) {
        RecyclerView recyclerView = this.f21467b;
        recyclerView.assertNotInLayoutOrScroll(null);
        C1889a c1889a = recyclerView.mAdapterHelper;
        ArrayList arrayList = c1889a.f21368b;
        if (i2 < 1) {
            return;
        }
        arrayList.add(c1889a.m10368h(2, i, i2, null));
        c1889a.f21372f |= 2;
        if (arrayList.size() == 1) {
            m10449a();
        }
    }

    @Override // p000.AbstractC13199tE1
    public final void onStateRestorationPolicyChanged() {
        AbstractC1898j abstractC1898j;
        RecyclerView recyclerView = this.f21467b;
        if (recyclerView.mPendingSavedState == null || (abstractC1898j = recyclerView.mAdapter) == null || !abstractC1898j.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }
}
