package com.applovin.impl.sdk;

import android.os.Process;
import android.text.TextUtils;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.sdk.utils.CollectionUtils;
import java.lang.Thread;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.p027io.IOUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: e */
    private static final AppLovinExceptionHandler f25517e = new AppLovinExceptionHandler();

    /* renamed from: a */
    private final Set f25518a = new HashSet(2);

    /* renamed from: b */
    private final AtomicBoolean f25519b = new AtomicBoolean();

    /* renamed from: c */
    private final AtomicBoolean f25520c = new AtomicBoolean();

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f25521d;

    /* renamed from: a */
    private String m14187a(Throwable th, int i) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        return TextUtils.join(IOUtils.LINE_SEPARATOR_UNIX, (StackTraceElement[]) Arrays.copyOf(stackTrace, Math.min(i, stackTrace.length)));
    }

    public static AppLovinExceptionHandler shared() {
        return f25517e;
    }

    public void addSdk(C2782l c2782l) {
        if (this.f25518a.contains(c2782l)) {
            return;
        }
        this.f25518a.add(c2782l);
    }

    public void enable() {
        if (this.f25519b.compareAndSet(false, true)) {
            this.f25521d = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        if (this.f25520c.getAndSet(true)) {
            Process.killProcess(Process.myPid());
            System.exit(1);
            return;
        }
        long j = 500;
        for (C2782l c2782l : this.f25518a) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15050a("AppLovinExceptionHandler", "Detected unhandled exception");
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("top_main_method", th.toString());
            Integer num = (Integer) c2782l.m14652a(C2548c5.f23549P6);
            if (num.intValue() > 0) {
                hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, m14187a(th, num.intValue()));
            }
            c2782l.m14617E().m12568d(C2595h2.f24289b1, hashMap);
            c2782l.m14621G().trackEventSynchronously("paused");
            j = ((Long) c2782l.m14652a(C2548c5.f23821v3)).longValue();
        }
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f25521d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(1);
        }
    }
}
