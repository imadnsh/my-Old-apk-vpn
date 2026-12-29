package androidx.recyclerview.widget;

import java.util.Arrays;

/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1893e {

    /* renamed from: a */
    public int f21409a;

    /* renamed from: b */
    public int f21410b;

    /* renamed from: c */
    public int[] f21411c;

    /* renamed from: d */
    public int f21412d;

    /* renamed from: a */
    public final void m10388a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i3 = this.f21412d;
        int i4 = i3 * 2;
        int[] iArr = this.f21411c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f21411c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 * 4];
            this.f21411c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f21411c;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.f21412d++;
    }

    /* renamed from: b */
    public final void m10389b(RecyclerView recyclerView, boolean z) {
        this.f21412d = 0;
        int[] iArr = this.f21411c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        AbstractC1900l abstractC1900l = recyclerView.mLayout;
        if (recyclerView.mAdapter == null || abstractC1900l == null || !abstractC1900l.f21452i) {
            return;
        }
        if (z) {
            if (!recyclerView.mAdapterHelper.m10367g()) {
                abstractC1900l.mo10324i(recyclerView.mAdapter.getItemCount(), this);
            }
        } else if (!recyclerView.hasPendingAdapterUpdates()) {
            abstractC1900l.mo10322h(this.f21409a, this.f21410b, recyclerView.mState, this);
        }
        int i = this.f21412d;
        if (i > abstractC1900l.f21453j) {
            abstractC1900l.f21453j = i;
            abstractC1900l.f21454k = z;
            recyclerView.mRecycler.m10448o();
        }
    }
}
