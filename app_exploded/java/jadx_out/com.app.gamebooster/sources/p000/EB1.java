package p000;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class EB1 extends FrameLayout implements DJ1, AB1 {

    /* renamed from: a */
    public C12207nA1 f3200a;

    /* renamed from: b */
    public String f3201b;

    /* renamed from: c */
    public Bundle f3202c;

    /* renamed from: d */
    public CB1 f3203d;

    /* renamed from: e */
    public int f3204e;

    /* renamed from: f */
    public boolean f3205f;

    /* renamed from: g */
    public boolean f3206g;

    /* renamed from: h */
    public C9892Wz0 f3207h;

    /* renamed from: i */
    public C9676Sz0 f3208i;

    /* renamed from: j */
    public final C9621Ry1 f3209j;

    /* renamed from: k */
    public boolean f3210k;

    /* renamed from: l */
    public int f3211l;

    /* renamed from: m */
    public int f3212m;

    /* renamed from: n */
    public int f3213n;

    /* renamed from: o */
    public int f3214o;

    /* renamed from: p */
    public int f3215p;

    /* renamed from: q */
    public int f3216q;

    /* renamed from: r */
    public int f3217r;

    /* renamed from: s */
    public final AtomicInteger f3218s;

    public EB1(Context context) {
        super(context);
        this.f3204e = 0;
        this.f3209j = new C9621Ry1(this);
        this.f3210k = false;
        this.f3211l = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f3212m = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f3213n = 0;
        this.f3214o = 0;
        this.f3215p = Integer.MIN_VALUE;
        this.f3216q = Integer.MIN_VALUE;
        this.f3217r = 1;
        this.f3218s = new AtomicInteger(0);
        setRootViewTag(FB1.m2159i0());
        setClipChildren(false);
    }

    private CB1 getCustomGlobalLayoutListener() {
        if (this.f3203d == null) {
            this.f3203d = new CB1(this);
        }
        return this.f3203d;
    }

    @Override // p000.DJ1
    /* renamed from: a */
    public void mo1491a(View view, MotionEvent motionEvent) {
        EventDispatcher m4411y;
        C9676Sz0 c9676Sz0;
        if (m1810i() && (m4411y = LV1.m4411y(getCurrentReactContext(), getUIManagerType())) != null) {
            this.f3207h.m8096c(motionEvent, m4411y);
            if (view == null || (c9676Sz0 = this.f3208i) == null) {
                return;
            }
            c9676Sz0.m6891f(view, motionEvent, m4411y);
        }
    }

    @Override // p000.DJ1
    /* renamed from: b */
    public void mo1492b(View view, MotionEvent motionEvent) {
        if (m1810i() && LV1.m4411y(getCurrentReactContext(), getUIManagerType()) != null) {
            C9892Wz0 c9892Wz0 = this.f3207h;
            c9892Wz0.getClass();
            c9892Wz0.f17341d = false;
            C9676Sz0 c9676Sz0 = this.f3208i;
            if (c9676Sz0 != null) {
                c9676Sz0.f14287e = -1;
            }
        }
    }

    /* renamed from: c */
    public final void m1804c() {
        AbstractC13263th0.m34717h("attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new IllegalViewOperationException("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.f3205f) {
                this.f3205f = true;
                C12207nA1 c12207nA1 = this.f3200a;
                R81.m6236m(c12207nA1);
                c12207nA1.m32599a(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            Trace.endSection();
        }
    }

    /* renamed from: d */
    public void mo1805d(MotionEvent motionEvent, boolean z) {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f3208i == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
            }
        } else {
            EventDispatcher m4411y = LV1.m4411y(getCurrentReactContext(), getUIManagerType());
            if (m4411y != null) {
                this.f3208i.handleMotionEvent(motionEvent, m4411y, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e) {
            mo1807f(e);
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        C9621Ry1 c9621Ry1 = this.f3209j;
        c9621Ry1.getClass();
        AbstractC10379bz0.m10865q(keyEvent, "ev");
        int keyCode = keyEvent.getKeyCode();
        int action = keyEvent.getAction();
        if (action == 1 || action == 0) {
            ?? r3 = C9621Ry1.f13551c;
            if (r3.containsKey(Integer.valueOf(keyCode))) {
                c9621Ry1.m6552a(c9621Ry1.f13553b, action, (String) r3.get(Integer.valueOf(keyCode)));
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Canvas canvas2;
        BlendMode blendMode;
        if (Build.VERSION.SDK_INT >= 29 && AbstractC10351bp2.m10730b(this) == 2 && AbstractC1609YI.m8544z(this)) {
            blendMode = BB1.m465b(view.getTag(2131362333));
            if (blendMode != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendMode);
                canvas2 = canvas;
                canvas2.saveLayer(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            blendMode = null;
        }
        boolean drawChild = super.drawChild(canvas2, view, j);
        if (blendMode != null) {
            canvas2.restore();
        }
        return drawChild;
    }

    /* renamed from: e */
    public void mo1806e(MotionEvent motionEvent) {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f3207h == null) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        EventDispatcher m4411y = LV1.m4411y(getCurrentReactContext(), getUIManagerType());
        if (m4411y != null) {
            this.f3207h.m8095b(motionEvent, m4411y, getCurrentReactContext());
        }
    }

    /* renamed from: f */
    public void mo1807f(StackOverflowError stackOverflowError) {
        if (!mo1808g()) {
            throw new RuntimeException(stackOverflowError);
        }
        getCurrentReactContext().handleException(new IllegalViewOperationException(stackOverflowError.getMessage(), this, stackOverflowError));
    }

    public final void finalize() {
        super.finalize();
        R81.m6235l(!this.f3205f, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    /* renamed from: g */
    public boolean mo1808g() {
        C12207nA1 c12207nA1 = this.f3200a;
        return (c12207nA1 == null || c12207nA1.m32602e() == null) ? false : true;
    }

    public Bundle getAppProperties() {
        return this.f3202c;
    }

    public ReactContext getCurrentReactContext() {
        C12207nA1 c12207nA1 = this.f3200a;
        if (c12207nA1 == null) {
            return null;
        }
        return c12207nA1.m32602e();
    }

    public int getHeightMeasureSpec() {
        return this.f3212m;
    }

    @Override // p000.AB1
    public String getJSModuleName() {
        String str = this.f3201b;
        R81.m6236m(str);
        return str;
    }

    public C12207nA1 getReactInstanceManager() {
        return this.f3200a;
    }

    public ViewGroup getRootViewGroup() {
        return this;
    }

    public int getRootViewTag() {
        return this.f3204e;
    }

    public AtomicInteger getState() {
        return this.f3218s;
    }

    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    @Override // p000.AB1
    public int getUIManagerType() {
        return this.f3217r;
    }

    public int getWidthMeasureSpec() {
        return this.f3211l;
    }

    /* renamed from: h */
    public boolean mo1809h() {
        return this.f3200a != null;
    }

    /* renamed from: i */
    public final boolean m1810i() {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.f3207h == null) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (!ReactFeatureFlags.dispatchPointerEvents || this.f3208i != null) {
            return true;
        }
        AbstractC13498v50.m35073s("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        return false;
    }

    /* renamed from: j */
    public boolean mo1811j() {
        return this.f3205f;
    }

    /* renamed from: k */
    public final void m1812k() {
        AbstractC13263th0.m34717h("ReactRootView.runApplication");
        try {
            if (mo1809h() && mo1811j()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    Trace.endSection();
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.f3210k) {
                    m1814m(this.f3211l, this.f3212m, true);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.f3206g = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
                Trace.endSection();
            }
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: l */
    public final void m1813l(String str, WritableMap writableMap) {
        if (mo1809h()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    /* renamed from: m */
    public final void m1814m(int i, int i2, boolean z) {
        UIManager m4352H;
        int i3;
        int i4;
        int i5;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!mo1809h()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            AbstractC13498v50.m35073s("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean z2 = getUIManagerType() == 2;
        if (z2 && ((i5 = this.f3204e) == 0 || i5 == -1)) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            AbstractC13498v50.m35062h("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (m4352H = LV1.m4352H(currentReactContext, getUIManagerType(), true)) != null) {
            if (z2) {
                Point m29540N = C10987fk0.m29540N(this);
                int i6 = m29540N.x;
                i4 = m29540N.y;
                i3 = i6;
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (z || i3 != this.f3215p || i4 != this.f3216q) {
                m4352H.updateRootLayoutSpecs(getRootViewTag(), i, i2, i3, i4);
            }
            this.f3215p = i3;
            this.f3216q = i4;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (mo1811j()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (mo1811j()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z, i, rect);
            return;
        }
        C9621Ry1 c9621Ry1 = this.f3209j;
        int i2 = c9621Ry1.f13553b;
        if (i2 != -1) {
            c9621Ry1.m6552a(i2, -1, "blur");
        }
        c9621Ry1.f13553b = -1;
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        mo1805d(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        mo1805d(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mo1806e(motionEvent);
        mo1805d(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f3210k && getUIManagerType() == 2) {
            m1814m(this.f3211l, this.f3212m, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x000a, B:5:0x0010, B:9:0x001b, B:13:0x002a, B:14:0x0055, B:18:0x005e, B:19:0x0088, B:21:0x0093, B:23:0x0099, B:24:0x00ae, B:30:0x009f, B:32:0x00a3, B:34:0x00a7, B:36:0x0064, B:38:0x006a, B:41:0x0031, B:43:0x0037), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x000a, B:5:0x0010, B:9:0x001b, B:13:0x002a, B:14:0x0055, B:18:0x005e, B:19:0x0088, B:21:0x0093, B:23:0x0099, B:24:0x00ae, B:30:0x009f, B:32:0x00a3, B:34:0x00a7, B:36:0x0064, B:38:0x006a, B:41:0x0031, B:43:0x0037), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a A[Catch: all -> 0x0017, LOOP:0: B:36:0x0064->B:38:0x006a, LOOP_END, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x000a, B:5:0x0010, B:9:0x001b, B:13:0x002a, B:14:0x0055, B:18:0x005e, B:19:0x0088, B:21:0x0093, B:23:0x0099, B:24:0x00ae, B:30:0x009f, B:32:0x00a3, B:34:0x00a7, B:36:0x0064, B:38:0x006a, B:41:0x0031, B:43:0x0037), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0037 A[Catch: all -> 0x0017, LOOP:1: B:41:0x0031->B:43:0x0037, LOOP_END, TryCatch #0 {all -> 0x0017, blocks: (B:3:0x000a, B:5:0x0010, B:9:0x001b, B:13:0x002a, B:14:0x0055, B:18:0x005e, B:19:0x0088, B:21:0x0093, B:23:0x0099, B:24:0x00ae, B:30:0x009f, B:32:0x00a3, B:34:0x00a7, B:36:0x0064, B:38:0x006a, B:41:0x0031, B:43:0x0037), top: B:2:0x000a }] */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "ReactRootView.onMeasure"
            p000.AbstractC13263th0.m34717h(r0)
            com.facebook.react.bridge.ReactMarkerConstants r0 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START
            com.facebook.react.bridge.ReactMarker.logMarker(r0)
            int r0 = r8.f3211l     // Catch: java.lang.Throwable -> L17
            r1 = 1
            r2 = 0
            if (r9 != r0) goto L1a
            int r0 = r8.f3212m     // Catch: java.lang.Throwable -> L17
            if (r10 == r0) goto L15
            goto L1a
        L15:
            r0 = r2
            goto L1b
        L17:
            r9 = move-exception
            goto Lbb
        L1a:
            r0 = r1
        L1b:
            r8.f3211l = r9     // Catch: java.lang.Throwable -> L17
            r8.f3212m = r10     // Catch: java.lang.Throwable -> L17
            int r3 = android.view.View.MeasureSpec.getMode(r9)     // Catch: java.lang.Throwable -> L17
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r4) goto L2f
            if (r3 != 0) goto L2a
            goto L2f
        L2a:
            int r9 = android.view.View.MeasureSpec.getSize(r9)     // Catch: java.lang.Throwable -> L17
            goto L55
        L2f:
            r9 = r2
            r3 = r9
        L31:
            int r5 = r8.getChildCount()     // Catch: java.lang.Throwable -> L17
            if (r3 >= r5) goto L55
            android.view.View r5 = r8.getChildAt(r3)     // Catch: java.lang.Throwable -> L17
            int r6 = r5.getLeft()     // Catch: java.lang.Throwable -> L17
            int r7 = r5.getMeasuredWidth()     // Catch: java.lang.Throwable -> L17
            int r6 = r6 + r7
            int r7 = r5.getPaddingLeft()     // Catch: java.lang.Throwable -> L17
            int r6 = r6 + r7
            int r5 = r5.getPaddingRight()     // Catch: java.lang.Throwable -> L17
            int r6 = r6 + r5
            int r9 = java.lang.Math.max(r9, r6)     // Catch: java.lang.Throwable -> L17
            int r3 = r3 + 1
            goto L31
        L55:
            int r3 = android.view.View.MeasureSpec.getMode(r10)     // Catch: java.lang.Throwable -> L17
            if (r3 == r4) goto L63
            if (r3 != 0) goto L5e
            goto L63
        L5e:
            int r10 = android.view.View.MeasureSpec.getSize(r10)     // Catch: java.lang.Throwable -> L17
            goto L88
        L63:
            r10 = r2
        L64:
            int r3 = r8.getChildCount()     // Catch: java.lang.Throwable -> L17
            if (r2 >= r3) goto L88
            android.view.View r3 = r8.getChildAt(r2)     // Catch: java.lang.Throwable -> L17
            int r4 = r3.getTop()     // Catch: java.lang.Throwable -> L17
            int r5 = r3.getMeasuredHeight()     // Catch: java.lang.Throwable -> L17
            int r4 = r4 + r5
            int r5 = r3.getPaddingTop()     // Catch: java.lang.Throwable -> L17
            int r4 = r4 + r5
            int r3 = r3.getPaddingBottom()     // Catch: java.lang.Throwable -> L17
            int r4 = r4 + r3
            int r10 = java.lang.Math.max(r10, r4)     // Catch: java.lang.Throwable -> L17
            int r2 = r2 + 1
            goto L64
        L88:
            r8.setMeasuredDimension(r9, r10)     // Catch: java.lang.Throwable -> L17
            r8.f3210k = r1     // Catch: java.lang.Throwable -> L17
            boolean r2 = r8.mo1809h()     // Catch: java.lang.Throwable -> L17
            if (r2 == 0) goto L9d
            boolean r2 = r8.mo1811j()     // Catch: java.lang.Throwable -> L17
            if (r2 != 0) goto L9d
            r8.m1804c()     // Catch: java.lang.Throwable -> L17
            goto Lae
        L9d:
            if (r0 != 0) goto La7
            int r0 = r8.f3213n     // Catch: java.lang.Throwable -> L17
            if (r0 != r9) goto La7
            int r0 = r8.f3214o     // Catch: java.lang.Throwable -> L17
            if (r0 == r10) goto Lae
        La7:
            int r0 = r8.f3211l     // Catch: java.lang.Throwable -> L17
            int r2 = r8.f3212m     // Catch: java.lang.Throwable -> L17
            r8.m1814m(r0, r2, r1)     // Catch: java.lang.Throwable -> L17
        Lae:
            r8.f3213n = r9     // Catch: java.lang.Throwable -> L17
            r8.f3214o = r10     // Catch: java.lang.Throwable -> L17
            com.facebook.react.bridge.ReactMarkerConstants r9 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END
            com.facebook.react.bridge.ReactMarker.logMarker(r9)
            android.os.Trace.endSection()
            return
        Lbb:
            com.facebook.react.bridge.ReactMarkerConstants r10 = com.facebook.react.bridge.ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END
            com.facebook.react.bridge.ReactMarker.logMarker(r10)
            android.os.Trace.endSection()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.EB1.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mo1806e(motionEvent);
        mo1805d(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.f3206g) {
            this.f3206g = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.f3204e);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!mo1808g() || !mo1811j()) {
            AbstractC13498v50.m35073s("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
            return;
        }
        C9621Ry1 c9621Ry1 = this.f3209j;
        c9621Ry1.getClass();
        AbstractC10379bz0.m10865q(view2, "newFocusedView");
        if (c9621Ry1.f13553b != view2.getId()) {
            int i = c9621Ry1.f13553b;
            if (i != -1) {
                c9621Ry1.m6552a(i, -1, "blur");
            }
            c9621Ry1.f13553b = view2.getId();
            c9621Ry1.m6552a(view2.getId(), -1, "focus");
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.f3202c = bundle;
        int i = this.f3204e;
        if (i == 0 || i == -1) {
            return;
        }
        m1812k();
    }

    public void setEventListener(DB1 db1) {
    }

    public void setIsFabric(boolean z) {
        this.f3217r = z ? 2 : 1;
    }

    public void setRootViewTag(int i) {
        this.f3204e = i;
    }

    public void setShouldLogContentAppeared(boolean z) {
        this.f3206g = z;
    }
}
