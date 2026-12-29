package p000;

import com.app.gamebooster.turbomodule.icmpping.NativeIcmpPingModule;
import com.app.gamebooster.turbomodule.optimization.NativeOptimizationModule;
import com.app.gamebooster.turbomodule.platform.NativePlatformModule;
import com.facebook.react.bridge.Promise;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class Q51 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f12231a;

    /* renamed from: b */
    public final /* synthetic */ Promise f12232b;

    public /* synthetic */ Q51(int i, Promise promise) {
        this.f12231a = i;
        this.f12232b = promise;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ti2 icmpSinglePing$lambda$1;
        Ti2 icmpSinglePing$lambda$2;
        Ti2 downloadInitialData$lambda$7;
        Ti2 updateInfoAndroid$lambda$18;
        switch (this.f12231a) {
            case 0:
                icmpSinglePing$lambda$1 = NativeIcmpPingModule.icmpSinglePing$lambda$1(this.f12232b, (String) obj);
                return icmpSinglePing$lambda$1;
            case 1:
                icmpSinglePing$lambda$2 = NativeIcmpPingModule.icmpSinglePing$lambda$2(this.f12232b, (String) obj);
                return icmpSinglePing$lambda$2;
            case 2:
                downloadInitialData$lambda$7 = NativeOptimizationModule.downloadInitialData$lambda$7(this.f12232b, (InterfaceC9290Lv0) obj);
                return downloadInitialData$lambda$7;
            default:
                updateInfoAndroid$lambda$18 = NativePlatformModule.getUpdateInfoAndroid$lambda$18(this.f12232b, (C0718Kg) obj);
                return updateInfoAndroid$lambda$18;
        }
    }
}
