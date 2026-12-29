package p000;

import com.app.gamebooster.features.overlay.OverlayService;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.yoga.YogaNative;
import com.ironsource.C3619S9;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.marsounjan.icmp4a.C5469b;
import com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager;
import com.swmansion.gesturehandler.react.RNGestureHandlerRootViewManager;
import com.swmansion.rnscreens.utils.ScreenDummyLayoutHelper;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy;
import com.unity3d.ads.core.domain.HandleDebugSettings;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.IsCronetFallbackAvailable;
import com.unity3d.ads.core.domain.billing.IsBillingClientAvailable;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.core.CronetEngineBuilderFactory;
import com.unity3d.services.core.p020di.ServiceProvider;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class R71 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f12905a;

    public /* synthetic */ R71(int i) {
        this.f12905a = i;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Object m34972o;
        Object m34972o2;
        Object m34972o3;
        Object obj;
        IronSourceError m19581b;
        HandleInvocationsFromAdViewer initialize$lambda$247$lambda$204;
        FIdExistenceDataSource initialize$lambda$247$lambda$231;
        HandleDebugSettings initialize$lambda$247$lambda$241;
        IsBillingClientAvailable initialize$lambda$247$lambda$243;
        GetSafeguardedInitializationPolicy initialize$lambda$247$lambda$245;
        CronetEngineBuilderFactory initialize$lambda$247$lambda$34;
        IsCronetFallbackAvailable initialize$lambda$247$lambda$35;
        switch (this.f12905a) {
            case 0:
                return new C5469b();
            case 1:
                return C13157t00.f57499a;
            case 2:
                int i = OverlayService.f26618t;
                return Ti2.f14964a;
            case 3:
                int i2 = OverlayService.f26618t;
                C10021Zi1 c10021Zi1 = C11637jj1.f50281p;
                C11637jj1 c11637jj1 = C11637jj1.f50282q;
                if (c11637jj1 == null) {
                    synchronized (c10021Zi1) {
                        c11637jj1 = C11637jj1.f50282q;
                        if (c11637jj1 == null) {
                            c11637jj1 = new C11637jj1();
                            C11637jj1.f50282q = c11637jj1;
                        }
                    }
                }
                return c11637jj1;
            case 4:
                return new C8781Cj1();
            case 5:
                C0027AP c0027ap = AbstractC0624JU.f7176a;
                return ExecutorC0554IO.f6345b;
            case 6:
                ModuleSpec.Companion companion = ModuleSpec.INSTANCE;
                return AbstractC10949fW0.m29437j0(new Pair(RNGestureHandlerRootViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(24))), new Pair(RNGestureHandlerButtonViewManager.REACT_CLASS, companion.viewManagerSpec(new C12088mV0(25))));
            case 7:
                C0027AP c0027ap2 = AbstractC0624JU.f7176a;
                return AbstractC1676ZI.m8923b(AbstractC11925lV0.f51611a);
            case 8:
                return new JA1();
            case 9:
                try {
                    m34972o = Class.forName("com.facebook.react.views.scroll.ReactNestedScrollView", false, KB1.class.getClassLoader());
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                return (Class) (m34972o instanceof C11411iI1 ? null : m34972o);
            case 10:
                Class cls = (Class) AbstractC11232hB1.f46155a.getValue();
                if (cls == null) {
                    return null;
                }
                try {
                    m34972o2 = cls.getMethod("getScrollEnabled", null);
                } catch (Throwable th2) {
                    m34972o2 = AbstractC13426uh0.m34972o(th2);
                }
                if (m34972o2 instanceof C11411iI1) {
                    m34972o2 = null;
                }
                Method method = (Method) m34972o2;
                if (method != null) {
                    return method;
                }
                try {
                    m34972o3 = cls.getMethod("isScrollEnabled", null);
                } catch (Throwable th3) {
                    m34972o3 = AbstractC13426uh0.m34972o(th3);
                }
                return (Method) (m34972o3 instanceof C11411iI1 ? null : m34972o3);
            case 11:
                Class cls2 = (Class) AbstractC11232hB1.f46155a.getValue();
                if (cls2 == null) {
                    return null;
                }
                try {
                    Field declaredField = cls2.getDeclaredField("mScrollEnabled");
                    declaredField.setAccessible(true);
                    obj = declaredField;
                } catch (Throwable th4) {
                    obj = AbstractC13426uh0.m34972o(th4);
                }
                return (Field) (obj instanceof C11411iI1 ? null : obj);
            case 12:
                Field declaredField2 = C11398iC1.class.getDeclaredField("backingMap");
                declaredField2.setAccessible(true);
                return declaredField2;
            case 13:
                long jni_YGConfigNewJNI = YogaNative.jni_YGConfigNewJNI();
                Yv2 yv2 = new Yv2();
                if (jni_YGConfigNewJNI == 0) {
                    throw new IllegalStateException("Failed to allocate native memory");
                }
                yv2.f18914a = jni_YGConfigNewJNI;
                YogaNative.jni_YGConfigSetPointScaleFactorJNI(jni_YGConfigNewJNI, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                YogaNative.jni_YGConfigSetErrataJNI(yv2.f18914a, Integer.MAX_VALUE);
                return yv2;
            case 14:
                D02 d02 = AbstractC12393oJ1.f53910a;
                return C0946OA.f10704c;
            case 15:
                m19581b = C3619S9.m19581b();
                return m19581b;
            case 16:
                return new C12887rL1(new LinkedHashMap());
            case 17:
                D02 d022 = AbstractC13539vL1.f58995a;
                return null;
            case 18:
                MM1 mm1 = ScreenDummyLayoutHelper.f41325j;
                return "[RNScreens] Context was null-ed before dummy layout was initialized";
            case 19:
                MM1 mm12 = ScreenDummyLayoutHelper.f41325j;
                return "[RNScreens] ReactContext missing in onHostResume! This should not happen.";
            case 20:
                MM1 mm13 = ScreenDummyLayoutHelper.f41325j;
                return "[RNScreens] Attempt to require missing react context";
            case 21:
                return new HN1(0);
            case 22:
                C1602YC c1602yc = HP1.f5767a;
                return null;
            case 23:
                initialize$lambda$247$lambda$204 = ServiceProvider.initialize$lambda$247$lambda$204();
                return initialize$lambda$247$lambda$204;
            case 24:
                initialize$lambda$247$lambda$231 = ServiceProvider.initialize$lambda$247$lambda$231();
                return initialize$lambda$247$lambda$231;
            case 25:
                initialize$lambda$247$lambda$241 = ServiceProvider.initialize$lambda$247$lambda$241();
                return initialize$lambda$247$lambda$241;
            case 26:
                initialize$lambda$247$lambda$243 = ServiceProvider.initialize$lambda$247$lambda$243();
                return initialize$lambda$247$lambda$243;
            case 27:
                initialize$lambda$247$lambda$245 = ServiceProvider.initialize$lambda$247$lambda$245();
                return initialize$lambda$247$lambda$245;
            case 28:
                initialize$lambda$247$lambda$34 = ServiceProvider.initialize$lambda$247$lambda$34();
                return initialize$lambda$247$lambda$34;
            default:
                initialize$lambda$247$lambda$35 = ServiceProvider.initialize$lambda$247$lambda$35();
                return initialize$lambda$247$lambda$35;
        }
    }
}
