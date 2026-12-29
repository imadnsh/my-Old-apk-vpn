package p000;

import android.content.Context;
import android.os.Build;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: F9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0337F9 implements InterfaceC12777qi0 {

    /* renamed from: f */
    public static boolean f4049f = true;

    /* renamed from: a */
    public final AndroidComposeView f4050a;

    /* renamed from: b */
    public final Object f4051b = new Object();

    /* renamed from: c */
    public Sn2 f4052c;

    /* renamed from: d */
    public boolean f4053d;

    /* renamed from: e */
    public final ComponentCallbacks2C0209D9 f4054e;

    public C0337F9(AndroidComposeView androidComposeView) {
        this.f4050a = androidComposeView;
        ComponentCallbacks2C0209D9 componentCallbacks2C0209D9 = new ComponentCallbacks2C0209D9(this);
        this.f4054e = componentCallbacks2C0209D9;
        if (androidComposeView.isAttachedToWindow()) {
            Context context = androidComposeView.getContext();
            if (!this.f4053d) {
                context.getApplicationContext().registerComponentCallbacks(componentCallbacks2C0209D9);
                this.f4053d = true;
            }
        }
        androidComposeView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(this, 0));
    }

    @Override // p000.InterfaceC12777qi0
    /* renamed from: a */
    public final void mo2116a(C12940ri0 c12940ri0) {
        synchronized (this.f4051b) {
            if (!c12940ri0.f56374s) {
                c12940ri0.f56374s = true;
                c12940ri0.m33937b();
            }
        }
    }

    @Override // p000.InterfaceC12777qi0
    /* renamed from: b */
    public final C12940ri0 mo2117b() {
        InterfaceC13266ti0 c8724Bi0;
        C12940ri0 c12940ri0;
        synchronized (this.f4051b) {
            try {
                AndroidComposeView androidComposeView = this.f4050a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    androidComposeView.getUniqueDrawingId();
                }
                if (i >= 29) {
                    c8724Bi0 = new C14242zi0();
                } else if (f4049f) {
                    try {
                        c8724Bi0 = new C13918xi0(this.f4050a, new C8397wu(), new C8333vu());
                    } catch (Throwable unused) {
                        f4049f = false;
                        c8724Bi0 = new C8724Bi0(m2118c(this.f4050a));
                    }
                } else {
                    c8724Bi0 = new C8724Bi0(m2118c(this.f4050a));
                }
                c12940ri0 = new C12940ri0(c8724Bi0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12940ri0;
    }

    /* renamed from: c */
    public final AbstractC0433GW m2118c(AndroidComposeView androidComposeView) {
        Sn2 sn2 = this.f4052c;
        if (sn2 != null) {
            return sn2;
        }
        Sn2 sn22 = new Sn2(androidComposeView.getContext());
        sn22.setClipChildren(false);
        sn22.setClipToPadding(false);
        sn22.setTag(2131362249, Boolean.TRUE);
        androidComposeView.addView(sn22, -1);
        this.f4052c = sn22;
        return sn22;
    }
}
