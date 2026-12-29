package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.C1808a;
import androidx.fragment.app.FragmentActivity;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class HM1 extends ViewGroup {

    /* renamed from: a */
    public final ArrayList f5670a;

    /* renamed from: b */
    public AbstractC1831x f5671b;

    /* renamed from: c */
    public boolean f5672c;

    /* renamed from: d */
    public boolean f5673d;

    /* renamed from: e */
    public boolean f5674e;

    /* renamed from: f */
    public final ChoreographerFrameCallbackC1220SI f5675f;

    /* renamed from: g */
    public SM1 f5676g;

    public HM1(Context context) {
        super(context);
        this.f5670a = new ArrayList();
        this.f5675f = new ChoreographerFrameCallbackC1220SI(this, 2);
    }

    private final void setFragmentManager(AbstractC1831x abstractC1831x) {
        this.f5671b = abstractC1831x;
        this.f5673d = true;
        m3075g();
    }

    /* renamed from: a */
    public SM1 mo3069a(DM1 dm1) {
        AbstractC10379bz0.m10865q(dm1, "screen");
        return new RM1(dm1);
    }

    /* renamed from: b */
    public final C1808a m3070b() {
        AbstractC1831x abstractC1831x = this.f5671b;
        if (abstractC1831x == null) {
            throw new IllegalArgumentException("fragment manager is null when creating transaction");
        }
        C1808a c1808a = new C1808a(abstractC1831x);
        c1808a.f60490p = true;
        return c1808a;
    }

    /* renamed from: c */
    public boolean mo3071c(SM1 sm1) {
        return AbstractC8207tz.m34790L0(this.f5670a, sm1);
    }

    /* renamed from: d */
    public void mo3072d() {
        SM1 fragmentWrapper;
        DM1 topScreen = getTopScreen();
        if (topScreen == null || (fragmentWrapper = topScreen.getFragmentWrapper()) == null) {
            return;
        }
        fragmentWrapper.mo6347b();
    }

    /* renamed from: e */
    public final void m3073e() {
        this.f5673d = true;
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((S92) context).f13719a.runOnUiQueueThread(new RunnableC10740eA1(this, 10));
    }

    /* renamed from: f */
    public void mo3074f() {
        C1808a m3070b = m3070b();
        AbstractC1831x abstractC1831x = this.f5671b;
        if (abstractC1831x == null) {
            throw new IllegalArgumentException("fragment manager is null when performing update in ScreenContainer");
        }
        HashSet hashSet = new HashSet(abstractC1831x.f21046c.m9787f());
        ArrayList arrayList = this.f5670a;
        Iterator it = arrayList.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC10379bz0.m10864p(next, "next(...)");
            SM1 sm1 = (SM1) next;
            if (sm1.getScreen().getActivityState() == EnumC14029yM1.f61083a) {
                RM1 rm1 = (RM1) sm1;
                if (rm1.isAdded()) {
                    m3070b.m9809k(rm1);
                }
            }
            hashSet.remove((RM1) sm1);
        }
        boolean z = false;
        if (!hashSet.isEmpty()) {
            for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : (AbstractComponentCallbacksC1822o[]) hashSet.toArray(new AbstractComponentCallbacksC1822o[0])) {
                if ((abstractComponentCallbacksC1822o instanceof RM1) && ((RM1) abstractComponentCallbacksC1822o).getScreen().getContainer() == null) {
                    m3070b.m9809k(abstractComponentCallbacksC1822o);
                }
            }
        }
        boolean z2 = getTopScreen() == null;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        AbstractC10379bz0.m10864p(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next2 = it2.next();
            AbstractC10379bz0.m10864p(next2, "next(...)");
            SM1 sm12 = (SM1) next2;
            sm12.getScreen().setTransitioning(z2);
            if (sm12.getScreen().getActivityState() != EnumC14029yM1.f61083a) {
                RM1 rm12 = (RM1) sm12;
                if (rm12.isAdded()) {
                    if (z) {
                        m3070b.m9809k(rm12);
                        arrayList2.add(sm12);
                    }
                } else if (z) {
                    arrayList2.add(sm12);
                } else {
                    m3070b.mo9803c(getId(), rm12, null, 1);
                    z = true;
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        AbstractC10379bz0.m10864p(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next3 = it3.next();
            AbstractC10379bz0.m10864p(next3, "next(...)");
            m3070b.mo9803c(getId(), (RM1) ((SM1) next3), null, 1);
        }
        m3070b.m9807i();
    }

    /* renamed from: g */
    public final void m3075g() {
        AbstractC1831x abstractC1831x;
        if (!this.f5673d || !this.f5672c || (abstractC1831x = this.f5671b) == null || abstractC1831x.f21037J) {
            return;
        }
        this.f5673d = false;
        mo3074f();
        mo3072d();
    }

    public final int getScreenCount() {
        return this.f5670a.size();
    }

    public DM1 getTopScreen() {
        Object obj;
        Iterator it = this.f5670a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((SM1) obj).getScreen().getActivityState() == EnumC14029yM1.f61085c) {
                break;
            }
        }
        SM1 sm1 = (SM1) obj;
        if (sm1 != null) {
            return sm1.getScreen();
        }
        return null;
    }

    /* renamed from: h */
    public void mo3076h() {
        ArrayList arrayList = this.f5670a;
        Iterator it = arrayList.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            AbstractC10379bz0.m10864p(next, "next(...)");
            ((SM1) next).getScreen().setContainer(null);
        }
        arrayList.clear();
        m3073e();
    }

    /* renamed from: i */
    public void mo3077i(int i) {
        ArrayList arrayList = this.f5670a;
        ((SM1) arrayList.get(i)).getScreen().setContainer(null);
        arrayList.remove(i);
        m3073e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        boolean z2;
        AbstractC1831x supportFragmentManager;
        Ti2 ti2;
        super.onAttachedToWindow();
        this.f5672c = true;
        ViewParent viewParent = this;
        while (true) {
            z = viewParent instanceof EB1;
            if (z || (viewParent instanceof InterfaceC13088sd0) || viewParent.getParent() == null) {
                break;
            }
            viewParent = viewParent.getParent();
            AbstractC10379bz0.m10864p(viewParent, "getParent(...)");
        }
        if (viewParent instanceof DM1) {
            SM1 fragmentWrapper = ((DM1) viewParent).getFragmentWrapper();
            if (fragmentWrapper != null) {
                this.f5676g = fragmentWrapper;
                RM1 rm1 = (RM1) fragmentWrapper;
                rm1.f13061b.add(this);
                AbstractC1831x childFragmentManager = rm1.getChildFragmentManager();
                AbstractC10379bz0.m10864p(childFragmentManager, "getChildFragmentManager(...)");
                setFragmentManager(childFragmentManager);
                ti2 = Ti2.f14964a;
            } else {
                ti2 = null;
            }
            if (ti2 == null) {
                throw new IllegalStateException("Parent Screen does not have its Fragment attached");
            }
            return;
        }
        if (viewParent instanceof InterfaceC13088sd0) {
            AbstractComponentCallbacksC1822o associatedFragment = ((InterfaceC13088sd0) viewParent).getAssociatedFragment();
            if (associatedFragment != null) {
                AbstractC1831x childFragmentManager2 = associatedFragment.getChildFragmentManager();
                AbstractC10379bz0.m10864p(childFragmentManager2, "getChildFragmentManager(...)");
                setFragmentManager(childFragmentManager2);
                return;
            } else {
                throw new IllegalStateException(("[RNScreens] Parent " + viewParent + " returned nullish fragment").toString());
            }
        }
        if (!z) {
            throw new IllegalStateException("ScreenContainer is not attached under ReactRootView");
        }
        EB1 eb1 = (EB1) viewParent;
        Context context = eb1.getContext();
        while (true) {
            z2 = context instanceof FragmentActivity;
            if (z2 || !(context instanceof ContextWrapper)) {
                break;
            } else {
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        if (!z2) {
            throw new IllegalStateException("In order to use RNScreens components your app's activity need to extend ReactActivity");
        }
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity.getSupportFragmentManager().f21046c.m9787f().isEmpty()) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            AbstractC10379bz0.m10862n(supportFragmentManager);
        } else {
            try {
                supportFragmentManager = AbstractC1831x.m9838C(eb1).getChildFragmentManager();
                AbstractC10379bz0.m10862n(supportFragmentManager);
            } catch (IllegalStateException unused) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                AbstractC10379bz0.m10862n(supportFragmentManager);
            }
        }
        setFragmentManager(supportFragmentManager);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AbstractC1831x abstractC1831x = this.f5671b;
        if (abstractC1831x != null && !abstractC1831x.f21037J) {
            C1808a c1808a = new C1808a(abstractC1831x);
            boolean z = false;
            for (AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o : abstractC1831x.f21046c.m9787f()) {
                if ((abstractComponentCallbacksC1822o instanceof RM1) && ((RM1) abstractComponentCallbacksC1822o).getScreen().getContainer() == this) {
                    c1808a.m9809k(abstractComponentCallbacksC1822o);
                    z = true;
                }
            }
            if (z) {
                c1808a.m9807i();
            }
            abstractC1831x.m9898z(true);
            abstractC1831x.m9849G();
        }
        SM1 sm1 = this.f5676g;
        if (sm1 != null) {
            ((RM1) sm1).f13061b.remove(this);
        }
        this.f5676g = null;
        super.onDetachedFromWindow();
        this.f5672c = false;
        for (int childCount = getChildCount() - 1; -1 < childCount; childCount--) {
            removeViewAt(childCount);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            getChildAt(i3).measure(i, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view == getFocusedChild()) {
            Object systemService = getContext().getSystemService("input_method");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 2);
        }
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        ChoreographerFrameCallbackC1220SI choreographerFrameCallbackC1220SI;
        super.requestLayout();
        if (this.f5674e || (choreographerFrameCallbackC1220SI = this.f5675f) == null) {
            return;
        }
        this.f5674e = true;
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        c9999Yy1.m8776b(EnumC9945Xy1.f18156c, choreographerFrameCallbackC1220SI);
    }
}
