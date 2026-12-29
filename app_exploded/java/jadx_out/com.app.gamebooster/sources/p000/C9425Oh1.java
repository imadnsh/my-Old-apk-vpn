package p000;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.events.EventDispatcher;

/* renamed from: Oh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9425Oh1 extends TC1 implements DJ1 {

    /* renamed from: a */
    public final S92 f11052a;

    /* renamed from: b */
    public final C9892Wz0 f11053b;

    /* renamed from: c */
    public final C9568Qz0 f11054c;

    /* renamed from: d */
    public EventDispatcher f11055d;

    /* renamed from: e */
    public InterfaceC13159t02 f11056e;

    /* renamed from: f */
    public boolean f11057f;

    public C9425Oh1(S92 s92) {
        super(s92);
        this.f11052a = s92;
        this.f11053b = new C9892Wz0(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            C9568Qz0 c9568Qz0 = new C9568Qz0();
            c9568Qz0.f12837a = new C9676Sz0(this);
            c9568Qz0.f12838b = AbstractC13019s81.m34078U(new C12125mj0(16));
            this.f11054c = c9568Qz0;
        }
    }

    @Override // p000.DJ1
    /* renamed from: a */
    public final void mo1491a(View view, MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        EventDispatcher eventDispatcher = this.f11055d;
        if (eventDispatcher != null) {
            this.f11053b.m8096c(motionEvent, eventDispatcher);
            C9568Qz0 c9568Qz0 = this.f11054c;
            if (c9568Qz0 != null) {
                ((C9676Sz0) c9568Qz0.f12837a).m6891f(view, motionEvent, eventDispatcher);
            }
        }
    }

    @Override // p000.DJ1
    /* renamed from: b */
    public final void mo1492b(View view, MotionEvent motionEvent) {
        if (this.f11055d != null) {
            C9892Wz0 c9892Wz0 = this.f11053b;
            c9892Wz0.getClass();
            c9892Wz0.f17341d = false;
        }
        C9568Qz0 c9568Qz0 = this.f11054c;
        if (c9568Qz0 != null) {
            ((C9676Sz0) c9568Qz0.f12837a).f14287e = -1;
        }
    }

    public final EventDispatcher getEventDispatcher$react_native_keyboard_controller_release() {
        return this.f11055d;
    }

    public final InterfaceC13159t02 getStateWrapper$react_native_keyboard_controller_release() {
        return this.f11056e;
    }

    /* renamed from: i */
    public final void m5317i(int i, int i2) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putDouble("screenWidth", AbstractC13032sC2.m34148B(i));
        writableNativeMap.putDouble("screenHeight", AbstractC13032sC2.m34148B(i2));
        InterfaceC13159t02 interfaceC13159t02 = this.f11056e;
        if (interfaceC13159t02 != null) {
            interfaceC13159t02.updateState(writableNativeMap);
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Point m3479d0 = IK1.m3479d0(this.f11052a);
        m5317i(m3479d0.x, m3479d0.y);
        this.f11057f = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m5317i(0, 0);
        this.f11057f = false;
    }

    @Override // p000.TC1, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C9568Qz0 c9568Qz0;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f11055d;
        if (eventDispatcher != null && (c9568Qz0 = this.f11054c) != null) {
            c9568Qz0.m6146q(motionEvent, eventDispatcher, false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        C9568Qz0 c9568Qz0;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f11055d;
        if (eventDispatcher != null && (c9568Qz0 = this.f11054c) != null) {
            c9568Qz0.m6146q(motionEvent, eventDispatcher, true);
        }
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // p000.TC1, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f11055d;
        if (eventDispatcher != null) {
            try {
                C9892Wz0 c9892Wz0 = this.f11053b;
                c9892Wz0.getClass();
                c9892Wz0.m8095b(motionEvent, eventDispatcher, null);
                C9568Qz0 c9568Qz0 = this.f11054c;
                if (c9568Qz0 != null) {
                    c9568Qz0.m6146q(motionEvent, eventDispatcher, true);
                }
            } catch (RuntimeException unused) {
                int i = AbstractC9479Ph1.f11795a;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // p000.TC1, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m5317i(i, i2);
    }

    @Override // p000.TC1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        EventDispatcher eventDispatcher = this.f11055d;
        if (eventDispatcher != null) {
            try {
                C9892Wz0 c9892Wz0 = this.f11053b;
                c9892Wz0.getClass();
                c9892Wz0.m8095b(motionEvent, eventDispatcher, null);
                C9568Qz0 c9568Qz0 = this.f11054c;
                if (c9568Qz0 != null) {
                    c9568Qz0.m6146q(motionEvent, eventDispatcher, false);
                }
            } catch (RuntimeException unused) {
                int i = AbstractC9479Ph1.f11795a;
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public final void setAttached$react_native_keyboard_controller_release(boolean z) {
        this.f11057f = z;
    }

    public final void setEventDispatcher$react_native_keyboard_controller_release(EventDispatcher eventDispatcher) {
        this.f11055d = eventDispatcher;
    }

    public final void setStateWrapper$react_native_keyboard_controller_release(InterfaceC13159t02 interfaceC13159t02) {
        this.f11056e = interfaceC13159t02;
    }
}
