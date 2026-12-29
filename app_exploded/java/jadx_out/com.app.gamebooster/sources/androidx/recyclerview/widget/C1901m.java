package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import p000.AbstractC13935xn2;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.C0134C2;
import p000.EE1;
import p000.FB1;
import p000.FE1;

/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1901m {

    /* renamed from: a */
    public final ArrayList f21459a;

    /* renamed from: b */
    public ArrayList f21460b;

    /* renamed from: c */
    public final ArrayList f21461c;

    /* renamed from: d */
    public final List f21462d;

    /* renamed from: e */
    public int f21463e;

    /* renamed from: f */
    public int f21464f;

    /* renamed from: g */
    public FE1 f21465g;

    /* renamed from: h */
    public final /* synthetic */ RecyclerView f21466h;

    public C1901m(RecyclerView recyclerView) {
        this.f21466h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f21459a = arrayList;
        this.f21460b = null;
        this.f21461c = new ArrayList();
        this.f21462d = Collections.unmodifiableList(arrayList);
        this.f21463e = 2;
        this.f21464f = 2;
    }

    /* renamed from: e */
    public static void m10434e(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                m10434e((ViewGroup) childAt, true);
            }
        }
        if (z) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    /* renamed from: a */
    public final void m10435a(AbstractC1905q abstractC1905q, boolean z) {
        RecyclerView.clearNestedRecyclerViewIfNotNested(abstractC1905q);
        View view = abstractC1905q.itemView;
        RecyclerView recyclerView = this.f21466h;
        C1907s c1907s = recyclerView.mAccessibilityDelegate;
        if (c1907s != null) {
            C1906r c1906r = c1907s.f21485e;
            AbstractC13935xn2.m35857q(view, c1906r != null ? (C0134C2) c1906r.f21483e.remove(view) : null);
        }
        if (z) {
            if (recyclerView.mRecyclerListeners.size() > 0) {
                recyclerView.mRecyclerListeners.get(0).getClass();
                throw new ClassCastException();
            }
            AbstractC1898j abstractC1898j = recyclerView.mAdapter;
            if (abstractC1898j != null) {
                abstractC1898j.onViewRecycled(abstractC1905q);
            }
            if (recyclerView.mState != null) {
                recyclerView.mViewInfoStore.m4823d(abstractC1905q);
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + abstractC1905q);
            }
        }
        abstractC1905q.mBindingAdapter = null;
        abstractC1905q.mOwnerRecyclerView = null;
        FE1 m10437c = m10437c();
        m10437c.getClass();
        int itemViewType = abstractC1905q.getItemViewType();
        ArrayList arrayList = m10437c.m2254a(itemViewType).f3251a;
        if (((EE1) m10437c.f4118a.get(itemViewType)).f3252b <= arrayList.size()) {
            FB1.m2145Q(abstractC1905q.itemView);
        } else {
            if (RecyclerView.sDebugAssertionsEnabled && arrayList.contains(abstractC1905q)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            abstractC1905q.resetInternal();
            arrayList.add(abstractC1905q);
        }
    }

    /* renamed from: b */
    public final int m10436b(int i) {
        RecyclerView recyclerView = this.f21466h;
        if (i >= 0 && i < recyclerView.mState.m3766b()) {
            return !recyclerView.mState.f6980g ? i : recyclerView.mAdapterHelper.m10366f(i, 0);
        }
        StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "invalid position ", ". State item count is ");
        m4814u.append(recyclerView.mState.m3766b());
        m4814u.append(recyclerView.exceptionLabel());
        throw new IndexOutOfBoundsException(m4814u.toString());
    }

    /* renamed from: c */
    public final FE1 m10437c() {
        if (this.f21465g == null) {
            FE1 fe1 = new FE1();
            fe1.f4118a = new SparseArray();
            fe1.f4119b = 0;
            fe1.f4120c = Collections.newSetFromMap(new IdentityHashMap());
            this.f21465g = fe1;
            m10439f();
        }
        return this.f21465g;
    }

    /* renamed from: d */
    public final View m10438d(int i) {
        return m10446m(i, Long.MAX_VALUE).itemView;
    }

    /* renamed from: f */
    public final void m10439f() {
        if (this.f21465g != null) {
            RecyclerView recyclerView = this.f21466h;
            if (recyclerView.mAdapter == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            FE1 fe1 = this.f21465g;
            fe1.f4120c.add(recyclerView.mAdapter);
        }
    }

    /* renamed from: g */
    public final void m10440g(AbstractC1898j abstractC1898j, boolean z) {
        FE1 fe1 = this.f21465g;
        if (fe1 != null) {
            SparseArray sparseArray = fe1.f4118a;
            Set set = fe1.f4120c;
            set.remove(abstractC1898j);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((EE1) sparseArray.get(sparseArray.keyAt(i))).f3251a;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    FB1.m2145Q(((AbstractC1905q) arrayList.get(i2)).itemView);
                }
            }
        }
    }

    /* renamed from: h */
    public final void m10441h() {
        ArrayList arrayList = this.f21461c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m10442i(size);
        }
        arrayList.clear();
        if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
            C1893e c1893e = this.f21466h.mPrefetchRegistry;
            int[] iArr = c1893e.f21411c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c1893e.f21412d = 0;
        }
    }

    /* renamed from: i */
    public final void m10442i(int i) {
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.f21461c;
        AbstractC1905q abstractC1905q = (AbstractC1905q) arrayList.get(i);
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + abstractC1905q);
        }
        m10435a(abstractC1905q, true);
        arrayList.remove(i);
    }

    /* renamed from: j */
    public final void m10443j(View view) {
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean isTmpDetached = childViewHolderInt.isTmpDetached();
        RecyclerView recyclerView = this.f21466h;
        if (isTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (childViewHolderInt.isScrap()) {
            childViewHolderInt.unScrap();
        } else if (childViewHolderInt.wasReturnedFromScrap()) {
            childViewHolderInt.clearReturnedFromScrapFlag();
        }
        m10444k(childViewHolderInt);
        if (recyclerView.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
            return;
        }
        recyclerView.mItemAnimator.mo5609d(childViewHolderInt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d4, code lost:
    
        r4 = r4 - 1;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m10444k(androidx.recyclerview.widget.AbstractC1905q r12) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1901m.m10444k(androidx.recyclerview.widget.q):void");
    }

    /* renamed from: l */
    public final void m10445l(View view) {
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        boolean hasAnyOfTheFlags = childViewHolderInt.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f21466h;
        if (!hasAnyOfTheFlags && childViewHolderInt.isUpdated() && !recyclerView.canReuseUpdatedViewHolder(childViewHolderInt)) {
            if (this.f21460b == null) {
                this.f21460b = new ArrayList();
            }
            childViewHolderInt.setScrapContainer(this, true);
            this.f21460b.add(childViewHolderInt);
            return;
        }
        if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !recyclerView.mAdapter.hasStableIds()) {
            throw new IllegalArgumentException(AbstractC8323vk.m35200k(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        childViewHolderInt.setScrapContainer(this, false);
        this.f21459a.add(childViewHolderInt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:193:0x04b8, code lost:
    
        if ((r5 + r10) >= r29) goto L248;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0568 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0275  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.AbstractC1905q m10446m(int r28, long r29) {
        /*
            Method dump skipped, instructions count: 1428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1901m.m10446m(int, long):androidx.recyclerview.widget.q");
    }

    /* renamed from: n */
    public final void m10447n(AbstractC1905q abstractC1905q) {
        if (abstractC1905q.mInChangeScrap) {
            this.f21460b.remove(abstractC1905q);
        } else {
            this.f21459a.remove(abstractC1905q);
        }
        abstractC1905q.mScrapContainer = null;
        abstractC1905q.mInChangeScrap = false;
        abstractC1905q.clearReturnedFromScrapFlag();
    }

    /* renamed from: o */
    public final void m10448o() {
        AbstractC1900l abstractC1900l = this.f21466h.mLayout;
        this.f21464f = this.f21463e + (abstractC1900l != null ? abstractC1900l.f21453j : 0);
        ArrayList arrayList = this.f21461c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f21464f; size--) {
            m10442i(size);
        }
    }
}
