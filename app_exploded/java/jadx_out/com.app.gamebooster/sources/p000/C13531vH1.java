package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.AbstractC1831x;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.util.HashMap;

/* renamed from: vH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13531vH1 implements Handler.Callback {

    /* renamed from: d */
    public static final C9695Th1 f58950d = new C9695Th1();

    /* renamed from: a */
    public volatile ComponentCallbacks2C13368uH1 f58951a;

    /* renamed from: b */
    public final InterfaceC9740Ud0 f58952b;

    /* renamed from: c */
    public final C9076Hw0 f58953c = new C9076Hw0(f58950d);

    public C13531vH1() {
        this.f58952b = (C13758wj0.f59901f && C13758wj0.f59900e) ? new C12855r80() : new C6505eZ(20);
    }

    /* renamed from: a */
    public static Activity m35107a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m35107a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: b */
    public final ComponentCallbacks2C13368uH1 m35108b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = AbstractC10992fl2.f45181a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (!(Looper.myLooper() == Looper.getMainLooper())) {
                    return m35108b(fragmentActivity.getApplicationContext());
                }
                if (fragmentActivity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                this.f58952b.mo7368g(fragmentActivity);
                Activity m35107a = m35107a(fragmentActivity);
                boolean z = m35107a == null || !m35107a.isFinishing();
                ComponentCallbacks2C2920a m16008a = ComponentCallbacks2C2920a.m16008a(fragmentActivity.getApplicationContext());
                C9076Hw0 c9076Hw0 = this.f58953c;
                HN0 lifecycle = fragmentActivity.getLifecycle();
                AbstractC1831x supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                c9076Hw0.getClass();
                AbstractC10992fl2.m29623a();
                AbstractC10992fl2.m29623a();
                ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH1 = (ComponentCallbacks2C13368uH1) ((HashMap) c9076Hw0.f6090b).get(lifecycle);
                if (componentCallbacks2C13368uH1 != null) {
                    return componentCallbacks2C13368uH1;
                }
                UN0 un0 = new UN0(lifecycle);
                C9695Th1 c9695Th1 = (C9695Th1) c9076Hw0.f6091c;
                V81 v81 = new V81(c9076Hw0, supportFragmentManager);
                c9695Th1.getClass();
                ComponentCallbacks2C13368uH1 componentCallbacks2C13368uH12 = new ComponentCallbacks2C13368uH1(m16008a, un0, v81, fragmentActivity);
                ((HashMap) c9076Hw0.f6090b).put(lifecycle, componentCallbacks2C13368uH12);
                un0.mo2571i(new C10117aO0(c9076Hw0, lifecycle));
                if (z) {
                    componentCallbacks2C13368uH12.onStart();
                }
                return componentCallbacks2C13368uH12;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m35108b(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f58951a == null) {
            synchronized (this) {
                try {
                    if (this.f58951a == null) {
                        this.f58951a = new ComponentCallbacks2C13368uH1(ComponentCallbacks2C2920a.m16008a(context.getApplicationContext()), new C10381bz2(11), new TA1(20), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f58951a;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
