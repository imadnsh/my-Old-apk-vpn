package p000;

import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;

/* renamed from: ih */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6774ih implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f47248a;

    /* renamed from: b */
    public final /* synthetic */ C7486jh f47249b;

    public /* synthetic */ C6774ih(C7486jh c7486jh, int i) {
        this.f47248a = i;
        this.f47249b = c7486jh;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f47248a) {
            case 0:
                C7486jh c7486jh = this.f47249b;
                return c7486jh.m31731d().getApplicationInfo().loadLabel(c7486jh.m31731d().getPackageManager()).toString();
            case 1:
                return this.f47249b.m31731d().getPackageName();
            case 2:
                C7486jh c7486jh2 = this.f47249b;
                PackageManager packageManager = c7486jh2.m31731d().getPackageManager();
                AbstractC10379bz0.m10864p(packageManager, "access$getPackageManager(...)");
                String packageName = c7486jh2.m31731d().getPackageName();
                AbstractC10379bz0.m10864p(packageName, "access$getPackageName(...)");
                return AbstractC10379bz0.m10856h(packageManager, packageName).versionName;
            case 3:
                C7486jh c7486jh3 = this.f47249b;
                PackageManager packageManager2 = c7486jh3.m31731d().getPackageManager();
                AbstractC10379bz0.m10864p(packageManager2, "access$getPackageManager(...)");
                String packageName2 = c7486jh3.m31731d().getPackageName();
                AbstractC10379bz0.m10864p(packageName2, "access$getPackageName(...)");
                return String.valueOf((int) (Build.VERSION.SDK_INT >= 28 ? AbstractC10379bz0.m10856h(packageManager2, packageName2).getLongVersionCode() : r0.versionCode));
            default:
                return Settings.Secure.getString(this.f47249b.m31731d().getContentResolver(), "android_id");
        }
    }
}
