package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: uA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13351uA1 extends TC1 implements DJ1 {

    /* renamed from: a */
    public InterfaceC13159t02 f58228a;

    /* renamed from: b */
    public EventDispatcher f58229b;

    /* renamed from: c */
    public int f58230c;

    /* renamed from: d */
    public int f58231d;

    /* renamed from: e */
    public final C9892Wz0 f58232e;

    /* renamed from: f */
    public final C9676Sz0 f58233f;

    public C13351uA1(S92 s92) {
        super(s92);
        this.f58232e = new C9892Wz0(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f58233f = new C9676Sz0(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final S92 getReactContext() {
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        return (S92) context;
    }

    @Override // p000.DJ1
    /* renamed from: a */
    public final void mo1491a(View view, MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        EventDispatcher eventDispatcher = this.f58229b;
        if (eventDispatcher != null) {
            this.f58232e.m8096c(motionEvent, eventDispatcher);
            C9676Sz0 c9676Sz0 = this.f58233f;
            if (c9676Sz0 != null) {
                c9676Sz0.m6891f(view, motionEvent, eventDispatcher);
            }
        }
    }

    @Override // p000.DJ1
    /* renamed from: b */
    public final void mo1492b(View view, MotionEvent motionEvent) {
        if (this.f58229b != null) {
            C9892Wz0 c9892Wz0 = this.f58232e;
            c9892Wz0.getClass();
            c9892Wz0.f17341d = false;
        }
        C9676Sz0 c9676Sz0 = this.f58233f;
        if (c9676Sz0 != null) {
            c9676Sz0.f14287e = -1;
        }
    }

    public final EventDispatcher getEventDispatcher$ReactAndroid_release() {
        return this.f58229b;
    }

    public final InterfaceC13159t02 getStateWrapper$ReactAndroid_release() {
        return this.f58228a;
    }

    @Override // p000.TC1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C9676Sz0 c9676Sz0;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f58229b;
        if (eventDispatcher != null && (c9676Sz0 = this.f58233f) != null) {
            c9676Sz0.handleMotionEvent(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        AbstractC10379bz0.m10865q(accessibilityNodeInfo, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(2131362458);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        C9676Sz0 c9676Sz0;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f58229b;
        if (eventDispatcher != null && (c9676Sz0 = this.f58233f) != null) {
            c9676Sz0.handleMotionEvent(motionEvent, eventDispatcher, true);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // p000.TC1, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f58229b;
        if (eventDispatcher != null) {
            this.f58232e.m8095b(motionEvent, eventDispatcher, getReactContext());
            C9676Sz0 c9676Sz0 = this.f58233f;
            if (c9676Sz0 != null) {
                c9676Sz0.handleMotionEvent(motionEvent, eventDispatcher, true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // p000.TC1, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f58230c = i;
        this.f58231d = i2;
        float m34702W = AbstractC13263th0.m34702W(i);
        float m34702W2 = AbstractC13263th0.m34702W(i2);
        InterfaceC13159t02 interfaceC13159t02 = this.f58228a;
        if (interfaceC13159t02 == null) {
            getReactContext().runOnNativeModulesQueueThread(new C6638gb(this, getReactContext(), 1));
            return;
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putDouble("screenWidth", m34702W);
        writableNativeMap.putDouble("screenHeight", m34702W2);
        interfaceC13159t02.updateState(writableNativeMap);
    }

    @Override // p000.TC1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f58229b;
        if (eventDispatcher != null) {
            this.f58232e.m8095b(motionEvent, eventDispatcher, getReactContext());
            C9676Sz0 c9676Sz0 = this.f58233f;
            if (c9676Sz0 != null) {
                c9676Sz0.handleMotionEvent(motionEvent, eventDispatcher, false);
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void setEventDispatcher$ReactAndroid_release(EventDispatcher eventDispatcher) {
        this.f58229b = eventDispatcher;
    }

    public final void setStateWrapper$ReactAndroid_release(InterfaceC13159t02 interfaceC13159t02) {
        this.f58228a = interfaceC13159t02;
    }
}
