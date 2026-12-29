package p000;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: cZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2024cZ extends TC1 {

    /* renamed from: a */
    public final S92 f22593a;

    /* renamed from: b */
    public boolean f22594b;

    /* renamed from: c */
    public boolean f22595c;

    /* renamed from: d */
    public boolean f22596d;

    /* renamed from: e */
    public boolean f22597e;

    /* renamed from: f */
    public TC1 f22598f;

    /* renamed from: g */
    public boolean f22599g;

    /* renamed from: h */
    public C10754eG0 f22600h;

    /* renamed from: i */
    public final C10917fG0 f22601i;

    /* renamed from: j */
    public final I01 f22602j;

    public C2024cZ(S92 s92) {
        super(s92);
        this.f22593a = s92;
        boolean z = this.f22595c;
        C10917fG0 c10917fG0 = new C10917fG0();
        c10917fG0.f44847a = z;
        this.f22601i = c10917fG0;
        this.f22602j = new I01(this, s92, c10917fG0, new C7870p8(0, this, C2024cZ.class, "getKeyboardCallback", "getKeyboardCallback()Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallback;", 0, 4));
        FB1.f4076e = new WeakReference(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C10754eG0 getKeyboardCallback() {
        return this.f22600h;
    }

    public final boolean getActive() {
        return this.f22597e;
    }

    public final C10754eG0 getCallback$react_native_keyboard_controller_release() {
        return this.f22600h;
    }

    public final S92 getReactContext() {
        return this.f22593a;
    }

    /* renamed from: k */
    public final void m11059k() {
        S92 s92 = this.f22593a;
        if (s92.f13719a.getCurrentActivity() != null) {
            this.f22598f = new TC1(getContext());
            ViewGroup m33286n = AbstractC12586pY0.m33286n(s92);
            if (m33286n != null) {
                m33286n.addView(this.f22598f);
            }
            C10754eG0 c10754eG0 = new C10754eG0(this, this, s92, this.f22601i);
            this.f22600h = c10754eG0;
            TC1 tc1 = this.f22598f;
            if (tc1 != null) {
                AbstractC13935xn2.m35859s(tc1, c10754eG0);
                AbstractC12631pn2.m33424m(tc1, this.f22600h);
                if (tc1.isAttachedToWindow()) {
                    tc1.requestApplyInsets();
                } else {
                    tc1.addOnAttachStateChangeListener(new Pn2(0));
                }
            }
        } else {
            int i = AbstractC6440dZ.f43441a;
        }
        I01 i01 = this.f22602j;
        EventDispatcher eventDispatcher = i01.f6150f;
        if (eventDispatcher != null) {
            eventDispatcher.mo86n(i01);
        }
    }

    /* renamed from: l */
    public final void m11060l() {
        C10754eG0 c10754eG0 = this.f22600h;
        if (c10754eG0 != null) {
            c10754eG0.m29026a();
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC1027PP(this.f22598f, 8));
        I01 i01 = this.f22602j;
        EventDispatcher eventDispatcher = i01.f6150f;
        if (eventDispatcher != null) {
            eventDispatcher.mo83c(i01);
        }
    }

    /* renamed from: m */
    public final void m11061m() {
        Window window;
        View decorView;
        S92 s92 = this.f22593a;
        AbstractC10379bz0.m10865q(s92, "<this>");
        Activity currentActivity = s92.getCurrentActivity();
        View rootView = (currentActivity == null || (window = currentActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getRootView();
        if (rootView != null) {
            C0367Fb c0367Fb = new C0367Fb(this, 1);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33424m(rootView, c0367Fb);
        }
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f22599g) {
            m11059k();
        } else {
            this.f22599g = true;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        m11061m();
        if (isAttachedToWindow()) {
            requestApplyInsets();
        } else {
            addOnAttachStateChangeListener(new Pn2(0));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m11060l();
    }

    public final void setActive(boolean z) {
        this.f22597e = z;
        if (z) {
            m11061m();
            m11059k();
        } else {
            m11061m();
            m11060l();
        }
    }

    public final void setCallback$react_native_keyboard_controller_release(C10754eG0 c10754eG0) {
        this.f22600h = c10754eG0;
    }

    public final void setNavigationBarTranslucent(boolean z) {
        this.f22595c = z;
        this.f22601i.f44847a = z;
    }

    public final void setPreserveEdgeToEdge(boolean z) {
        this.f22596d = z;
    }

    public final void setStatusBarTranslucent(boolean z) {
        this.f22594b = z;
    }
}
