package p000;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* renamed from: oc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12434oc2 implements IZ0 {

    /* renamed from: a */
    public MenuC12588pZ0 f54101a;

    /* renamed from: b */
    public C13566vZ0 f54102b;

    /* renamed from: c */
    public final /* synthetic */ Toolbar f54103c;

    public C12434oc2(Toolbar toolbar) {
        this.f54103c = toolbar;
    }

    @Override // p000.IZ0
    /* renamed from: b */
    public final boolean mo1909b(T12 t12) {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: c */
    public final void mo1910c(MenuC12588pZ0 menuC12588pZ0, boolean z) {
    }

    @Override // p000.IZ0
    /* renamed from: d */
    public final boolean mo210d(C13566vZ0 c13566vZ0) {
        Toolbar toolbar = this.f54103c;
        KeyEvent.Callback callback = toolbar.f20532i;
        if (callback instanceof InterfaceC7775nz) {
            ((InterfaceC7775nz) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f20532i);
        toolbar.removeView(toolbar.f20531h);
        toolbar.f20532i = null;
        ArrayList arrayList = toolbar.f20508E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f54102b = null;
        toolbar.requestLayout();
        c13566vZ0.f59114C = false;
        c13566vZ0.f59128n.m33305p(false);
        toolbar.m9420v();
        return true;
    }

    @Override // p000.IZ0
    /* renamed from: e */
    public final void mo1911e(Parcelable parcelable) {
    }

    @Override // p000.IZ0
    /* renamed from: g */
    public final Parcelable mo1913g() {
        return null;
    }

    @Override // p000.IZ0
    public final int getId() {
        return 0;
    }

    @Override // p000.IZ0
    /* renamed from: h */
    public final void mo1914h(boolean z) {
        if (this.f54102b != null) {
            MenuC12588pZ0 menuC12588pZ0 = this.f54101a;
            if (menuC12588pZ0 != null) {
                int size = menuC12588pZ0.f54891f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f54101a.getItem(i) == this.f54102b) {
                        return;
                    }
                }
            }
            mo210d(this.f54102b);
        }
    }

    @Override // p000.IZ0
    /* renamed from: i */
    public final boolean mo1915i() {
        return false;
    }

    @Override // p000.IZ0
    /* renamed from: j */
    public final boolean mo211j(C13566vZ0 c13566vZ0) {
        Toolbar toolbar = this.f54103c;
        toolbar.m9405c();
        ViewParent parent = toolbar.f20531h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f20531h);
            }
            toolbar.addView(toolbar.f20531h);
        }
        View actionView = c13566vZ0.getActionView();
        toolbar.f20532i = actionView;
        this.f54102b = c13566vZ0;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f20532i);
            }
            C12598pc2 m9399h = Toolbar.m9399h();
            m9399h.f54938a = (toolbar.f20537n & 112) | 8388611;
            m9399h.f54939b = 2;
            toolbar.f20532i.setLayoutParams(m9399h);
            toolbar.addView(toolbar.f20532i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C12598pc2) childAt.getLayoutParams()).f54939b != 2 && childAt != toolbar.f20524a) {
                toolbar.removeViewAt(childCount);
                toolbar.f20508E.add(childAt);
            }
        }
        toolbar.requestLayout();
        c13566vZ0.f59114C = true;
        c13566vZ0.f59128n.m33305p(false);
        KeyEvent.Callback callback = toolbar.f20532i;
        if (callback instanceof InterfaceC7775nz) {
            ((InterfaceC7775nz) callback).onActionViewExpanded();
        }
        toolbar.m9420v();
        return true;
    }

    @Override // p000.IZ0
    /* renamed from: k */
    public final void mo212k(Context context, MenuC12588pZ0 menuC12588pZ0) {
        C13566vZ0 c13566vZ0;
        MenuC12588pZ0 menuC12588pZ02 = this.f54101a;
        if (menuC12588pZ02 != null && (c13566vZ0 = this.f54102b) != null) {
            menuC12588pZ02.mo6896d(c13566vZ0);
        }
        this.f54101a = menuC12588pZ0;
    }
}
