package p000;

import com.unity3d.services.core.p020di.UnityAdsModule;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class Zi2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f19532a;

    /* renamed from: b */
    public final /* synthetic */ ApplicationContextProvider f19533b;

    public /* synthetic */ Zi2(ApplicationContextProvider applicationContextProvider, int i) {
        this.f19532a = i;
        this.f19533b = applicationContextProvider;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        File webViewConfigurationDataStore$lambda$3;
        File glInfoDataStore$lambda$2;
        switch (this.f19532a) {
            case 0:
                webViewConfigurationDataStore$lambda$3 = UnityAdsModule.webViewConfigurationDataStore$lambda$3(this.f19533b);
                return webViewConfigurationDataStore$lambda$3;
            default:
                glInfoDataStore$lambda$2 = UnityAdsModule.glInfoDataStore$lambda$2(this.f19533b);
                return glInfoDataStore$lambda$2;
        }
    }
}
