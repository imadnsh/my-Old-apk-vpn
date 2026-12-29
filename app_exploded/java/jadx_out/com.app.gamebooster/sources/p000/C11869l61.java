package p000;

import com.app.gamebooster.turbomodule.platform.NativePlatformModule;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import io.sentry.C6826L;
import io.sentry.C7176g;
import io.sentry.InterfaceC6805F2;
import io.sentry.InterfaceC6816I1;
import io.sentry.InterfaceC7168f0;

/* renamed from: l61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C11869l61 implements InterfaceC6816I1, InterfaceC6805F2 {

    /* renamed from: a */
    public final /* synthetic */ int f51367a;

    /* renamed from: b */
    public final /* synthetic */ String f51368b;

    /* renamed from: c */
    public final /* synthetic */ String f51369c;

    public /* synthetic */ C11869l61(String str, String str2, int i) {
        this.f51367a = i;
        this.f51368b = str;
        this.f51369c = str2;
    }

    @Override // io.sentry.InterfaceC6805F2
    /* renamed from: a */
    public C7176g mo30452a(C7176g c7176g, C6826L c6826l) {
        String str = this.f51368b;
        String str2 = this.f51369c;
        Object obj = c7176g.f48729f.get("url");
        String str3 = obj instanceof String ? (String) obj : "";
        if (!C5614g.f40092e.equals(c7176g.f48728e)) {
            return c7176g;
        }
        if ((str == null || !str3.startsWith(str)) && (str2 == null || !str3.startsWith(str2))) {
            return c7176g;
        }
        return null;
    }

    @Override // io.sentry.InterfaceC6816I1
    /* renamed from: h */
    public void mo10650h(InterfaceC7168f0 interfaceC7168f0) {
        switch (this.f51367a) {
            case 0:
                NativePlatformModule.captureNativeRestartFailure$lambda$26(this.f51368b, this.f51369c, interfaceC7168f0);
                break;
            case 1:
                interfaceC7168f0.mo30490q(this.f51368b, this.f51369c);
                break;
            case 2:
                interfaceC7168f0.mo30494u(this.f51369c, this.f51368b);
                break;
            default:
                interfaceC7168f0.mo30486m(this.f51368b, this.f51369c);
                break;
        }
    }
}
