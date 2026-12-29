package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: sc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13087sc2 extends AbstractC0677K8 {

    /* renamed from: A */
    public boolean f57096A;

    /* renamed from: B */
    public boolean f57097B;

    /* renamed from: C */
    public final ArrayList f57098C = new ArrayList();

    /* renamed from: D */
    public final K82 f57099D = new K82(this, 4);

    /* renamed from: w */
    public final C13576vc2 f57100w;

    /* renamed from: x */
    public final Window.Callback f57101x;

    /* renamed from: y */
    public final C13340u62 f57102y;

    /* renamed from: z */
    public boolean f57103z;

    public C13087sc2(Toolbar toolbar, CharSequence charSequence, WindowCallbackC7484jf windowCallbackC7484jf) {
        C13316ty2 c13316ty2 = new C13316ty2(this);
        toolbar.getClass();
        C13576vc2 c13576vc2 = new C13576vc2(toolbar, false);
        this.f57100w = c13576vc2;
        windowCallbackC7484jf.getClass();
        this.f57101x = windowCallbackC7484jf;
        c13576vc2.f59214k = windowCallbackC7484jf;
        toolbar.setOnMenuItemClickListener(c13316ty2);
        if (!c13576vc2.f59210g) {
            c13576vc2.f59211h = charSequence;
            if ((c13576vc2.f59205b & 8) != 0) {
                Toolbar toolbar2 = c13576vc2.f59204a;
                toolbar2.setTitle(charSequence);
                if (c13576vc2.f59210g) {
                    AbstractC13935xn2.m35858r(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.f57102y = new C13340u62(this);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: E */
    public final int mo4052E() {
        return this.f57100w.f59205b;
    }

    /* renamed from: G0 */
    public final Menu m34275G0() {
        boolean z = this.f57096A;
        C13576vc2 c13576vc2 = this.f57100w;
        if (!z) {
            C0990Op c0990Op = new C0990Op(this, 10);
            C11381i62 c11381i62 = new C11381i62(this);
            Toolbar toolbar = c13576vc2.f59204a;
            toolbar.f20517N = c0990Op;
            toolbar.f20518O = c11381i62;
            ActionMenuView actionMenuView = toolbar.f20524a;
            if (actionMenuView != null) {
                actionMenuView.f20482u = c0990Op;
                actionMenuView.f20483v = c11381i62;
            }
            this.f57096A = true;
        }
        return c13576vc2.f59204a.getMenu();
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: O */
    public final Context mo4053O() {
        return this.f57100w.f59204a.getContext();
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: R */
    public final boolean mo4055R() {
        C13576vc2 c13576vc2 = this.f57100w;
        Toolbar toolbar = c13576vc2.f59204a;
        K82 k82 = this.f57099D;
        toolbar.removeCallbacks(k82);
        Toolbar toolbar2 = c13576vc2.f59204a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        toolbar2.postOnAnimation(k82);
        return true;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: Y */
    public final void mo4059Y() {
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: Z */
    public final void mo4060Z() {
        this.f57100w.f59204a.removeCallbacks(this.f57099D);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: a0 */
    public final boolean mo4061a0(int i, KeyEvent keyEvent) {
        Menu m34275G0 = m34275G0();
        if (m34275G0 == null) {
            return false;
        }
        m34275G0.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return m34275G0.performShortcut(i, keyEvent, 0);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: b0 */
    public final boolean mo4062b0(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo4063c0();
        }
        return true;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: c0 */
    public final boolean mo4063c0() {
        return this.f57100w.f59204a.m9419u();
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: l0 */
    public final void mo4065l0(boolean z) {
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: m0 */
    public final void mo4066m0(boolean z) {
        int i = z ? 4 : 0;
        C13576vc2 c13576vc2 = this.f57100w;
        c13576vc2.m35173a((i & 4) | (c13576vc2.f59205b & (-5)));
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: o0 */
    public final void mo4067o0(Drawable drawable) {
        C13576vc2 c13576vc2 = this.f57100w;
        c13576vc2.f59209f = drawable;
        Toolbar toolbar = c13576vc2.f59204a;
        if ((c13576vc2.f59205b & 4) == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        if (drawable == null) {
            drawable = c13576vc2.f59218o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: r0 */
    public final void mo4068r0(boolean z) {
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: t0 */
    public final void mo4069t0(CharSequence charSequence) {
        C13576vc2 c13576vc2 = this.f57100w;
        c13576vc2.f59210g = true;
        Toolbar toolbar = c13576vc2.f59204a;
        c13576vc2.f59211h = charSequence;
        if ((c13576vc2.f59205b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c13576vc2.f59210g) {
                AbstractC13935xn2.m35858r(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: v */
    public final boolean mo4071v() {
        C0672K3 c0672k3;
        ActionMenuView actionMenuView = this.f57100w.f59204a.f20524a;
        return (actionMenuView == null || (c0672k3 = actionMenuView.f20481t) == null || !c0672k3.m3956l()) ? false : true;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: v0 */
    public final void mo4072v0(CharSequence charSequence) {
        C13576vc2 c13576vc2 = this.f57100w;
        if (c13576vc2.f59210g) {
            return;
        }
        Toolbar toolbar = c13576vc2.f59204a;
        c13576vc2.f59211h = charSequence;
        if ((c13576vc2.f59205b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c13576vc2.f59210g) {
                AbstractC13935xn2.m35858r(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: w */
    public final boolean mo4073w() {
        C13566vZ0 c13566vZ0;
        C12434oc2 c12434oc2 = this.f57100w.f59204a.f20516M;
        if (c12434oc2 == null || (c13566vZ0 = c12434oc2.f54102b) == null) {
            return false;
        }
        if (c12434oc2 == null) {
            c13566vZ0 = null;
        }
        if (c13566vZ0 == null) {
            return true;
        }
        c13566vZ0.collapseActionView();
        return true;
    }

    @Override // p000.AbstractC0677K8
    /* renamed from: z */
    public final void mo4075z(boolean z) {
        if (z == this.f57097B) {
            return;
        }
        this.f57097B = z;
        ArrayList arrayList = this.f57098C;
        if (arrayList.size() > 0) {
            throw AbstractC13186t92.m34590h(0, arrayList);
        }
    }
}
