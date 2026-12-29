package p000;

import cl.json.NativeRNShareSpec;
import cl.json.RNShare;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.gantix.JailMonkey.JailMonkeyModule;
import com.gantix.JailMonkey.NativeJailMonkeySpec;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.reactnativecommunity.webview.RNCWebViewModule;
import com.reactnativegooglesignin.NativeGoogleSigninSpec;
import com.reactnativegooglesignin.RNGoogleSigninButtonViewManager;
import com.reactnativegooglesignin.RNGoogleSigninModule;
import com.shopify.reactnative.skia.RNSkiaModule;
import com.shopify.reactnative.skia.SkiaPictureViewManager;
import com.shopify.reactnative.skia.WebGPUViewManager;
import fr.greweb.reactnativeviewshot.NativeRNViewShotSpec;
import fr.greweb.reactnativeviewshot.RNViewShotModule;
import io.sentry.react.C7330i;
import io.sentry.react.NativeRNSentrySpec;
import io.sentry.react.RNSentryModule;
import io.sentry.react.RNSentryOnDrawReporterManager;
import io.sentry.react.replay.RNSentryReplayMaskManager;
import io.sentry.react.replay.RNSentryReplayUnmaskManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* renamed from: Xz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9946Xz0 extends AbstractC11789kf2 {

    /* renamed from: a */
    public final /* synthetic */ int f18173a;

    public /* synthetic */ C9946Xz0(int i) {
        this.f18173a = i;
    }

    @Override // p000.AbstractC0515Hm, p000.InterfaceC12047mB1
    public List createNativeModules(ReactApplicationContext reactApplicationContext) {
        switch (this.f18173a) {
            case 4:
                return Arrays.asList(new RNSkiaModule(reactApplicationContext));
            case 5:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new RNViewShotModule(reactApplicationContext));
                return arrayList;
            default:
                return super.createNativeModules(reactApplicationContext);
        }
    }

    @Override // p000.AbstractC0515Hm, p000.InterfaceC12047mB1
    public List createViewManagers(ReactApplicationContext reactApplicationContext) {
        switch (this.f18173a) {
            case 1:
                ArrayList arrayList = new ArrayList();
                arrayList.add(new RNCWebViewManager());
                return arrayList;
            case 2:
                return Arrays.asList(new RNGoogleSigninButtonViewManager());
            case 3:
            case 5:
            default:
                return super.createViewManagers(reactApplicationContext);
            case 4:
                return Arrays.asList(new SkiaPictureViewManager(), new WebGPUViewManager());
            case 6:
                Object[] objArr = {new RNSentryOnDrawReporterManager(reactApplicationContext), new RNSentryReplayMaskManager(), new RNSentryReplayUnmaskManager()};
                ArrayList arrayList2 = new ArrayList(3);
                for (int i = 0; i < 3; i++) {
                    Object obj = objArr[i];
                    Objects.requireNonNull(obj);
                    arrayList2.add(obj);
                }
                return Collections.unmodifiableList(arrayList2);
        }
    }

    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        switch (this.f18173a) {
            case 0:
                if (str.equals(NativeJailMonkeySpec.NAME)) {
                    return new JailMonkeyModule(reactApplicationContext);
                }
                return null;
            case 1:
                if (str.equals("RNCWebViewModule")) {
                    return new RNCWebViewModule(reactApplicationContext);
                }
                return null;
            case 2:
                if (str.equals(NativeGoogleSigninSpec.NAME)) {
                    return new RNGoogleSigninModule(reactApplicationContext);
                }
                return null;
            case 3:
                if (str.equals(NativeRNShareSpec.NAME)) {
                    return new RNShare(reactApplicationContext);
                }
                return null;
            case 4:
                str.getClass();
                if (str.equals("RNSkiaModule")) {
                    return new RNSkiaModule(reactApplicationContext);
                }
                return null;
            case 5:
                if (str.equals(NativeRNViewShotSpec.NAME)) {
                    return new RNViewShotModule(reactApplicationContext);
                }
                return null;
            default:
                if (NativeRNSentrySpec.NAME.equals(str)) {
                    return new RNSentryModule(reactApplicationContext);
                }
                if ("RNSentryReplayMask".equals(str)) {
                    return new RNSentryReplayMaskManager();
                }
                if ("RNSentryReplayUnmask".equals(str)) {
                    return new RNSentryReplayUnmaskManager();
                }
                return null;
        }
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        switch (this.f18173a) {
            case 0:
                return new C0177Cg(4);
            case 1:
                return new C0177Cg(8);
            case 2:
                return new C0177Cg(10);
            case 3:
                return new C0177Cg(12);
            case 4:
                return new C11187gw1(1);
            case 5:
                return new C0177Cg(13);
            default:
                return new C7330i();
        }
    }
}
