package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import p000.C12101mb0;
import p000.C13746wf0;
import p000.JE1;
import p000.Lc2;

/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1894f implements Runnable {

    /* renamed from: e */
    public static final ThreadLocal f21413e = new ThreadLocal();

    /* renamed from: f */
    public static final C12101mb0 f21414f = new C12101mb0(15);

    /* renamed from: a */
    public ArrayList f21415a;

    /* renamed from: b */
    public long f21416b;

    /* renamed from: c */
    public long f21417c;

    /* renamed from: d */
    public ArrayList f21418d;

    /* renamed from: c */
    public static AbstractC1905q m10390c(RecyclerView recyclerView, int i, long j) {
        int m10380h = recyclerView.mChildHelper.m10380h();
        for (int i2 = 0; i2 < m10380h; i2++) {
            AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m10379g(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        C1901m c1901m = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            AbstractC1905q m10446m = c1901m.m10446m(i, j);
            if (m10446m != null) {
                if (!m10446m.isBound() || m10446m.isInvalid()) {
                    c1901m.m10435a(m10446m, false);
                } else {
                    c1901m.m10443j(m10446m.itemView);
                }
            }
            recyclerView.onExitLayoutOrScroll(false);
            return m10446m;
        } catch (Throwable th) {
            recyclerView.onExitLayoutOrScroll(false);
            throw th;
        }
    }

    /* renamed from: a */
    public final void m10391a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.f21415a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f21416b == 0) {
                this.f21416b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C1893e c1893e = recyclerView.mPrefetchRegistry;
        c1893e.f21409a = i;
        c1893e.f21410b = i2;
    }

    /* renamed from: b */
    public final void m10392b(long j) {
        C13746wf0 c13746wf0;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        C13746wf0 c13746wf02;
        ArrayList arrayList = this.f21418d;
        ArrayList arrayList2 = this.f21415a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.m10389b(recyclerView3, false);
                i += recyclerView3.mPrefetchRegistry.f21412d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                C1893e c1893e = recyclerView4.mPrefetchRegistry;
                int abs = Math.abs(c1893e.f21410b) + Math.abs(c1893e.f21409a);
                for (int i5 = 0; i5 < c1893e.f21412d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        c13746wf02 = new C13746wf0();
                        arrayList.add(c13746wf02);
                    } else {
                        c13746wf02 = (C13746wf0) arrayList.get(i3);
                    }
                    int[] iArr = c1893e.f21411c;
                    int i6 = iArr[i5 + 1];
                    c13746wf02.f59848a = i6 <= abs;
                    c13746wf02.f59849b = abs;
                    c13746wf02.f59850c = i6;
                    c13746wf02.f59851d = recyclerView4;
                    c13746wf02.f59852e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f21414f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (c13746wf0 = (C13746wf0) arrayList.get(i7)).f59851d) != null; i7++) {
            AbstractC1905q m10390c = m10390c(recyclerView, c13746wf0.f59852e, c13746wf0.f59848a ? Long.MAX_VALUE : j);
            if (m10390c != null && m10390c.mNestedRecyclerView != null && m10390c.isBound() && !m10390c.isInvalid() && (recyclerView2 = m10390c.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.m10380h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                C1893e c1893e2 = recyclerView2.mPrefetchRegistry;
                c1893e2.m10389b(recyclerView2, true);
                if (c1893e2.f21412d != 0) {
                    try {
                        int i8 = Lc2.f8789a;
                        Trace.beginSection("RV Nested Prefetch");
                        JE1 je1 = recyclerView2.mState;
                        AbstractC1898j abstractC1898j = recyclerView2.mAdapter;
                        je1.f6977d = 1;
                        je1.f6978e = abstractC1898j.getItemCount();
                        je1.f6980g = false;
                        je1.f6981h = false;
                        je1.f6982i = false;
                        for (int i9 = 0; i9 < c1893e2.f21412d * 2; i9 += 2) {
                            m10390c(recyclerView2, c1893e2.f21411c[i9], j);
                        }
                        Trace.endSection();
                        c13746wf0.f59848a = false;
                        c13746wf0.f59849b = 0;
                        c13746wf0.f59850c = 0;
                        c13746wf0.f59851d = null;
                        c13746wf0.f59852e = 0;
                    } catch (Throwable th) {
                        int i10 = Lc2.f8789a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            c13746wf0.f59848a = false;
            c13746wf0.f59849b = 0;
            c13746wf0.f59850c = 0;
            c13746wf0.f59851d = null;
            c13746wf0.f59852e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f21415a;
        try {
            int i = Lc2.f8789a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    m10392b(TimeUnit.MILLISECONDS.toNanos(j) + this.f21417c);
                }
            }
            this.f21416b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.f21416b = 0L;
            int i3 = Lc2.f8789a;
            Trace.endSection();
            throw th;
        }
    }
}
