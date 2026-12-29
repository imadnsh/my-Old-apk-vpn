package androidx.recyclerview.widget;

import android.util.Log;
import p000.C1074Q5;

/* renamed from: androidx.recyclerview.widget.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1897i {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f21437a;

    public C1897i(RecyclerView recyclerView) {
        this.f21437a = recyclerView;
    }

    /* renamed from: a */
    public final void m10396a(C1074Q5 c1074q5) {
        int i = c1074q5.f12226a;
        RecyclerView recyclerView = this.f21437a;
        if (i == 1) {
            recyclerView.mLayout.mo10260Y(c1074q5.f12227b, c1074q5.f12229d);
            return;
        }
        if (i == 2) {
            recyclerView.mLayout.mo10264b0(c1074q5.f12227b, c1074q5.f12229d);
        } else if (i == 4) {
            recyclerView.mLayout.mo10265c0(c1074q5.f12227b, c1074q5.f12229d);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.mLayout.mo10263a0(c1074q5.f12227b, c1074q5.f12229d);
        }
    }

    /* renamed from: b */
    public final AbstractC1905q m10397b(int i) {
        RecyclerView recyclerView = this.f21437a;
        AbstractC1905q findViewHolderForPosition = recyclerView.findViewHolderForPosition(i, true);
        if (findViewHolderForPosition != null) {
            C1890b c1890b = recyclerView.mChildHelper;
            if (!c1890b.f21375c.contains(findViewHolderForPosition.itemView)) {
                return findViewHolderForPosition;
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }
}
