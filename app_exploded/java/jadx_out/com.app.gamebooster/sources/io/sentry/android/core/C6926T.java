package io.sentry.android.core;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.activity.ComponentActivity;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.util.AbstractC7386b;
import java.lang.ref.WeakReference;
import p000.C0673K4;
import p000.C10502cl2;

/* renamed from: io.sentry.android.core.T */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6926T implements ILogger {

    /* renamed from: b */
    public static final C6926T f47825b = new C6926T();

    /* renamed from: a */
    public Object f47826a;

    public /* synthetic */ C6926T(Object obj) {
        this.f47826a = obj;
    }

    /* renamed from: c */
    public static C6926T m30776c(Activity activity, C6948d c6948d) {
        if (activity instanceof ComponentActivity) {
            return new C6926T(((ComponentActivity) activity).getActivityResultRegistry().m6635c("sentry_user_feedback_screenshot_picker", new C0673K4(0), new C10502cl2(c6948d, 20)));
        }
        return null;
    }

    /* renamed from: a */
    public Activity m30777a() {
        WeakReference weakReference = (WeakReference) this.f47826a;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* renamed from: b */
    public Boolean m30778b() {
        boolean z;
        try {
            if (Build.BRAND.startsWith("generic")) {
                if (!Build.DEVICE.startsWith("generic")) {
                }
                z = true;
                return Boolean.valueOf(z);
            }
            String str = Build.FINGERPRINT;
            if (!str.startsWith("generic") && !str.startsWith("unknown")) {
                String str2 = Build.HARDWARE;
                if (!str2.contains("goldfish") && !str2.contains("ranchu")) {
                    String str3 = Build.MODEL;
                    if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion")) {
                        String str4 = Build.PRODUCT;
                        if (!str4.contains("sdk_google") && !str4.contains("google_sdk") && !str4.contains("sdk") && !str4.contains("sdk_x86") && !str4.contains("vbox86p") && !str4.contains("emulator") && !str4.contains("simulator")) {
                            z = false;
                            return Boolean.valueOf(z);
                        }
                    }
                }
            }
            z = true;
            return Boolean.valueOf(z);
        } catch (Throwable th) {
            ((ILogger) this.f47826a).mo30504f(EnumC7361t2.ERROR, "Error checking whether application is running in an emulator.", th);
            return null;
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: d */
    public void mo30503d(EnumC7361t2 enumC7361t2, Throwable th, String str, Object... objArr) {
        if (objArr.length == 0) {
            mo30504f(enumC7361t2, str, th);
        } else {
            mo30504f(enumC7361t2, String.format(str, objArr), th);
        }
    }

    /* renamed from: e */
    public void m30779e(Activity activity) {
        WeakReference weakReference = (WeakReference) this.f47826a;
        if (weakReference == null || weakReference.get() != activity) {
            this.f47826a = new WeakReference(activity);
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: f */
    public void mo30504f(EnumC7361t2 enumC7361t2, String str, Throwable th) {
        String str2 = (String) this.f47826a;
        int i = AbstractC6997l.f48128a[enumC7361t2.ordinal()];
        if (i == 1) {
            Log.i(str2, str, th);
            return;
        }
        if (i == 2) {
            Log.w(str2, str, th);
            return;
        }
        if (i == 3) {
            Log.e(str2, str, th);
        } else if (i != 4) {
            Log.d(str2, str, th);
        } else {
            Log.wtf(str2, str, th);
        }
    }

    @Override // io.sentry.ILogger
    /* renamed from: i */
    public void mo30505i(EnumC7361t2 enumC7361t2, String str, Object... objArr) {
        String str2 = (String) this.f47826a;
        int i = 5;
        if (objArr.length == 0) {
            int i2 = AbstractC6997l.f48128a[enumC7361t2.ordinal()];
            if (i2 == 1) {
                i = 4;
            } else if (i2 != 2) {
                i = i2 != 4 ? 3 : 7;
            }
            Log.println(i, str2, str);
            return;
        }
        int i3 = AbstractC6997l.f48128a[enumC7361t2.ordinal()];
        if (i3 == 1) {
            i = 4;
        } else if (i3 != 2) {
            i = i3 != 4 ? 3 : 7;
        }
        Log.println(i, str2, String.format(str, objArr));
    }

    @Override // io.sentry.ILogger
    /* renamed from: k */
    public boolean mo30506k(EnumC7361t2 enumC7361t2) {
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6926T(int i) {
        this("Sentry");
        switch (i) {
            case 3:
                this.f47826a = new Handler(Looper.getMainLooper());
                break;
            default:
                break;
        }
    }

    public C6926T(ILogger iLogger) {
        AbstractC7386b.m31279t(iLogger, "The ILogger object is required.");
        this.f47826a = iLogger;
    }
}
