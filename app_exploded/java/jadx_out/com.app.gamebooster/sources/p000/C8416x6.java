package p000;

import android.content.Context;
import android.util.Log;
import com.adjust.nativemodule.Adjust;
import com.app.gamebooster.BridgeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.oblador.keychain.KeychainModule;
import com.sbaiahmed1.reactnativeblur.ReactNativeBlurSwitchManager;
import com.sbaiahmed1.reactnativeblur.ReactNativeBlurViewManager;
import com.sbaiahmed1.reactnativeblur.ReactNativeLiquidGlassViewManager;
import com.sbaiahmed1.reactnativeblur.ReactNativeProgressiveBlurViewManager;
import io.invertase.firebase.analytics.NativeRNFBTurboAnalytics;
import io.invertase.firebase.app.NativeRNFBTurboApp;
import io.invertase.firebase.config.NativeRNFBTurboConfig;
import io.invertase.firebase.messaging.NativeRNFBTurboMessaging;
import io.invertase.firebase.utils.NativeRNFBTurboUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: x6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8416x6 implements InterfaceC12047mB1 {

    /* renamed from: a */
    public final /* synthetic */ int f60133a;

    public /* synthetic */ C8416x6(int i) {
        this.f60133a = i;
    }

    @Override // p000.InterfaceC12047mB1
    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        switch (this.f60133a) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Adjust(reactApplicationContext));
                return arrayList;
            case 1:
                ArrayList arrayList2 = new ArrayList();
                C7473jU c7473jU = C8364wN.f59684g;
                if (c7473jU == null) {
                    throw new IllegalStateException("KoinApplication has not been started");
                }
                ((F51) AbstractC0804Lz.m4589f(IF1.f6249a, F51.class, (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e, null, null)).m2085a(reactApplicationContext.getFilesDir(), "BridgeModule");
                arrayList2.add(new BridgeModule(reactApplicationContext));
                return arrayList2;
            case 2:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return Uv2.m7483R(new KeychainModule(reactApplicationContext));
            case 3:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return C12994s00.f56619a;
            case 4:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return C12994s00.f56619a;
            case 5:
                return Collections.EMPTY_LIST;
            case 6:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                return C12994s00.f56619a;
            case 7:
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new NativeRNFBTurboAnalytics(reactApplicationContext));
                return arrayList3;
            case 8:
                if (AbstractC10075a61.f19816h == null) {
                    Context applicationContext = reactApplicationContext.getApplicationContext();
                    Log.d("ReactNativeFirebaseApp", "received application context.");
                    AbstractC10075a61.f19816h = applicationContext;
                }
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(new NativeRNFBTurboApp(reactApplicationContext));
                arrayList4.add(new NativeRNFBTurboUtils(reactApplicationContext));
                return arrayList4;
            case 9:
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(new NativeRNFBTurboConfig(reactApplicationContext));
                return arrayList5;
            default:
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(new NativeRNFBTurboMessaging(reactApplicationContext));
                return arrayList6;
        }
    }

    @Override // p000.InterfaceC12047mB1
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.f60133a) {
            case 2:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                break;
            case 3:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                break;
            case 4:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                break;
            case 6:
                AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ReactNativeBlurViewManager());
                arrayList.add(new ReactNativeProgressiveBlurViewManager());
                arrayList.add(new ReactNativeBlurSwitchManager());
                arrayList.add(new ReactNativeLiquidGlassViewManager());
                break;
        }
        return Collections.EMPTY_LIST;
    }
}
