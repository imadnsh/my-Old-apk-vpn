package com.unity3d.services.ads.offerwall;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.ironsource.C3447Ig;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.core.log.DeviceLog;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C12577pT1;
import p000.C12763qd1;
import p000.C13034sD1;
import p000.InterfaceC12085mT1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.S31;
import p000.U51;

@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u0001:\u00014B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R4\u0010)\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010'j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0012¨\u00065"}, m32050d2 = {"Lcom/unity3d/services/ads/offerwall/OfferwallAdapterBridge;", "", "LSG;", "scope", "", "tapjoyClassName", "<init>", "(LSG;Ljava/lang/String;)V", "Ljava/lang/reflect/InvocationHandler;", "tapjoyPlacementListener", "()Ljava/lang/reflect/InvocationHandler;", "placementObj", "getPlacementName", "(Ljava/lang/Object;)Ljava/lang/String;", "placementName", "getPlacement", "(Ljava/lang/String;)Ljava/lang/Object;", C3447Ig.f28626b, "()Ljava/lang/String;", "", "isConnected", "()Z", "isAdReady", "(Ljava/lang/String;)Z", "LTi2;", "loadAd", "(Ljava/lang/String;)V", C5607h.f39748aj, "LSG;", "Ljava/lang/String;", "LS31;", "Lcom/unity3d/ads/core/domain/offerwall/OfferwallEventData;", "_offerwallEventFlow", "LS31;", "LmT1;", "offerwallEventFlow", "LmT1;", "getOfferwallEventFlow", "()LmT1;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "placementsMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "tapjoyClass$delegate", "Lkotlin/Lazy;", "getTapjoyClass", "()Ljava/lang/Class;", "tapjoyClass", "cachedVersion$delegate", "getCachedVersion", "cachedVersion", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OfferwallAdapterBridge {
    private static final String TAPJOY_CLASS_NAME = "com.tapjoy.Tapjoy";
    private static final String UNKNOWN_VERSION = "0.0.0";
    private final S31 _offerwallEventFlow;

    /* renamed from: cachedVersion$delegate, reason: from kotlin metadata */
    private final Lazy cachedVersion;
    private final InterfaceC12085mT1 offerwallEventFlow;
    private final HashMap<String, Object> placementsMap;
    private final InterfaceC1218SG scope;

    /* renamed from: tapjoyClass$delegate, reason: from kotlin metadata */
    private final Lazy tapjoyClass;
    private final String tapjoyClassName;

    public OfferwallAdapterBridge(InterfaceC1218SG interfaceC1218SG, String str) {
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        AbstractC10379bz0.m10865q(str, "tapjoyClassName");
        this.scope = interfaceC1218SG;
        this.tapjoyClassName = str;
        C12577pT1 m7245d = U51.m7245d(0, 0, null, 7);
        this._offerwallEventFlow = m7245d;
        this.offerwallEventFlow = new C13034sD1(m7245d);
        this.placementsMap = new HashMap<>();
        final int i = 0;
        this.tapjoyClass = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: pd1

            /* renamed from: b */
            public final /* synthetic */ OfferwallAdapterBridge f54942b;

            {
                this.f54942b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Class tapjoyClass_delegate$lambda$1;
                String cachedVersion_delegate$lambda$3;
                switch (i) {
                    case 0:
                        tapjoyClass_delegate$lambda$1 = OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(this.f54942b);
                        return tapjoyClass_delegate$lambda$1;
                    default:
                        cachedVersion_delegate$lambda$3 = OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(this.f54942b);
                        return cachedVersion_delegate$lambda$3;
                }
            }
        });
        final int i2 = 1;
        this.cachedVersion = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: pd1

            /* renamed from: b */
            public final /* synthetic */ OfferwallAdapterBridge f54942b;

            {
                this.f54942b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                Class tapjoyClass_delegate$lambda$1;
                String cachedVersion_delegate$lambda$3;
                switch (i2) {
                    case 0:
                        tapjoyClass_delegate$lambda$1 = OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(this.f54942b);
                        return tapjoyClass_delegate$lambda$1;
                    default:
                        cachedVersion_delegate$lambda$3 = OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(this.f54942b);
                        return cachedVersion_delegate$lambda$3;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$3(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object m34972o;
        Method declaredMethod;
        try {
            Class<?> tapjoyClass = offerwallAdapterBridge.getTapjoyClass();
            m34972o = (String) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod(C3447Ig.f28626b, null)) == null) ? null : declaredMethod.invoke(null, null));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        String str = (String) (m34972o instanceof C11411iI1 ? null : m34972o);
        return str == null ? UNKNOWN_VERSION : str;
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion.getValue();
    }

    private final Object getPlacement(String placementName) {
        return Class.forName(this.tapjoyClassName).getDeclaredMethod("getPlacement", String.class, Class.forName("com.tapjoy.TJPlacementListener")).invoke(null, placementName, Proxy.newProxyInstance(Class.forName("com.tapjoy.TJPlacementListener").getClassLoader(), new Class[]{Class.forName("com.tapjoy.TJPlacementListener")}, tapjoyPlacementListener()));
    }

    private final String getPlacementName(Object placementObj) {
        return (String) placementObj.getClass().getDeclaredMethod("getName", null).invoke(placementObj, null);
    }

    private final Class<?> getTapjoyClass() {
        return (Class) this.tapjoyClass.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class tapjoyClass_delegate$lambda$1(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object m34972o;
        try {
            m34972o = Class.forName(offerwallAdapterBridge.tapjoyClassName);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (Class) m34972o;
    }

    private final InvocationHandler tapjoyPlacementListener() {
        return new C12763qd1(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Object tapjoyPlacementListener$lambda$5(OfferwallAdapterBridge offerwallAdapterBridge, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1508301783:
                    if (name.equals("onContentReady")) {
                        Object obj2 = objArr[0];
                        AbstractC10379bz0.m10864p(obj2, "get(...)");
                        String placementName = offerwallAdapterBridge.getPlacementName(obj2);
                        DeviceLog.debug("Placement content ready: " + placementName);
                        AbstractC13263th0.m34687G(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$3(offerwallAdapterBridge, placementName, null), 3);
                        break;
                    }
                    break;
                case -1482787952:
                    if (name.equals("onContentDismiss")) {
                        Object obj3 = objArr[0];
                        AbstractC10379bz0.m10864p(obj3, "get(...)");
                        String placementName2 = offerwallAdapterBridge.getPlacementName(obj3);
                        DeviceLog.debug("Placement content dismissed: " + placementName2);
                        AbstractC13263th0.m34687G(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$5(offerwallAdapterBridge, placementName2, null), 3);
                        return null;
                    }
                    break;
                case 89925559:
                    if (name.equals("onContentShow")) {
                        Object obj4 = objArr[0];
                        AbstractC10379bz0.m10864p(obj4, "get(...)");
                        String placementName3 = offerwallAdapterBridge.getPlacementName(obj4);
                        DeviceLog.debug("Placement content shown: " + placementName3);
                        AbstractC13263th0.m34687G(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$4(offerwallAdapterBridge, placementName3, null), 3);
                        return null;
                    }
                    break;
                case 1356881459:
                    if (name.equals("onRequestSuccess")) {
                        Object obj5 = objArr[0];
                        AbstractC10379bz0.m10862n(obj5);
                        String placementName4 = offerwallAdapterBridge.getPlacementName(obj5);
                        Boolean bool = (Boolean) obj5.getClass().getDeclaredMethod("isContentAvailable", null).invoke(obj5, null);
                        boolean booleanValue = bool != null ? bool.booleanValue() : false;
                        DeviceLog.debug("Placement request succeeded: " + placementName4 + " - isContentAvailable: " + booleanValue);
                        AbstractC13263th0.m34687G(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$1(booleanValue, offerwallAdapterBridge, placementName4, null), 3);
                        return null;
                    }
                    break;
                case 2137477050:
                    if (name.equals("onRequestFailure")) {
                        Object obj6 = objArr[0];
                        AbstractC10379bz0.m10864p(obj6, "get(...)");
                        String placementName5 = offerwallAdapterBridge.getPlacementName(obj6);
                        offerwallAdapterBridge.placementsMap.remove(placementName5 == null ? "" : placementName5);
                        Object obj7 = objArr[1];
                        DeviceLog.error("Placement request failed: " + placementName5 + " - errorCode: " + ((Integer) obj7.getClass().getField(BackendInternalErrorDeserializer.CODE).get(obj7)) + ", errorMessage: " + ((String) obj7.getClass().getField("message").get(obj7)));
                        AbstractC13263th0.m34687G(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$2(offerwallAdapterBridge, placementName5, null), 3);
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    public final InterfaceC12085mT1 getOfferwallEventFlow() {
        return this.offerwallEventFlow;
    }

    public final String getVersion() {
        return getCachedVersion();
    }

    public final boolean isAdReady(String placementName) {
        AbstractC10379bz0.m10865q(placementName, "placementName");
        Object placement = getPlacement(placementName);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("isContentReady", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(placement, null) : null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isConnected() {
        Object m34972o;
        Method declaredMethod;
        try {
            Class<?> tapjoyClass = getTapjoyClass();
            m34972o = (Boolean) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("isConnected", null)) == null) ? null : declaredMethod.invoke(null, null));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Boolean bool = (Boolean) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadAd(String placementName) {
        AbstractC10379bz0.m10865q(placementName, "placementName");
        Object placement = getPlacement(placementName);
        this.placementsMap.put(placementName, placement);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("requestContent", null) : null;
        if (declaredMethod != null) {
            declaredMethod.invoke(placement, null);
        }
    }

    public final void showAd(String placementName) {
        AbstractC10379bz0.m10865q(placementName, "placementName");
        Object obj = this.placementsMap.get(placementName);
        Method declaredMethod = obj != null ? obj.getClass().getDeclaredMethod("isContentAvailable", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(obj, null) : null);
        if (bool != null ? bool.booleanValue() : false) {
            Method declaredMethod2 = obj != null ? obj.getClass().getDeclaredMethod("showContent", null) : null;
            if (declaredMethod2 != null) {
                declaredMethod2.invoke(obj, null);
            }
        } else {
            AbstractC13263th0.m34687G(this.scope, null, null, new OfferwallAdapterBridge$showAd$1(this, placementName, null), 3);
        }
        this.placementsMap.remove(placementName);
    }

    public /* synthetic */ OfferwallAdapterBridge(InterfaceC1218SG interfaceC1218SG, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1218SG, (i & 2) != 0 ? TAPJOY_CLASS_NAME : str);
    }
}
