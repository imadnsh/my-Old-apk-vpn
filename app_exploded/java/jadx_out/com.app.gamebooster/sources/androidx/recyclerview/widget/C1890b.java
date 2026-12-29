package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import p000.AbstractC8323vk;
import p000.C8069rw;
import p000.K71;

/* renamed from: androidx.recyclerview.widget.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1890b {

    /* renamed from: a */
    public final K71 f21373a;

    /* renamed from: e */
    public View f21377e;

    /* renamed from: d */
    public int f21376d = 0;

    /* renamed from: b */
    public final C8069rw f21374b = new C8069rw(0);

    /* renamed from: c */
    public final ArrayList f21375c = new ArrayList();

    public C1890b(K71 k71) {
        this.f21373a = k71;
    }

    /* renamed from: a */
    public final void m10373a(View view, int i, boolean z) {
        RecyclerView recyclerView = (RecyclerView) this.f21373a.f7670b;
        int childCount = i < 0 ? recyclerView.getChildCount() : m10378f(i);
        this.f21374b.m34000g(childCount, z);
        if (z) {
            m10381i(view);
        }
        recyclerView.addView(view, childCount);
        recyclerView.dispatchChildAttached(view);
    }

    /* renamed from: b */
    public final void m10374b(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        RecyclerView recyclerView = (RecyclerView) this.f21373a.f7670b;
        int childCount = i < 0 ? recyclerView.getChildCount() : m10378f(i);
        this.f21374b.m34000g(childCount, z);
        if (z) {
            m10381i(view);
        }
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(AbstractC8323vk.m35200k(recyclerView, sb));
            }
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "reAttach " + childViewHolderInt);
            }
            childViewHolderInt.clearTmpDetachFlag();
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(AbstractC8323vk.m35200k(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    /* renamed from: c */
    public final void m10375c(int i) {
        int m10378f = m10378f(i);
        this.f21374b.m34002i(m10378f);
        RecyclerView recyclerView = (RecyclerView) this.f21373a.f7670b;
        View childAt = recyclerView.getChildAt(m10378f);
        if (childAt != null) {
            AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(childViewHolderInt);
                    throw new IllegalArgumentException(AbstractC8323vk.m35200k(recyclerView, sb));
                }
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "tmpDetach " + childViewHolderInt);
                }
                childViewHolderInt.addFlags(256);
            }
        } else if (RecyclerView.sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(m10378f);
            throw new IllegalArgumentException(AbstractC8323vk.m35200k(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(m10378f);
    }

    /* renamed from: d */
    public final View m10376d(int i) {
        return ((RecyclerView) this.f21373a.f7670b).getChildAt(m10378f(i));
    }

    /* renamed from: e */
    public final int m10377e() {
        return ((RecyclerView) this.f21373a.f7670b).getChildCount() - this.f21375c.size();
    }

    /* renamed from: f */
    public final int m10378f(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = ((RecyclerView) this.f21373a.f7670b).getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            C8069rw c8069rw = this.f21374b;
            int m33996c = i - (i2 - c8069rw.m33996c(i2));
            if (m33996c == 0) {
                while (c8069rw.m33998e(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += m33996c;
        }
        return -1;
    }

    /* renamed from: g */
    public final View m10379g(int i) {
        return ((RecyclerView) this.f21373a.f7670b).getChildAt(i);
    }

    /* renamed from: h */
    public final int m10380h() {
        return ((RecyclerView) this.f21373a.f7670b).getChildCount();
    }

    /* renamed from: i */
    public final void m10381i(View view) {
        this.f21375c.add(view);
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState((RecyclerView) this.f21373a.f7670b);
        }
    }

    /* renamed from: j */
    public final void m10382j(View view) {
        AbstractC1905q childViewHolderInt;
        if (!this.f21375c.remove(view) || (childViewHolderInt = RecyclerView.getChildViewHolderInt(view)) == null) {
            return;
        }
        childViewHolderInt.onLeftHiddenState((RecyclerView) this.f21373a.f7670b);
    }

    public final String toString() {
        return this.f21374b.toString() + ", hidden list:" + this.f21375c.size();
    }
}
