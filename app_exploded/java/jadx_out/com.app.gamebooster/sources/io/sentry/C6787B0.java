package io.sentry;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.FrameMetricsAggregator;
import io.sentry.clientreport.C7148c;
import io.sentry.clientreport.EnumC7149d;
import io.sentry.protocol.C7307w;
import io.sentry.transport.InterfaceC7367f;
import io.sentry.util.C7391g;
import io.sentry.util.InterfaceC7389e;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import p000.AbstractC10379bz0;

/* renamed from: io.sentry.B0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C6787B0 implements InterfaceC6795D0, InterfaceC7389e, InterfaceC6800E1, InterfaceC7367f, InterfaceC6816I1 {

    /* renamed from: a */
    public final /* synthetic */ int f47347a;

    public /* synthetic */ C6787B0(int i) {
        this.f47347a = i;
    }

    @Override // io.sentry.transport.InterfaceC7367f
    /* renamed from: a */
    public long mo30437a() {
        return SystemClock.uptimeMillis();
    }

    @Override // io.sentry.InterfaceC6800E1
    /* renamed from: b */
    public void mo8129b(C7171f3 c7171f3) {
    }

    /* renamed from: c */
    public Object m30438c(Context context) {
        PackageManager.PackageInfoFlags of;
        PackageInfo packageInfo;
        String string;
        PackageManager.ApplicationInfoFlags of2;
        ApplicationInfo applicationInfo;
        switch (this.f47347a) {
            case 8:
                try {
                    PackageManager packageManager = context.getPackageManager();
                    String packageName = context.getPackageName();
                    of = PackageManager.PackageInfoFlags.of(0L);
                    packageInfo = packageManager.getPackageInfo(packageName, of);
                    return packageInfo;
                } catch (Throwable unused) {
                    return null;
                }
            case 9:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                } catch (Throwable unused2) {
                    return null;
                }
            case 10:
                try {
                    ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                    int i = applicationInfo2.labelRes;
                    if (i == 0) {
                        CharSequence charSequence = applicationInfo2.nonLocalizedLabel;
                        string = charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo2).toString();
                    } else {
                        string = context.getString(i);
                    }
                    return string;
                } catch (Throwable unused3) {
                    return null;
                }
            case 11:
                try {
                    PackageManager packageManager2 = context.getPackageManager();
                    String packageName2 = context.getPackageName();
                    of2 = PackageManager.ApplicationInfoFlags.of(128L);
                    applicationInfo = packageManager2.getApplicationInfo(packageName2, of2);
                    return applicationInfo;
                } catch (Throwable unused4) {
                    return null;
                }
            default:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                } catch (Throwable unused5) {
                    return null;
                }
        }
    }

    @Override // io.sentry.util.InterfaceC7389e
    /* renamed from: e */
    public Object mo11152e() {
        switch (this.f47347a) {
            case 1:
                return C6864U2.empty();
            case 2:
                return C6864U2.empty();
            case 4:
                return new C6875X1();
            case 6:
                return new FrameMetricsAggregator();
            case 13:
                try {
                    return Build.MODEL.split(" ", -1)[0];
                } catch (Throwable unused) {
                    EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                    return null;
                }
            default:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (EnumC7149d enumC7149d : EnumC7149d.values()) {
                    for (EnumC7261p enumC7261p : EnumC7261p.values()) {
                        concurrentHashMap.put(new C7148c(enumC7149d.getReason(), enumC7261p.getCategory()), new AtomicLong(0L));
                    }
                }
                return Collections.unmodifiableMap(concurrentHashMap);
        }
    }

    @Override // io.sentry.InterfaceC6795D0
    /* renamed from: g */
    public Object mo30427g() {
        return null;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        switch (this.f47347a) {
            case 17:
                AbstractC10379bz0.m10865q(interfaceC7168f0, "it");
                interfaceC7168f0.mo30491r(C7307w.f49159b);
                break;
            case 18:
            default:
                interfaceC7168f0.mo30473T(new C7391g(interfaceC7168f0, 1));
                break;
            case 19:
                interfaceC7168f0.mo30497x();
                break;
        }
    }
}
