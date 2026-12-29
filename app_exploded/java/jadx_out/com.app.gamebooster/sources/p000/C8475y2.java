package p000;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.system.Os;
import android.view.View;
import com.adapty.internal.crossplatform.CrossplatformHelper;
import com.adapty.react.AdaptyReactModule;
import com.app.gamebooster.BuildConfig;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import com.ironsource.C3373Ee;
import com.ironsource.C3378F1;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.repository.AccelerometerRepository;
import com.unity3d.ads.core.domain.AndroidGetInitializationRequestPayload;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.services.core.properties.SdkProperties;
import io.sentry.android.core.AbstractC6925S;
import java.security.SecureRandom;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;

/* renamed from: y2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8475y2 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f60875a;

    public /* synthetic */ C8475y2(int i) {
        this.f60875a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Handler _init_$lambda$1;
        long elapsedRealtimeNanos;
        CrossplatformHelper crossplatformHelper_delegate$lambda$0;
        boolean isFirstInitInProcess_delegate$lambda$1;
        long elapsedRealtime;
        long initializationTime;
        View.OnApplyWindowInsetsListener m18236c;
        boolean m18279a;
        ExposedFunction storage;
        ExposedFunction showOfferwallAd;
        ExposedFunction writeStorage;
        int i = this.f60875a;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                _init_$lambda$1 = AccelerometerRepository._init_$lambda$1();
                return _init_$lambda$1;
            case 1:
                elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                return Long.valueOf(elapsedRealtimeNanos);
            case 2:
                crossplatformHelper_delegate$lambda$0 = AdaptyReactModule.crossplatformHelper_delegate$lambda$0();
                return crossplatformHelper_delegate$lambda$0;
            case 3:
                isFirstInitInProcess_delegate$lambda$1 = AndroidGetInitializationRequestPayload.isFirstInitInProcess_delegate$lambda$1();
                return Boolean.valueOf(isFirstInitInProcess_delegate$lambda$1);
            case 4:
                HandlerThread handlerThread = new HandlerThread("FrescoAnimationWorker");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 5:
                elapsedRealtime = SystemClock.elapsedRealtime();
                return Long.valueOf(elapsedRealtime);
            case 6:
                initializationTime = SdkProperties.getInitializationTime();
                return Long.valueOf(initializationTime);
            case 7:
                return Os.uname().machine;
            case 8:
                return Locale.getDefault().getDisplayLanguage();
            case 9:
                String replaceFirst = AbstractC1586Xx.f18146a.f22355a.matcher(BuildConfig.VERSION_NAME).replaceFirst("");
                AbstractC10379bz0.m10864p(replaceFirst, "replaceFirst(...)");
                return replaceFirst;
            case 10:
                return AbstractC9327Mm1.m4805l(Build.VERSION.SDK_INT, "Android ");
            case 11:
                return new AX1(AbstractC14007yB2.m36028e(1308617531));
            case 12:
                D02 d02 = AbstractC7697mn.f52749a;
                return null;
            case 13:
                return new C13454uq1(12);
            case 14:
                return Pattern.compile("[-/ ]");
            case 15:
                D02 d022 = AbstractC0681KC.f7768a;
                return null;
            case 16:
                AbstractC6613gC.m29748b("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            case 17:
                return new SecureRandom();
            case 18:
                return AbstractC11112gW0.m29787f0(new Pair(DebuggingOverlayManager.REACT_CLASS, ModuleSpec.INSTANCE.viewManagerSpec(new C1058Ps(26))));
            case 19:
                return C13157t00.f57499a;
            case 20:
                float f = AbstractC6633gW.f45626a;
                return ti2;
            case 21:
                float f2 = AbstractC6633gW.f45626a;
                return Boolean.TRUE;
            case 22:
                m18236c = C3373Ee.m18236c();
                return m18236c;
            case 23:
                List list = AbstractC12843r40.f55929a;
                return ti2;
            case 24:
                try {
                    Object newInstance = F40.class.getConstructor(null).newInstance(null);
                    AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type expo.modules.kotlin.ModulesProvider");
                    return (H11) newInstance;
                } catch (Exception e) {
                    AbstractC6925S.m30752i("ExpoModulesHelper", "Couldn't get expo modules list.", e);
                    return null;
                }
            case 25:
                try {
                    Object invoke = F40.class.getMethod("getPackageList", null).invoke(null, null);
                    AbstractC10379bz0.m10863o(invoke, "null cannot be cast to non-null type kotlin.collections.List<expo.modules.core.interfaces.Package>");
                    return AbstractC8207tz.m34819o1(new C12101mb0(14), (List) invoke);
                } catch (Exception e2) {
                    AbstractC6925S.m30752i("ExpoModulesPackage", "Couldn't get expo package list.", e2);
                    return C12994s00.f56619a;
                }
            case 26:
                m18279a = C3378F1.m18279a();
                return Boolean.valueOf(m18279a);
            case 27:
                storage = CommonAdViewerExposedFunctionsKt.setStorage();
                return storage;
            case 28:
                showOfferwallAd = CommonAdViewerExposedFunctionsKt.showOfferwallAd();
                return showOfferwallAd;
            default:
                writeStorage = CommonAdViewerExposedFunctionsKt.writeStorage();
                return writeStorage;
        }
    }
}
