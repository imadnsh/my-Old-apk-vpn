package p000;

import android.content.pm.PackageManager;
import com.android.installreferrer.api.InstallReferrerClient;
import kotlin.jvm.functions.Function1;

/* renamed from: fh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6580fh implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f45122a;

    /* renamed from: b */
    public final /* synthetic */ C7486jh f45123b;

    public /* synthetic */ C6580fh(C7486jh c7486jh, int i) {
        this.f45122a = i;
        this.f45123b = c7486jh;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f45122a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                C7486jh c7486jh = this.f45123b;
                PackageManager packageManager = c7486jh.m31731d().getPackageManager();
                String packageName = c7486jh.m31731d().getPackageName();
                AbstractC10379bz0.m10862n(packageManager);
                AbstractC10379bz0.m10862n(packageName);
                return Double.valueOf(AbstractC10379bz0.m10856h(packageManager, packageName).firstInstallTime);
            case 1:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                C7486jh c7486jh2 = this.f45123b;
                PackageManager packageManager2 = c7486jh2.m31731d().getPackageManager();
                String packageName2 = c7486jh2.m31731d().getPackageName();
                AbstractC10379bz0.m10862n(packageManager2);
                AbstractC10379bz0.m10862n(packageName2);
                return Double.valueOf(AbstractC10379bz0.m10856h(packageManager2, packageName2).lastUpdateTime);
            default:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                InterfaceC11830kt1 interfaceC11830kt1 = (InterfaceC11830kt1) objArr[0];
                StringBuilder sb = new StringBuilder();
                InstallReferrerClient build = InstallReferrerClient.newBuilder(this.f45123b.m31731d()).build();
                build.startConnection(new C0495HS(build, sb, interfaceC11830kt1));
                return Ti2.f14964a;
        }
    }
}
