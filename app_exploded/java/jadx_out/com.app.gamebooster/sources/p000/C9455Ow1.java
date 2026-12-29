package p000;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;

/* renamed from: Ow1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9455Ow1 {

    /* renamed from: a */
    public final ReactContext f11267a;

    /* renamed from: b */
    public final C11953lg0 f11268b;

    /* renamed from: c */
    public final C9401Nw1 f11269c;

    /* renamed from: d */
    public final ViewGroup f11270d;

    /* renamed from: e */
    public boolean f11271e;

    /* renamed from: f */
    public boolean f11272f;

    /* renamed from: g */
    public boolean f11273g;

    public C9455Ow1(ReactContext reactContext, C9509Pw1 c9509Pw1) {
        this.f11267a = reactContext;
        UiThreadUtil.assertOnUiThread();
        int id = c9509Pw1.getId();
        NativeModule nativeModule = reactContext.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        AbstractC10379bz0.m10862n(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        C9347Mw1 registry = rNGestureHandlerModule.getRegistry();
        UiThreadUtil.assertOnUiThread();
        ViewParent viewParent = c9509Pw1;
        while (viewParent != null && !(viewParent instanceof DJ1)) {
            viewParent = viewParent.getParent();
        }
        if (viewParent == null) {
            throw new IllegalStateException(("View " + c9509Pw1 + " has not been mounted under ReactRootView").toString());
        }
        ViewGroup viewGroup = (ViewGroup) viewParent;
        this.f11270d = viewGroup;
        Log.i("ReactNative", "[GESTURE HANDLER] Initialize gesture handler for root view " + viewGroup);
        C11953lg0 c11953lg0 = new C11953lg0(c9509Pw1, registry, new C13252td1(2), viewGroup);
        c11953lg0.f51713d = 0.1f;
        this.f11268b = c11953lg0;
        C9401Nw1 c9401Nw1 = new C9401Nw1(this, -id);
        this.f11269c = c9401Nw1;
        registry.m4857f(c9401Nw1);
        registry.m4852a(c9401Nw1.f50203d, id, 3);
        rNGestureHandlerModule.registerRootHelper(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (r3 != 7) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd A[Catch: all -> 0x00d7, LOOP:0: B:21:0x00c7->B:23:0x00cd, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00d7, blocks: (B:20:0x00be, B:21:0x00c7, B:23:0x00cd), top: B:19:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0125 A[LOOP:1: B:39:0x0123->B:40:0x0125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m5450a(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9455Ow1.m5450a(android.view.MotionEvent):boolean");
    }

    /* renamed from: b */
    public final void m5451b() {
        Log.i("ReactNative", "[GESTURE HANDLER] Tearing down gesture handler registered for root view " + this.f11270d);
        NativeModule nativeModule = ((S92) this.f11267a).f13719a.getNativeModule((Class<NativeModule>) RNGestureHandlerModule.class);
        AbstractC10379bz0.m10862n(nativeModule);
        RNGestureHandlerModule rNGestureHandlerModule = (RNGestureHandlerModule) nativeModule;
        C9347Mw1 registry = rNGestureHandlerModule.getRegistry();
        C9401Nw1 c9401Nw1 = this.f11269c;
        AbstractC10379bz0.m10862n(c9401Nw1);
        registry.m4854c(c9401Nw1.f50203d);
        rNGestureHandlerModule.unregisterRootHelper(this);
    }
}
