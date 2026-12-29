package p000;

import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.modules.accessibilityinfo.AccessibilityInfoModule;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.modules.blob.BlobModule;
import com.facebook.react.modules.blob.FileReaderModule;
import com.facebook.react.modules.camera.ImageStoreManager;
import com.facebook.react.modules.clipboard.ClipboardModule;
import com.facebook.react.modules.devloading.DevLoadingModule;
import com.facebook.react.modules.devtoolsruntimesettings.ReactDevToolsRuntimeSettingsModule;
import com.facebook.react.modules.dialog.DialogModule;
import com.facebook.react.modules.fresco.FrescoModule;
import com.facebook.react.modules.i18nmanager.I18nManagerModule;
import com.facebook.react.modules.image.ImageLoaderModule;
import com.facebook.react.modules.intent.IntentModule;
import com.facebook.react.modules.network.NetworkingModule;
import com.facebook.react.modules.permissions.PermissionsModule;
import com.facebook.react.modules.reactdevtoolssettings.ReactDevToolsSettingsManagerModule;
import com.facebook.react.modules.share.ShareModule;
import com.facebook.react.modules.sound.SoundManagerModule;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.facebook.react.modules.toast.ToastModule;
import com.facebook.react.modules.vibration.VibrationModule;
import com.facebook.react.modules.websocket.WebSocketModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.facebook.react.uimanager.ViewManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactRawTextManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.ReactVirtualTextViewManager;
import com.facebook.react.views.text.frescosupport.FrescoBasedReactTextInlineImageViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Provider;
import kotlin.Pair;

/* renamed from: nV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12251nV0 extends AbstractC0515Hm implements Vn2 {

    /* renamed from: a */
    public final Object f53248a;

    public C12251nV0() {
        ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
        this.f53248a = AbstractC10949fW0.m29437j0(new Pair(ReactDrawerLayoutManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(6))), new Pair(ReactHorizontalScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(14))), new Pair(ReactHorizontalScrollContainerViewManager.REACT_CLASS, companion.viewManagerSpec(new C0496HT(28))), new Pair(ReactProgressBarViewManager.REACT_CLASS, companion.viewManagerSpec(new C0496HT(29))), new Pair(ReactSafeAreaViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(0))), new Pair(ReactScrollViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(1))), new Pair(ReactSwitchManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(2))), new Pair(SwipeRefreshLayoutManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(3))), new Pair(FrescoBasedReactTextInlineImageViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(4))), new Pair(ReactImageManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(5))), new Pair(ReactModalHostManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(7))), new Pair(ReactRawTextManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(8))), new Pair(ReactTextInputManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(9))), new Pair("RCTText", companion.viewManagerSpec(new C12088mV0(10))), new Pair(ReactViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(11))), new Pair(ReactVirtualTextViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(12))), new Pair(ReactUnimplementedViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(13))));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    @Override // p000.Vn2
    public final ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        AbstractC10379bz0.m10865q(str, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) this.f53248a.get(str);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC0515Hm, p000.InterfaceC12047mB1
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        char c;
        ViewManager reactTextViewManager;
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        ReactDrawerLayoutManager reactDrawerLayoutManager = new ReactDrawerLayoutManager();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        int i = 1;
        ReactHorizontalScrollViewManager reactHorizontalScrollViewManager = new ReactHorizontalScrollViewManager(null, i, 0 == true ? 1 : 0);
        ReactHorizontalScrollContainerViewManager reactHorizontalScrollContainerViewManager = new ReactHorizontalScrollContainerViewManager();
        ReactProgressBarViewManager reactProgressBarViewManager = new ReactProgressBarViewManager();
        ReactScrollViewManager reactScrollViewManager = new ReactScrollViewManager(0 == true ? 1 : 0, i, 0 == true ? 1 : 0);
        ReactSwitchManager reactSwitchManager = new ReactSwitchManager();
        ReactSafeAreaViewManager reactSafeAreaViewManager = new ReactSafeAreaViewManager();
        SwipeRefreshLayoutManager swipeRefreshLayoutManager = new SwipeRefreshLayoutManager();
        FrescoBasedReactTextInlineImageViewManager frescoBasedReactTextInlineImageViewManager = new FrescoBasedReactTextInlineImageViewManager(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        ReactImageManager reactImageManager = new ReactImageManager(null, null, null, 7, null);
        ReactModalHostManager reactModalHostManager = new ReactModalHostManager();
        ReactRawTextManager reactRawTextManager = new ReactRawTextManager();
        ReactTextInputManager reactTextInputManager = new ReactTextInputManager();
        if (((JA1) AbstractC1676ZI.f19141f).enablePreparedTextLayout()) {
            c = 3;
            reactTextViewManager = new PreparedLayoutTextViewManager(objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
        } else {
            c = 3;
            reactTextViewManager = new ReactTextViewManager(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
        }
        ReactViewManager reactViewManager = new ReactViewManager();
        ReactVirtualTextViewManager reactVirtualTextViewManager = new ReactVirtualTextViewManager();
        ReactUnimplementedViewManager reactUnimplementedViewManager = new ReactUnimplementedViewManager();
        ViewManager[] viewManagerArr = new ViewManager[17];
        viewManagerArr[0] = reactDrawerLayoutManager;
        viewManagerArr[1] = reactHorizontalScrollViewManager;
        viewManagerArr[2] = reactHorizontalScrollContainerViewManager;
        viewManagerArr[c] = reactProgressBarViewManager;
        viewManagerArr[4] = reactScrollViewManager;
        viewManagerArr[5] = reactSwitchManager;
        viewManagerArr[6] = reactSafeAreaViewManager;
        viewManagerArr[7] = swipeRefreshLayoutManager;
        viewManagerArr[8] = frescoBasedReactTextInlineImageViewManager;
        viewManagerArr[9] = reactImageManager;
        viewManagerArr[10] = reactModalHostManager;
        viewManagerArr[11] = reactRawTextManager;
        viewManagerArr[12] = reactTextInputManager;
        viewManagerArr[13] = reactTextViewManager;
        viewManagerArr[14] = reactViewManager;
        viewManagerArr[15] = reactVirtualTextViewManager;
        viewManagerArr[16] = reactUnimplementedViewManager;
        return Uv2.m7484S(viewManagerArr);
    }

    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        String str2;
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        if (str.equals("AccessibilityInfo")) {
            return new AccessibilityInfoModule(reactApplicationContext);
        }
        if (str.equals("Appearance")) {
            return new AppearanceModule(reactApplicationContext, null, 2, null);
        }
        if (str.equals("AppState")) {
            return new AppStateModule(reactApplicationContext);
        }
        if (str.equals("BlobModule")) {
            return new BlobModule(reactApplicationContext);
        }
        if (str.equals("DevLoadingView")) {
            return new DevLoadingModule(reactApplicationContext);
        }
        FileReaderModule.Companion.getClass();
        str2 = FileReaderModule.NAME;
        if (str.equals(str2)) {
            return new FileReaderModule(reactApplicationContext);
        }
        if (str.equals("Clipboard")) {
            return new ClipboardModule(reactApplicationContext);
        }
        if (str.equals("DialogManagerAndroid")) {
            return new DialogModule(reactApplicationContext);
        }
        if (str.equals(FrescoModule.NAME)) {
            return new FrescoModule(reactApplicationContext, true, (C14269zr0) null);
        }
        if (str.equals("I18nManager")) {
            return new I18nManagerModule(reactApplicationContext);
        }
        if (str.equals("ImageLoader")) {
            return new ImageLoaderModule(reactApplicationContext);
        }
        if (str.equals("ImageStoreManager")) {
            return new ImageStoreManager(reactApplicationContext);
        }
        if (str.equals("IntentAndroid")) {
            return new IntentModule(reactApplicationContext);
        }
        if (str.equals("NativeAnimatedModule")) {
            if (!((JA1) AbstractC1676ZI.f19141f).cxxNativeAnimatedEnabled()) {
                return new NativeAnimatedModule(reactApplicationContext);
            }
        } else {
            if (str.equals("Networking")) {
                return new NetworkingModule(reactApplicationContext);
            }
            if (str.equals("PermissionsAndroid")) {
                return new PermissionsModule(reactApplicationContext);
            }
            if (str.equals("ShareModule")) {
                return new ShareModule(reactApplicationContext);
            }
            if (str.equals("StatusBarManager")) {
                return new StatusBarModule(reactApplicationContext);
            }
            if (str.equals("SoundManager")) {
                return new SoundManagerModule(reactApplicationContext);
            }
            if (str.equals("ToastAndroid")) {
                return new ToastModule(reactApplicationContext);
            }
            if (str.equals("Vibration")) {
                return new VibrationModule(reactApplicationContext);
            }
            if (str.equals("WebSocketModule")) {
                return new WebSocketModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsSettingsManager")) {
                return new ReactDevToolsSettingsManagerModule(reactApplicationContext);
            }
            if (str.equals("ReactDevToolsRuntimeSettingsModule")) {
                return new ReactDevToolsRuntimeSettingsModule(reactApplicationContext);
            }
        }
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        Class[] clsArr = (Class[]) ((ArrayList) AbstractC7626li.m32302u0(new Class[]{AccessibilityInfoModule.class, AppearanceModule.class, AppStateModule.class, BlobModule.class, DevLoadingModule.class, FileReaderModule.class, ClipboardModule.class, DialogModule.class, FrescoModule.class, I18nManagerModule.class, ImageLoaderModule.class, ImageStoreManager.class, IntentModule.class, ((JA1) AbstractC1676ZI.f19141f).cxxNativeAnimatedEnabled() ? null : NativeAnimatedModule.class, NetworkingModule.class, PermissionsModule.class, ReactDevToolsSettingsManagerModule.class, ReactDevToolsRuntimeSettingsModule.class, ShareModule.class, StatusBarModule.class, SoundManagerModule.class, ToastModule.class, VibrationModule.class, WebSocketModule.class})).toArray(new Class[0]);
        ArrayList arrayList = new ArrayList();
        for (Class cls : clsArr) {
            if (cls.isAnnotationPresent(InterfaceC13840xA1.class)) {
                arrayList.add(cls);
            }
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            Annotation annotation = cls2.getAnnotation(InterfaceC13840xA1.class);
            if (annotation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) annotation;
            linkedHashMap.put(interfaceC13840xA1.name(), new ReactModuleInfo(interfaceC13840xA1.name(), cls2.getName(), interfaceC13840xA1.canOverrideExistingModule(), interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), TurboModule.class.isAssignableFrom(cls2)));
        }
        return new C1541XF(2, linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.Vn2
    public final Collection getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return this.f53248a.keySet();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.AbstractC0515Hm
    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return AbstractC8207tz.m34825u1(this.f53248a.values());
    }
}
