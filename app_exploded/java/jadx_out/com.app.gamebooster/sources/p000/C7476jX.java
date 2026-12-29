package p000;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: jX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7476jX extends AbstractC12776qh2 {

    /* renamed from: d */
    public final int f50068d;

    /* renamed from: e */
    public Dn2 f50069e;

    /* renamed from: f */
    public final RunnableC1464W3 f50070f = new RunnableC1464W3(this, 12);

    /* renamed from: g */
    public final /* synthetic */ AbstractC7541kX f50071g;

    public C7476jX(AbstractC7541kX abstractC7541kX, int i) {
        this.f50071g = abstractC7541kX;
        this.f50068d = i;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: T */
    public final int mo5707T(View view) {
        if (AbstractC7541kX.m31973l(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: a0 */
    public final void mo31586a0(int i, int i2) {
        int i3 = i & 1;
        AbstractC7541kX abstractC7541kX = this.f50071g;
        View m31977d = i3 == 1 ? abstractC7541kX.m31977d(3) : abstractC7541kX.m31977d(5);
        if (m31977d == null || abstractC7541kX.m31979f(m31977d) != 0) {
            return;
        }
        this.f50069e.m1624b(i2, m31977d);
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: b0 */
    public final void mo31587b0() {
        this.f50071g.postDelayed(this.f50070f, 160L);
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: c0 */
    public final void mo10542c0(int i, View view) {
        ((C6700hX) view.getLayoutParams()).f46336c = false;
        int i2 = this.f50068d == 3 ? 5 : 3;
        AbstractC7541kX abstractC7541kX = this.f50071g;
        View m31977d = abstractC7541kX.m31977d(i2);
        if (m31977d != null) {
            abstractC7541kX.m31975b(m31977d);
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: d0 */
    public final void mo5709d0(int i) {
        int i2;
        View rootView;
        View view = this.f50069e.f2930t;
        AbstractC7541kX abstractC7541kX = this.f50071g;
        int i3 = abstractC7541kX.f50910g.f2911a;
        int i4 = abstractC7541kX.f50911h.f2911a;
        if (i3 == 1 || i4 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (i3 != 2 && i4 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((C6700hX) view.getLayoutParams()).f46335b;
            if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                C6700hX c6700hX = (C6700hX) view.getLayoutParams();
                if ((c6700hX.f46337d & 1) == 1) {
                    c6700hX.f46337d = 0;
                    ArrayList arrayList = abstractC7541kX.f50923t;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            C12337nz1 c12337nz1 = (C12337nz1) ((InterfaceC6634gX) abstractC7541kX.f50923t.get(size));
                            c12337nz1.getClass();
                            EventDispatcher eventDispatcher = c12337nz1.f53686b;
                            AbstractC7541kX abstractC7541kX2 = c12337nz1.f53685a;
                            eventDispatcher.mo85g(new C12848r52(LV1.m4350F(abstractC7541kX2), abstractC7541kX2.getId(), 5));
                        }
                    }
                    abstractC7541kX.m31985q(view, false);
                    abstractC7541kX.m31984p(view);
                    if (abstractC7541kX.hasWindowFocus() && (rootView = abstractC7541kX.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                C6700hX c6700hX2 = (C6700hX) view.getLayoutParams();
                if ((c6700hX2.f46337d & 1) == 0) {
                    c6700hX2.f46337d = 1;
                    ArrayList arrayList2 = abstractC7541kX.f50923t;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            C12337nz1 c12337nz12 = (C12337nz1) ((InterfaceC6634gX) abstractC7541kX.f50923t.get(size2));
                            c12337nz12.getClass();
                            EventDispatcher eventDispatcher2 = c12337nz12.f53686b;
                            AbstractC7541kX abstractC7541kX3 = c12337nz12.f53685a;
                            eventDispatcher2.mo85g(new C12848r52(LV1.m4350F(abstractC7541kX3), abstractC7541kX3.getId(), 6));
                        }
                    }
                    abstractC7541kX.m31985q(view, true);
                    abstractC7541kX.m31984p(view);
                    if (abstractC7541kX.hasWindowFocus()) {
                        abstractC7541kX.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i2 != abstractC7541kX.f50914k) {
            abstractC7541kX.f50914k = i2;
            ArrayList arrayList3 = abstractC7541kX.f50923t;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    C12337nz1 c12337nz13 = (C12337nz1) ((InterfaceC6634gX) abstractC7541kX.f50923t.get(size3));
                    EventDispatcher eventDispatcher3 = c12337nz13.f53686b;
                    AbstractC7541kX abstractC7541kX4 = c12337nz13.f53685a;
                    eventDispatcher3.mo85g(new C7681mX(LV1.m4350F(abstractC7541kX4), abstractC7541kX4.getId(), i2));
                }
            }
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: e0 */
    public final void mo5710e0(View view, int i, int i2) {
        int width = view.getWidth();
        AbstractC7541kX abstractC7541kX = this.f50071g;
        float width2 = (abstractC7541kX.m31974a(3, view) ? i + width : abstractC7541kX.getWidth() - i) / width;
        abstractC7541kX.m31983o(view, width2);
        view.setVisibility(width2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 4 : 0);
        abstractC7541kX.invalidate();
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: f0 */
    public final void mo1217f0(View view, float f, float f2) {
        int i;
        float f3 = ((C6700hX) view.getLayoutParams()).f46335b;
        int width = view.getWidth();
        AbstractC7541kX abstractC7541kX = this.f50071g;
        if (abstractC7541kX.m31974a(3, view)) {
            i = (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = abstractC7541kX.getWidth();
            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.f50069e.m1638p(i, view.getTop());
        abstractC7541kX.invalidate();
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: r */
    public final int mo1218r(int i, View view) {
        AbstractC7541kX abstractC7541kX = this.f50071g;
        if (abstractC7541kX.m31974a(3, view)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = abstractC7541kX.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: s */
    public final int mo1219s(int i, View view) {
        return view.getTop();
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: u0 */
    public final boolean mo1220u0(int i, View view) {
        if (!AbstractC7541kX.m31973l(view)) {
            return false;
        }
        int i2 = this.f50068d;
        AbstractC7541kX abstractC7541kX = this.f50071g;
        return abstractC7541kX.m31974a(i2, view) && abstractC7541kX.m31979f(view) == 0;
    }
}
