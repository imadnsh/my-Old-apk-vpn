package p000;

import android.view.View;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* renamed from: wZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13730wZ1 {

    /* renamed from: a */
    public final ArrayList f59777a = new ArrayList();

    /* renamed from: b */
    public int f59778b = Integer.MIN_VALUE;

    /* renamed from: c */
    public int f59779c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f59780d = 0;

    /* renamed from: e */
    public final int f59781e;

    /* renamed from: f */
    public final /* synthetic */ StaggeredGridLayoutManager f59782f;

    public C13730wZ1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f59782f = staggeredGridLayoutManager;
        this.f59781e = i;
    }

    /* renamed from: a */
    public final void m35471a() {
        View view = (View) AbstractC8323vk.m35196g(1, this.f59777a);
        C13078sZ1 c13078sZ1 = (C13078sZ1) view.getLayoutParams();
        this.f59779c = this.f59782f.f21358r.mo2764b(view);
        c13078sZ1.getClass();
    }

    /* renamed from: b */
    public final void m35472b() {
        this.f59777a.clear();
        this.f59778b = Integer.MIN_VALUE;
        this.f59779c = Integer.MIN_VALUE;
        this.f59780d = 0;
    }

    /* renamed from: c */
    public final int m35473c() {
        return this.f59782f.f21363w ? m35475e(r1.size() - 1, -1) : m35475e(0, this.f59777a.size());
    }

    /* renamed from: d */
    public final int m35474d() {
        return this.f59782f.f21363w ? m35475e(0, this.f59777a.size()) : m35475e(r1.size() - 1, -1);
    }

    /* renamed from: e */
    public final int m35475e(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f59782f;
        int mo2773k = staggeredGridLayoutManager.f21358r.mo2773k();
        int mo2769g = staggeredGridLayoutManager.f21358r.mo2769g();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.f59777a.get(i);
            int mo2767e = staggeredGridLayoutManager.f21358r.mo2767e(view);
            int mo2764b = staggeredGridLayoutManager.f21358r.mo2764b(view);
            boolean z = mo2767e <= mo2769g;
            boolean z2 = mo2764b >= mo2773k;
            if (z && z2 && (mo2767e < mo2773k || mo2764b > mo2769g)) {
                return AbstractC1900l.m10401H(view);
            }
            i += i3;
        }
        return -1;
    }

    /* renamed from: f */
    public final int m35476f(int i) {
        int i2 = this.f59779c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f59777a.size() == 0) {
            return i;
        }
        m35471a();
        return this.f59779c;
    }

    /* renamed from: g */
    public final View m35477g(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f59782f;
        ArrayList arrayList = this.f59777a;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f21363w && AbstractC1900l.m10401H(view2) >= i) || ((!staggeredGridLayoutManager.f21363w && AbstractC1900l.m10401H(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            View view3 = (View) arrayList.get(i3);
            if ((staggeredGridLayoutManager.f21363w && AbstractC1900l.m10401H(view3) <= i) || ((!staggeredGridLayoutManager.f21363w && AbstractC1900l.m10401H(view3) >= i) || !view3.hasFocusable())) {
                break;
            }
            i3++;
            view = view3;
        }
        return view;
    }

    /* renamed from: h */
    public final int m35478h(int i) {
        int i2 = this.f59778b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f59777a.size() == 0) {
            return i;
        }
        View view = (View) this.f59777a.get(0);
        C13078sZ1 c13078sZ1 = (C13078sZ1) view.getLayoutParams();
        this.f59778b = this.f59782f.f21358r.mo2767e(view);
        c13078sZ1.getClass();
        return this.f59778b;
    }
}
