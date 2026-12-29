package p000;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;

/* renamed from: Pw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9509Pw1 extends TC1 {

    /* renamed from: a */
    public boolean f12057a;

    /* renamed from: b */
    public boolean f12058b;

    /* renamed from: c */
    public C9455Ow1 f12059c;

    @Override // p000.TC1, android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        if (this.f12057a && (AbstractC10887f50.m29293a(motionEvent) || motionEvent.getActionMasked() == 11 || motionEvent.getActionMasked() == 12)) {
            C9455Ow1 c9455Ow1 = this.f12059c;
            AbstractC10379bz0.m10862n(c9455Ow1);
            if (c9455Ow1.m5450a(motionEvent)) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (this.f12057a) {
            C9455Ow1 c9455Ow1 = this.f12059c;
            AbstractC10379bz0.m10862n(c9455Ow1);
            if (c9455Ow1.m5450a(motionEvent)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i */
    public final void m5773i(C8915Ew1 c8915Ew1) {
        C11953lg0 c11953lg0;
        ArrayList<AbstractC11627jg0> m4856e;
        C9455Ow1 c9455Ow1 = this.f12059c;
        if (c9455Ow1 == null || (c11953lg0 = c9455Ow1.f11268b) == null || (m4856e = c11953lg0.f51711b.m4856e(c8915Ew1)) == null) {
            return;
        }
        for (AbstractC11627jg0 abstractC11627jg0 : m4856e) {
            if (abstractC11627jg0 instanceof M61) {
                c11953lg0.m32256g(abstractC11627jg0, c8915Ew1);
                M61 m61 = (M61) abstractC11627jg0;
                abstractC11627jg0.getClass();
                abstractC11627jg0.f50207h = true;
                m61.m31714d();
                m61.mo4104a(false);
                m61.m31718k();
                abstractC11627jg0.f50207h = false;
            }
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z;
        super.onAttachedToWindow();
        if (!this.f12058b) {
            UiThreadUtil.assertOnUiThread();
            for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
                if (parent instanceof C9509Pw1) {
                    z = false;
                    break;
                } else {
                    if (parent instanceof DJ1) {
                        break;
                    }
                }
            }
        }
        z = true;
        this.f12057a = z;
        if (!z) {
            Log.i("ReactNative", "[GESTURE HANDLER] Gesture handler is already enabled for a parent view");
        }
        if (this.f12057a && this.f12059c == null) {
            Context context = getContext();
            AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f12059c = new C9455Ow1((ReactContext) context, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        C9401Nw1 c9401Nw1;
        if (this.f12057a) {
            C9455Ow1 c9455Ow1 = this.f12059c;
            AbstractC10379bz0.m10862n(c9455Ow1);
            if (c9455Ow1.f11268b != null && !c9455Ow1.f11273g && (c9401Nw1 = c9455Ow1.f11269c) != null && c9401Nw1.f50205f == 2) {
                c9401Nw1.mo4104a(false);
                c9401Nw1.m31718k();
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setUnstableForceActive(boolean z) {
        this.f12058b = z;
    }
}
