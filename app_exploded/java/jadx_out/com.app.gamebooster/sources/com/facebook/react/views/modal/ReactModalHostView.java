package com.facebook.react.views.modal;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.WindowUtilKt;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.C6282f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12794qn2;
import p000.AbstractC13498v50;
import p000.AbstractC13935xn2;
import p000.C13188tA1;
import p000.C13351uA1;
import p000.C1401V9;
import p000.C14213zX1;
import p000.C8293vI;
import p000.DialogC7659mB;
import p000.DialogInterfaceOnKeyListenerC13677wA1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13514vA1;
import p000.InterfaceC7613lV;
import p000.Qt2;
import p000.Rt2;
import p000.S92;
import p000.Tt2;
import p000.Ut2;
import p000.Uv2;
import p000.Vt2;

@InterfaceC7613lV
@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003(RSJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118G@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R*\u00103\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001eR*\u00107\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u001a\u001a\u0004\b5\u0010\u001c\"\u0004\b6\u0010\u001eR.\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010\rR*\u0010A\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010\u001a\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010\u001eR(\u0010C\u001a\u0004\u0018\u00010B2\b\u0010C\u001a\u0004\u0018\u00010B8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010I\u001a\u0004\u0018\u00010H2\b\u0010I\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020N8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T"}, m32050d2 = {"Lcom/facebook/react/views/modal/ReactModalHostView;", "Landroid/view/ViewGroup;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "", "id", "LTi2;", "setId", "(I)V", "getChildCount", "()I", "", "testId", "setDialogRootViewGroupTestId", "(Ljava/lang/String;)V", "Landroid/app/Activity;", "getCurrentActivity", "()Landroid/app/Activity;", "LmB;", "value", "a", "LmB;", "getDialog", "()LmB;", "dialog", "", FutureC5932b.f41786b, "Z", "getTransparent", "()Z", "setTransparent", "(Z)V", C5126m4.i.f35950W, "Landroid/content/DialogInterface$OnShowListener;", "c", "Landroid/content/DialogInterface$OnShowListener;", "getOnShowListener", "()Landroid/content/DialogInterface$OnShowListener;", "setOnShowListener", "(Landroid/content/DialogInterface$OnShowListener;)V", "onShowListener", "LvA1;", "d", "LvA1;", "getOnRequestCloseListener", "()LvA1;", "setOnRequestCloseListener", "(LvA1;)V", "onRequestCloseListener", "e", "getStatusBarTranslucent", "setStatusBarTranslucent", "statusBarTranslucent", C6282f.f42590e, "getNavigationBarTranslucent", "setNavigationBarTranslucent", "navigationBarTranslucent", "g", "Ljava/lang/String;", "getAnimationType", "()Ljava/lang/String;", "setAnimationType", "animationType", "h", "getHardwareAccelerated", "setHardwareAccelerated", "hardwareAccelerated", "Lt02;", "stateWrapper", "getStateWrapper", "()Lt02;", "setStateWrapper", "(Lt02;)V", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "getEventDispatcher", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "setEventDispatcher", "(Lcom/facebook/react/uimanager/events/EventDispatcher;)V", "Landroid/view/View;", "getContentView", "()Landroid/view/View;", "contentView", "tA1", "uA1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@SuppressLint({"ViewConstructor"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactModalHostView extends ViewGroup implements LifecycleEventListener {

    /* renamed from: k */
    public static final C13188tA1 f26840k = new C13188tA1();

    /* renamed from: l */
    public static int f26841l;

    /* renamed from: a, reason: from kotlin metadata */
    public DialogC7659mB dialog;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean transparent;

    /* renamed from: c, reason: from kotlin metadata */
    public DialogInterface.OnShowListener onShowListener;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC13514vA1 onRequestCloseListener;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean statusBarTranslucent;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean navigationBarTranslucent;

    /* renamed from: g, reason: from kotlin metadata */
    public String animationType;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean hardwareAccelerated;

    /* renamed from: i */
    public final C13351uA1 f26850i;

    /* renamed from: j */
    public boolean f26851j;

    public ReactModalHostView(S92 s92) {
        super(s92);
        int i;
        Window window;
        View decorView;
        Activity currentActivity = s92.f13719a.getCurrentActivity();
        if (currentActivity != null && (window = currentActivity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            Qt2 m33688a = AbstractC12794qn2.m33688a(decorView);
            if (m33688a != null) {
                i = m33688a.f12764a.mo2445g(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE).f14253b;
                f26841l = i;
                this.f26850i = new C13351uA1(s92);
            }
        }
        i = 0;
        f26841l = i;
        this.f26850i = new C13351uA1(s92);
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.f26850i);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        return ((S92) context).f13719a.getCurrentActivity();
    }

    @InterfaceC7613lV
    private static final long getScreenDisplayMetricsWithoutInsets() {
        long screenDisplayMetricsWithoutInsets;
        screenDisplayMetricsWithoutInsets = f26840k.getScreenDisplayMetricsWithoutInsets();
        return screenDisplayMetricsWithoutInsets;
    }

    /* renamed from: a */
    public final void m16249a() {
        Context baseContext;
        UiThreadUtil.assertOnUiThread();
        DialogC7659mB dialogC7659mB = this.dialog;
        if (dialogC7659mB != null) {
            if (dialogC7659mB.isShowing()) {
                Context context = dialogC7659mB.getContext();
                while (!Activity.class.isInstance(context)) {
                    if (!(context instanceof ContextWrapper) || context == (baseContext = ((ContextWrapper) context).getBaseContext())) {
                        context = null;
                        break;
                    }
                    context = baseContext;
                }
                Activity activity = (Activity) context;
                if (activity == null || !activity.isFinishing()) {
                    dialogC7659mB.dismiss();
                }
            }
            this.dialog = null;
            this.f26851j = true;
            ViewParent parent = this.f26850i.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addChildrenForAccessibility(ArrayList arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "outChildren");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        UiThreadUtil.assertOnUiThread();
        this.f26850i.addView(view, i);
    }

    /* renamed from: b */
    public final void m16250b() {
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((S92) context).removeLifecycleEventListener(this);
        m16249a();
    }

    /* renamed from: c */
    public final void m16251c() {
        UiThreadUtil.assertOnUiThread();
        if (!this.f26851j) {
            m16252d();
            return;
        }
        m16249a();
        this.f26851j = false;
        String str = this.animationType;
        int i = AbstractC10379bz0.m10859k(str, "fade") ? 2132017958 : AbstractC10379bz0.m10859k(str, "slide") ? 2132017959 : 2132017957;
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        AbstractC10379bz0.m10862n(context);
        DialogC7659mB dialogC7659mB = new DialogC7659mB(context, i);
        this.dialog = dialogC7659mB;
        Window window = dialogC7659mB.getWindow();
        if (window == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        window.setFlags(8, 8);
        dialogC7659mB.setContentView(getContentView());
        m16252d();
        dialogC7659mB.setOnShowListener(this.onShowListener);
        C1401V9 c1401v9 = new C1401V9(27, this, dialogC7659mB);
        dialogC7659mB.f52188c.m7369a(dialogC7659mB, new C8293vI(c1401v9, 3));
        dialogC7659mB.setOnKeyListener(new DialogInterfaceOnKeyListenerC13677wA1(c1401v9, this));
        window.setSoftInputMode(16);
        if (this.hardwareAccelerated) {
            window.addFlags(16777216);
        }
        if (currentActivity != null && (currentActivity.getWindow().getAttributes().flags & 8192) != 0) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        dialogC7659mB.show();
        Activity currentActivity2 = getCurrentActivity();
        if (currentActivity2 != null) {
            DialogC7659mB dialogC7659mB2 = this.dialog;
            if (dialogC7659mB2 == null) {
                throw new IllegalStateException("dialog must exist when we call updateProperties");
            }
            Window window2 = dialogC7659mB2.getWindow();
            if (window2 == null) {
                throw new IllegalStateException("dialog must have window when we call updateProperties");
            }
            Window window3 = currentActivity2.getWindow();
            if (Build.VERSION.SDK_INT > 30) {
                C14213zX1 c14213zX1 = new C14213zX1(window3.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                Vt2 ut2 = i2 >= 35 ? new Ut2(window3, c14213zX1) : i2 >= 30 ? new Tt2(window3, c14213zX1) : new Rt2(window3, c14213zX1);
                C14213zX1 c14213zX12 = new C14213zX1(window2.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                Vt2 ut22 = i3 >= 35 ? new Ut2(window2, c14213zX12) : i3 >= 30 ? new Tt2(window2, c14213zX12) : new Rt2(window2, c14213zX12);
                if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                    ut2.mo6493n();
                    ut22.mo6493n();
                }
                ut22.mo6492m(ut2.mo6490k());
                WindowInsets rootWindowInsets = window3.getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    Qt2 m6113g = Qt2.m6113g(null, rootWindowInsets);
                    Iterator it = Uv2.m7484S(1, 2).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        if (m6113g.f12764a.mo2450q(intValue)) {
                            ut22.mo6494o(intValue);
                        } else {
                            ut22.mo6489i(intValue);
                        }
                    }
                }
            } else {
                window2.getDecorView().setSystemUiVisibility(window3.getDecorView().getSystemUiVisibility());
            }
        }
        window.clearFlags(8);
    }

    /* renamed from: d */
    public final void m16252d() {
        DialogC7659mB dialogC7659mB = this.dialog;
        if (dialogC7659mB == null) {
            throw new IllegalStateException("dialog must exist when we call updateProperties");
        }
        Window window = dialogC7659mB.getWindow();
        if (window == null) {
            throw new IllegalStateException("dialog must have window when we call updateProperties");
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & 1024) != 0) {
                    window.addFlags(1024);
                } else {
                    window.clearFlags(1024);
                }
            }
            if (getNavigationBarTranslucent()) {
                WindowUtilKt.enableEdgeToEdge(window);
            } else {
                WindowUtilKt.disableEdgeToEdge(window);
                WindowUtilKt.setStatusBarTranslucency(window, getStatusBarTranslucent());
            }
            if (this.transparent) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e) {
            AbstractC13498v50.m35064j("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e.getMessage());
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        AbstractC10379bz0.m10865q(accessibilityEvent, "event");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        AbstractC10379bz0.m10865q(viewStructure, "structure");
        this.f26850i.dispatchProvideStructure(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.facebook.react", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final String getAnimationType() {
        return this.animationType;
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) {
        return this.f26850i.getChildAt(i);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.f26850i.getChildCount();
    }

    public final DialogC7659mB getDialog() {
        return this.dialog;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.f26850i.getEventDispatcher$ReactAndroid_release();
    }

    public final boolean getHardwareAccelerated() {
        return this.hardwareAccelerated;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.navigationBarTranslucent || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final InterfaceC13514vA1 getOnRequestCloseListener() {
        return this.onRequestCloseListener;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.onShowListener;
    }

    public final InterfaceC13159t02 getStateWrapper() {
        return this.f26850i.getStateWrapper$ReactAndroid_release();
    }

    public final boolean getStatusBarTranslucent() {
        return this.statusBarTranslucent || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final boolean getTransparent() {
        return this.transparent;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((S92) context).addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m16250b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        m16250b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
        m16251c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.f26850i.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        UiThreadUtil.assertOnUiThread();
        C13351uA1 c13351uA1 = this.f26850i;
        c13351uA1.removeView(c13351uA1.getChildAt(i));
    }

    public final void setAnimationType(String str) {
        this.animationType = str;
        this.f26851j = true;
    }

    public final void setDialogRootViewGroupTestId(String testId) {
        this.f26850i.setTag(2131362458, testId);
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f26850i.setEventDispatcher$ReactAndroid_release(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z) {
        this.hardwareAccelerated = z;
        this.f26851j = true;
    }

    @Override // android.view.View
    public void setId(int id) {
        super.setId(id);
        this.f26850i.setId(id);
    }

    public final void setNavigationBarTranslucent(boolean z) {
        this.navigationBarTranslucent = z;
        this.f26851j = this.f26851j || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setOnRequestCloseListener(InterfaceC13514vA1 interfaceC13514vA1) {
        this.onRequestCloseListener = interfaceC13514vA1;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.onShowListener = onShowListener;
    }

    public final void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f26850i.setStateWrapper$ReactAndroid_release(interfaceC13159t02);
    }

    public final void setStatusBarTranslucent(boolean z) {
        this.statusBarTranslucent = z;
        this.f26851j = this.f26851j || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setTransparent(boolean z) {
        this.transparent = z;
    }
}
