package p000;

import android.os.Trace;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.devsupport.LogBoxModule;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ExceptionsManagerModule;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import com.facebook.react.modules.core.TimingModule;
import com.facebook.react.modules.debug.DevMenuModule;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.facebook.react.modules.debug.SourceCodeModule;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.modules.systeminfo.AndroidInfoModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.ViewManager;
import java.util.HashMap;
import java.util.List;

/* renamed from: YF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1605YF extends AbstractC0515Hm implements InterfaceC12210nB1 {

    /* renamed from: a */
    public final C12207nA1 f18429a;

    /* renamed from: b */
    public final C11718kA1 f18430b;

    /* renamed from: c */
    public final int f18431c;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public C1605YF(C12207nA1 c12207nA1, C11718kA1 c11718kA1, int i) {
        this.f18429a = c12207nA1;
        this.f18430b = c11718kA1;
        this.f18431c = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        C12207nA1 c12207nA1 = this.f18429a;
        InterfaceC0096BS interfaceC0096BS = c12207nA1.f52979i;
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        switch (str.hashCode()) {
            case -2013505529:
                if (str.equals("LogBox")) {
                    AbstractC10379bz0.m10864p(interfaceC0096BS, "getDevSupportManager(...)");
                    return new LogBoxModule(reactApplicationContext, interfaceC0096BS);
                }
                break;
            case -1789797270:
                if (str.equals("Timing")) {
                    AbstractC10379bz0.m10864p(interfaceC0096BS, "getDevSupportManager(...)");
                    return new TimingModule(reactApplicationContext, interfaceC0096BS);
                }
                break;
            case -1633589448:
                if (str.equals("DevSettings")) {
                    AbstractC10379bz0.m10864p(interfaceC0096BS, "getDevSupportManager(...)");
                    return new DevSettingsModule(reactApplicationContext, interfaceC0096BS);
                }
                break;
            case -1520650172:
                if (str.equals("DeviceInfo")) {
                    return new DeviceInfoModule(reactApplicationContext);
                }
                break;
            case -1071344908:
                if (str.equals("DevMenu")) {
                    AbstractC10379bz0.m10864p(interfaceC0096BS, "getDevSupportManager(...)");
                    return new DevMenuModule(reactApplicationContext, interfaceC0096BS);
                }
                break;
            case -1037217463:
                if (str.equals("DeviceEventManager")) {
                    return new DeviceEventManagerModule(reactApplicationContext, this.f18430b);
                }
                break;
            case -790603268:
                if (str.equals("PlatformConstants")) {
                    return new AndroidInfoModule(reactApplicationContext);
                }
                break;
            case 512434409:
                if (str.equals("ExceptionsManager")) {
                    AbstractC10379bz0.m10864p(interfaceC0096BS, "getDevSupportManager(...)");
                    return new ExceptionsManagerModule(interfaceC0096BS);
                }
                break;
            case 881516744:
                if (str.equals("SourceCode")) {
                    return new SourceCodeModule(reactApplicationContext);
                }
                break;
            case 1256514152:
                if (str.equals("HeadlessJsTaskSupport")) {
                    return new HeadlessJsTaskSupportModule(reactApplicationContext);
                }
                break;
            case 1861242489:
                if (str.equals(UIManagerModule.NAME)) {
                    int i = this.f18431c;
                    ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
                    AbstractC13263th0.m34717h("createUIManagerModule");
                    try {
                        return new UIManagerModule(reactApplicationContext, (List<ViewManager>) c12207nA1.m32603f(reactApplicationContext), i);
                    } finally {
                        Trace.endSection();
                        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
                    }
                }
                break;
        }
        throw new IllegalArgumentException("In CoreModulesPackage, could not find Native module for ".concat(str));
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        Class[] clsArr = {AndroidInfoModule.class, DeviceEventManagerModule.class, DeviceInfoModule.class, DevMenuModule.class, DevSettingsModule.class, ExceptionsManagerModule.class, LogBoxModule.class, HeadlessJsTaskSupportModule.class, SourceCodeModule.class, TimingModule.class, UIManagerModule.class};
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 11; i++) {
            Class cls = clsArr[i];
            InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
            if (interfaceC13840xA1 != null) {
                hashMap.put(interfaceC13840xA1.name(), new ReactModuleInfo(interfaceC13840xA1.name(), cls.getName(), interfaceC13840xA1.canOverrideExistingModule(), interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), TurboModule.class.isAssignableFrom(cls)));
            }
        }
        return new C1541XF(0, hashMap);
    }
}
