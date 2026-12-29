package p000;

import cl.json.NativeRNShareSpec;
import com.applovin.reactnative.AppLovinMAXPackage;
import com.facebook.react.module.model.ReactModuleInfo;
import com.gantix.JailMonkey.NativeJailMonkeySpec;
import com.reactnativegooglesignin.NativeGoogleSigninSpec;
import com.reactnativekeyboardcontroller.NativeKeyboardControllerSpec;
import com.swmansion.gesturehandler.react.RNGestureHandlerModule;
import com.zoontek.rnedgetoedge.NativeEdgeToEdgeModuleSpec;
import fr.greweb.reactnativeviewshot.NativeRNViewShotSpec;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: Cg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0177Cg implements InterfaceC14003yA1 {

    /* renamed from: a */
    public final /* synthetic */ int f2127a;

    public /* synthetic */ C0177Cg(int i) {
        this.f2127a = i;
    }

    @Override // p000.InterfaceC14003yA1
    /* renamed from: a */
    public final Map mo1277a() {
        Map lambda$getReactModuleInfoProvider$0;
        switch (this.f2127a) {
            case 0:
                lambda$getReactModuleInfoProvider$0 = AppLovinMAXPackage.lambda$getReactModuleInfoProvider$0();
                return lambda$getReactModuleInfoProvider$0;
            case 1:
                return C13157t00.f57499a;
            case 2:
                return AbstractC11112gW0.m29787f0(new Pair(NativeEdgeToEdgeModuleSpec.NAME, new ReactModuleInfo(NativeEdgeToEdgeModuleSpec.NAME, NativeEdgeToEdgeModuleSpec.NAME, false, true, false, true)));
            case 3:
                return AbstractC10949fW0.m29437j0(new Pair("NativeAndroidOverlay", new ReactModuleInfo("NativeAndroidOverlay", "NativeAndroidOverlay", false, false, false, true)), new Pair("NativeApkUpdater", new ReactModuleInfo("NativeApkUpdater", "NativeApkUpdater", false, false, false, true)), new Pair("NativeAuth", new ReactModuleInfo("NativeAuth", "NativeAuth", false, false, false, true)), new Pair("NativeappNetwork", new ReactModuleInfo("NativeappNetwork", "NativeappNetwork", false, false, false, true)), new Pair("NativeappDeviceInfo", new ReactModuleInfo("NativeappDeviceInfo", "NativeappDeviceInfo", false, false, false, true)), new Pair("NativeEventDispatch", new ReactModuleInfo("NativeEventDispatch", "NativeEventDispatch", false, false, false, true)), new Pair("NativeIcmpPing", new ReactModuleInfo("NativeIcmpPing", "NativeIcmpPing", false, false, false, true)), new Pair("NativeLogging", new ReactModuleInfo("NativeLogging", "NativeLogging", false, false, false, true)), new Pair("NativeMgmNotifications", new ReactModuleInfo("NativeMgmNotifications", "NativeMgmNotifications", false, false, false, true)), new Pair("NativeOptimization", new ReactModuleInfo("NativeOptimization", "NativeOptimization", false, false, false, true)), new Pair("NativeLocalNotifications", new ReactModuleInfo("NativeLocalNotifications", "NativeLocalNotifications", false, false, false, true)), new Pair("NativeRamCleaner", new ReactModuleInfo("NativeRamCleaner", "NativeRamCleaner", false, false, false, true)), new Pair("NativePlatform", new ReactModuleInfo("NativePlatform", "NativePlatform", false, false, false, true)), new Pair("NativeSession", new ReactModuleInfo("NativeSession", "NativeSession", false, false, false, true)), new Pair("NativeSpeedTest", new ReactModuleInfo("NativeSpeedTest", "NativeSpeedTest", false, false, false, true)), new Pair("NativeUser", new ReactModuleInfo("NativeUser", "NativeUser", false, false, false, true)), new Pair("NativeVpn", new ReactModuleInfo("NativeVpn", "NativeVpn", false, false, false, true)), new Pair("NativeConnectionStats", new ReactModuleInfo("NativeConnectionStats", "NativeConnectionStats", false, false, false, true)), new Pair("NativeDnsOptimizer", new ReactModuleInfo("NativeDnsOptimizer", "NativeDnsOptimizer", false, false, false, true)), new Pair("NativeWidget", new ReactModuleInfo("NativeWidget", "NativeWidget", false, false, false, true)), new Pair("NativeWebView", new ReactModuleInfo("NativeWebView", "NativeWebView", false, false, false, true)));
            case 4:
                HashMap hashMap = new HashMap();
                hashMap.put(NativeJailMonkeySpec.NAME, new ReactModuleInfo(NativeJailMonkeySpec.NAME, NativeJailMonkeySpec.NAME, false, false, false, true));
                return hashMap;
            case 5:
                HashMap hashMap2 = new HashMap();
                hashMap2.put(NativeKeyboardControllerSpec.NAME, new ReactModuleInfo(NativeKeyboardControllerSpec.NAME, NativeKeyboardControllerSpec.NAME, false, false, false, true));
                hashMap2.put("StatusBarManager", new ReactModuleInfo("StatusBarManager", "StatusBarManager", true, false, false, true));
                return hashMap2;
            case 6:
                return new HashMap();
            case 7:
                HashMap hashMap3 = new HashMap();
                hashMap3.put("NitroModules", new ReactModuleInfo("NitroModules", "NitroModules", false, false, false, true));
                return hashMap3;
            case 8:
                HashMap hashMap4 = new HashMap();
                hashMap4.put("RNCWebViewModule", new ReactModuleInfo("RNCWebViewModule", "RNCWebViewModule", false, false, false, true));
                return hashMap4;
            case 9:
                Annotation annotation = RNGestureHandlerModule.class.getAnnotation(InterfaceC13840xA1.class);
                AbstractC10379bz0.m10862n(annotation);
                InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) annotation;
                return AbstractC10949fW0.m29439l0(new Pair("RNGestureHandlerModule", new ReactModuleInfo(interfaceC13840xA1.name(), RNGestureHandlerModule.class.getName(), interfaceC13840xA1.canOverrideExistingModule(), interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), true)));
            case 10:
                HashMap hashMap5 = new HashMap();
                hashMap5.put(NativeGoogleSigninSpec.NAME, new ReactModuleInfo(NativeGoogleSigninSpec.NAME, NativeGoogleSigninSpec.NAME, false, false, false, true));
                return hashMap5;
            case 11:
                HashMap hashMap6 = new HashMap();
                hashMap6.put("RNSModule", new ReactModuleInfo("RNSModule", "RNSModule", false, false, false, true));
                return hashMap6;
            case 12:
                HashMap hashMap7 = new HashMap();
                hashMap7.put(NativeRNShareSpec.NAME, new ReactModuleInfo(NativeRNShareSpec.NAME, NativeRNShareSpec.NAME, false, false, false, true));
                return hashMap7;
            default:
                HashMap hashMap8 = new HashMap();
                hashMap8.put(NativeRNViewShotSpec.NAME, new ReactModuleInfo(NativeRNViewShotSpec.NAME, NativeRNViewShotSpec.NAME, false, false, false, true));
                return hashMap8;
        }
    }
}
