package p000;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: jf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WindowCallbackC7484jf implements Window.Callback {

    /* renamed from: a */
    public final Window.Callback f50177a;

    /* renamed from: b */
    public C13340u62 f50178b;

    /* renamed from: c */
    public boolean f50179c;

    /* renamed from: d */
    public boolean f50180d;

    /* renamed from: e */
    public boolean f50181e;

    /* renamed from: f */
    public final /* synthetic */ LayoutInflaterFactory2C7823of f50182f;

    public WindowCallbackC7484jf(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of, Window.Callback callback) {
        this.f50182f = layoutInflaterFactory2C7823of;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f50177a = callback;
    }

    /* renamed from: a */
    public final void m31701a(Window.Callback callback) {
        try {
            this.f50179c = true;
            callback.onContentChanged();
        } finally {
            this.f50179c = false;
        }
    }

    /* renamed from: b */
    public final boolean m31702b(int i, Menu menu) {
        return this.f50177a.onMenuOpened(i, menu);
    }

    /* renamed from: c */
    public final void m31703c(int i, Menu menu) {
        this.f50177a.onPanelClosed(i, menu);
    }

    /* renamed from: d */
    public final void m31704d(List list, Menu menu, int i) {
        AbstractC10527ct2.m28620a(this.f50177a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f50177a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f50180d;
        Window.Callback callback = this.f50177a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.f50182f.m33047v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.f50177a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f50182f;
            layoutInflaterFactory2C7823of.m33033B();
            AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
            if (abstractC0677K8 == null || !abstractC0677K8.mo4061a0(keyCode, keyEvent)) {
                C7752nf c7752nf = layoutInflaterFactory2C7823of.f54142N;
                if (c7752nf == null || !layoutInflaterFactory2C7823of.m33038G(c7752nf, keyEvent.getKeyCode(), keyEvent)) {
                    if (layoutInflaterFactory2C7823of.f54142N == null) {
                        C7752nf m33032A = layoutInflaterFactory2C7823of.m33032A(0);
                        layoutInflaterFactory2C7823of.m33039H(m33032A, keyEvent);
                        boolean m33038G = layoutInflaterFactory2C7823of.m33038G(m33032A, keyEvent.getKeyCode(), keyEvent);
                        m33032A.f53367k = false;
                        if (m33038G) {
                        }
                    }
                    return false;
                }
                C7752nf c7752nf2 = layoutInflaterFactory2C7823of.f54142N;
                if (c7752nf2 != null) {
                    c7752nf2.f53368l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f50177a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f50177a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f50177a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f50177a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f50177a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f50177a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f50179c) {
            this.f50177a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof MenuC12588pZ0)) {
            return this.f50177a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        C13340u62 c13340u62 = this.f50178b;
        if (c13340u62 != null) {
            View view = i == 0 ? new View(((C13087sc2) c13340u62.f58202a).f57100w.f59204a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.f50177a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f50177a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f50177a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        m31702b(i, menu);
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f50182f;
        if (i == 108) {
            layoutInflaterFactory2C7823of.m33033B();
            AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
            if (abstractC0677K8 != null) {
                abstractC0677K8.mo4075z(true);
            }
        } else {
            layoutInflaterFactory2C7823of.getClass();
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.f50181e) {
            this.f50177a.onPanelClosed(i, menu);
            return;
        }
        m31703c(i, menu);
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f50182f;
        if (i == 108) {
            layoutInflaterFactory2C7823of.m33033B();
            AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
            if (abstractC0677K8 != null) {
                abstractC0677K8.mo4075z(false);
                return;
            }
            return;
        }
        if (i == 0) {
            C7752nf m33032A = layoutInflaterFactory2C7823of.m33032A(i);
            if (m33032A.f53369m) {
                layoutInflaterFactory2C7823of.m33046t(m33032A, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        AbstractC10690dt2.m28932a(this.f50177a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        MenuC12588pZ0 menuC12588pZ0 = menu instanceof MenuC12588pZ0 ? (MenuC12588pZ0) menu : null;
        if (i == 0 && menuC12588pZ0 == null) {
            return false;
        }
        if (menuC12588pZ0 != null) {
            menuC12588pZ0.f54909x = true;
        }
        C13340u62 c13340u62 = this.f50178b;
        if (c13340u62 != null && i == 0) {
            C13087sc2 c13087sc2 = (C13087sc2) c13340u62.f58202a;
            if (!c13087sc2.f57103z) {
                c13087sc2.f57100w.f59215l = true;
                c13087sc2.f57103z = true;
            }
        }
        boolean onPreparePanel = this.f50177a.onPreparePanel(i, view, menu);
        if (menuC12588pZ0 != null) {
            menuC12588pZ0.f54909x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        MenuC12588pZ0 menuC12588pZ0 = this.f50182f.m33032A(0).f53364h;
        if (menuC12588pZ0 != null) {
            m31704d(list, menuC12588pZ0, i);
        } else {
            m31704d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return AbstractC10363bt2.m10756a(this.f50177a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f50177a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.f50177a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = this.f50182f;
        if (!layoutInflaterFactory2C7823of.f54179z || i != 0) {
            return AbstractC10363bt2.m10757b(this.f50177a, callback, i);
        }
        Context context = layoutInflaterFactory2C7823of.f54164k;
        RQ1 rq1 = new RQ1(context, callback);
        AbstractC0939O3 abstractC0939O3 = layoutInflaterFactory2C7823of.f54174u;
        if (abstractC0939O3 != null) {
            abstractC0939O3.mo5114b();
        }
        C10251bA2 c10251bA2 = new C10251bA2(false, (Object) layoutInflaterFactory2C7823of, (Object) rq1);
        layoutInflaterFactory2C7823of.m33033B();
        AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
        if (abstractC0677K8 != null) {
            layoutInflaterFactory2C7823of.f54174u = abstractC0677K8.mo4074y0(c10251bA2);
        }
        if (layoutInflaterFactory2C7823of.f54174u == null) {
            Ko2 ko2 = layoutInflaterFactory2C7823of.f54178y;
            if (ko2 != null) {
                ko2.m4192b();
            }
            AbstractC0939O3 abstractC0939O32 = layoutInflaterFactory2C7823of.f54174u;
            if (abstractC0939O32 != null) {
                abstractC0939O32.mo5114b();
            }
            int i2 = 1;
            if (layoutInflaterFactory2C7823of.f54175v == null) {
                if (layoutInflaterFactory2C7823of.f54138J) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(2130968587, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        C8290vF c8290vF = new C8290vF(context, 0);
                        c8290vF.getTheme().setTo(newTheme);
                        context = c8290vF;
                    }
                    layoutInflaterFactory2C7823of.f54175v = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, 2130968602);
                    layoutInflaterFactory2C7823of.f54176w = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    layoutInflaterFactory2C7823of.f54176w.setContentView(layoutInflaterFactory2C7823of.f54175v);
                    layoutInflaterFactory2C7823of.f54176w.setWidth(-1);
                    context.getTheme().resolveAttribute(2130968581, typedValue, true);
                    layoutInflaterFactory2C7823of.f54175v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    layoutInflaterFactory2C7823of.f54176w.setHeight(-2);
                    layoutInflaterFactory2C7823of.f54177x = new RunnableC2032cf(layoutInflaterFactory2C7823of, i2);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) layoutInflaterFactory2C7823of.f54130B.findViewById(2131361872);
                    if (viewStubCompat != null) {
                        layoutInflaterFactory2C7823of.m33033B();
                        AbstractC0677K8 abstractC0677K82 = layoutInflaterFactory2C7823of.f54168o;
                        Context mo4053O = abstractC0677K82 != null ? abstractC0677K82.mo4053O() : null;
                        if (mo4053O != null) {
                            context = mo4053O;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        layoutInflaterFactory2C7823of.f54175v = (ActionBarContextView) viewStubCompat.m9421a();
                    }
                }
            }
            if (layoutInflaterFactory2C7823of.f54175v != null) {
                Ko2 ko22 = layoutInflaterFactory2C7823of.f54178y;
                if (ko22 != null) {
                    ko22.m4192b();
                }
                layoutInflaterFactory2C7823of.f54175v.m9385e();
                Context context2 = layoutInflaterFactory2C7823of.f54175v.getContext();
                ActionBarContextView actionBarContextView = layoutInflaterFactory2C7823of.f54175v;
                C14055yZ1 c14055yZ1 = new C14055yZ1();
                c14055yZ1.f61235d = context2;
                c14055yZ1.f61236e = actionBarContextView;
                c14055yZ1.f61237f = c10251bA2;
                MenuC12588pZ0 menuC12588pZ0 = new MenuC12588pZ0(actionBarContextView.getContext());
                menuC12588pZ0.f54897l = 1;
                c14055yZ1.f61240i = menuC12588pZ0;
                menuC12588pZ0.f54890e = c14055yZ1;
                if (((RQ1) c10251bA2.f21691a).m6394r(c14055yZ1, menuC12588pZ0)) {
                    c14055yZ1.mo5120k();
                    layoutInflaterFactory2C7823of.f54175v.m9383c(c14055yZ1);
                    layoutInflaterFactory2C7823of.f54174u = c14055yZ1;
                    if (layoutInflaterFactory2C7823of.f54129A && (viewGroup = layoutInflaterFactory2C7823of.f54130B) != null && viewGroup.isLaidOut()) {
                        layoutInflaterFactory2C7823of.f54175v.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        Ko2 m35842b = AbstractC13935xn2.m35842b(layoutInflaterFactory2C7823of.f54175v);
                        m35842b.m4191a(1.0f);
                        layoutInflaterFactory2C7823of.f54178y = m35842b;
                        m35842b.m4194d(new C6447df(layoutInflaterFactory2C7823of, i2));
                    } else {
                        layoutInflaterFactory2C7823of.f54175v.setAlpha(1.0f);
                        layoutInflaterFactory2C7823of.f54175v.setVisibility(0);
                        if (layoutInflaterFactory2C7823of.f54175v.getParent() instanceof View) {
                            View view = (View) layoutInflaterFactory2C7823of.f54175v.getParent();
                            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                            AbstractC12302nn2.m32815c(view);
                        }
                    }
                    if (layoutInflaterFactory2C7823of.f54176w != null) {
                        layoutInflaterFactory2C7823of.f54165l.getDecorView().post(layoutInflaterFactory2C7823of.f54177x);
                    }
                } else {
                    layoutInflaterFactory2C7823of.f54174u = null;
                }
            }
            layoutInflaterFactory2C7823of.m33041J();
            layoutInflaterFactory2C7823of.f54174u = layoutInflaterFactory2C7823of.f54174u;
        }
        layoutInflaterFactory2C7823of.m33041J();
        AbstractC0939O3 abstractC0939O33 = layoutInflaterFactory2C7823of.f54174u;
        if (abstractC0939O33 != null) {
            return rq1.m6387e(abstractC0939O33);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f50177a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
