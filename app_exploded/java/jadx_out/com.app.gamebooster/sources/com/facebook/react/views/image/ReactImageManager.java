package com.facebook.react.views.image;

import android.graphics.PorterDuff;
import android.graphics.Shader;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.horcrux.svg.events.SvgLoadEvent;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC11621je0;
import p000.AbstractC13100sh0;
import p000.AbstractC13498v50;
import p000.AbstractC8541z0;
import p000.AbstractC8978Ga2;
import p000.C10055Zz1;
import p000.C10577dA1;
import p000.C11257hN0;
import p000.EnumC0252Dp;
import p000.EnumC10453cT0;
import p000.EnumC11420iN0;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC13843xB1;
import p000.InterfaceC7607lR;
import p000.InterfaceC8830Dh0;
import p000.InterfaceC9837Vy1;
import p000.S92;

@InterfaceC13840xA1(name = ReactImageManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001TB=\b\u0007\u0012\u001a\b\u0002\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB-\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rB7\b\u0017\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b)\u0010'J!\u0010*\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010(\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b*\u0010'J!\u0010-\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b0\u0010.J\u001f\u00102\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00101\u001a\u00020!H\u0007¢\u0006\u0004\b2\u0010$J'\u00105\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u00103\u001a\u00020+2\u0006\u00104\u001a\u00020!H\u0007¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b8\u0010'J!\u0010:\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b:\u0010'J\u001f\u0010<\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010;\u001a\u00020!H\u0007¢\u0006\u0004\b<\u0010$J!\u0010>\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010=\u001a\u0004\u0018\u00010+H\u0007¢\u0006\u0004\b>\u0010.J\u001f\u0010@\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u0017H\u0007¢\u0006\u0004\b@\u0010\u001bJ\u001f\u0010B\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010A\u001a\u00020+H\u0007¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010D\u001a\u00020\u0017H\u0007¢\u0006\u0004\bE\u0010\u001bJ!\u0010H\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010G\u001a\u0004\u0018\u00010FH\u0007¢\u0006\u0004\bH\u0010IJ\u001b\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000b0JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0002H\u0014¢\u0006\u0004\bM\u0010NR&\u0010\u0004\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010OR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010PR\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010QR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010R¨\u0006U"}, m32050d2 = {"Lcom/facebook/react/views/image/ReactImageManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LdA1;", "Lz0;", "draweeControllerBuilder", "LDh0;", "globalImageLoadListener", "LVy1;", "callerContextFactory", "<init>", "(Lz0;LDh0;LVy1;)V", "", "callerContext", "(Lz0;Ljava/lang/Object;)V", "(Lz0;LDh0;Ljava/lang/Object;)V", "LS92;", "context", "createViewInstance", "(LS92;)LdA1;", "", "getName", "()Ljava/lang/String;", AdaptyUiEventListener.VIEW, "", "accessible", "LTi2;", "setAccessible", "(LdA1;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "sources", "setSrc", "(LdA1;Lcom/facebook/react/bridge/ReadableArray;)V", "setSource", "", "blurRadius", "setBlurRadius", "(LdA1;F)V", "analyticTag", "setInternal_AnalyticsTag", "(LdA1;Ljava/lang/String;)V", "source", "setDefaultSource", "setLoadingIndicatorSource", "", "borderColor", "setBorderColor", "(LdA1;Ljava/lang/Integer;)V", "overlayColor", "setOverlayColor", "borderWidth", "setBorderWidth", FirebaseAnalytics.Param.INDEX, Snapshot.BORDER_RADIUS, "setBorderRadius", "(LdA1;IF)V", "resizeMode", "setResizeMode", "resizeMethod", "setResizeMethod", "resizeMultiplier", "setResizeMultiplier", "tintColor", "setTintColor", "enabled", "setProgressiveRenderingEnabled", "durationMs", "setFadeDuration", "(LdA1;I)V", "shouldNotifyLoadEvents", "setLoadHandlersRegistered", "Lcom/facebook/react/bridge/ReadableMap;", "headers", "setHeaders", "(LdA1;Lcom/facebook/react/bridge/ReadableMap;)V", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "(LdA1;)V", "Lz0;", "LDh0;", "LVy1;", "Ljava/lang/Object;", "Companion", "Zz1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactImageManager extends SimpleViewManager<C10577dA1> {
    public static final C10055Zz1 Companion = new C10055Zz1();
    private static final String ON_ERROR = "onError";
    private static final String ON_LOAD = "onLoad";
    private static final String ON_LOAD_END = "onLoadEnd";
    private static final String ON_LOAD_START = "onLoadStart";
    private static final String ON_PROGRESS = "onProgress";
    public static final String REACT_CLASS = "RCTImageView";
    private static final String REGISTRATION_NAME = "registrationName";
    private Object callerContext;
    private final InterfaceC9837Vy1 callerContextFactory;
    private final AbstractC8541z0 draweeControllerBuilder;
    private final InterfaceC8830Dh0 globalImageLoadListener;

    public ReactImageManager() {
        this(null, null, null, 7, null);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put(AbstractC11621je0.m31695x(4), AbstractC11112gW0.m29787f0(new Pair(REGISTRATION_NAME, ON_LOAD_START)));
        exportedCustomDirectEventTypeConstants.put(AbstractC11621je0.m31695x(5), AbstractC11112gW0.m29787f0(new Pair(REGISTRATION_NAME, ON_PROGRESS)));
        exportedCustomDirectEventTypeConstants.put(SvgLoadEvent.EVENT_NAME, AbstractC11112gW0.m29787f0(new Pair(REGISTRATION_NAME, ON_LOAD)));
        exportedCustomDirectEventTypeConstants.put("topError", AbstractC11112gW0.m29787f0(new Pair(REGISTRATION_NAME, ON_ERROR)));
        exportedCustomDirectEventTypeConstants.put("topLoadEnd", AbstractC11112gW0.m29787f0(new Pair(REGISTRATION_NAME, ON_LOAD_END)));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC13680wB1(name = "accessible")
    public final void setAccessible(C10577dA1 view, boolean accessible) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFocusable(accessible);
    }

    @InterfaceC13680wB1(name = "blurRadius")
    public final void setBlurRadius(C10577dA1 view, float blurRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBlurRadius(blurRadius);
    }

    @InterfaceC13680wB1(customType = "Color", name = "borderColor")
    public final void setBorderColor(C10577dA1 view, Integer borderColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2701j0(view, EnumC10453cT0.f22516b, borderColor);
    }

    @InterfaceC13843xB1(defaultFloat = Float.NaN, names = {Snapshot.BORDER_RADIUS, Snapshot.BORDER_TOP_LEFT_RADIUS, Snapshot.BORDER_TOP_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, Snapshot.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(C10577dA1 view, int index, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2703k0(view, EnumC0252Dp.values()[index], Float.isNaN(borderRadius) ? null : new C11257hN0(borderRadius, EnumC11420iN0.f47086a));
    }

    @InterfaceC13680wB1(name = "borderWidth")
    public final void setBorderWidth(C10577dA1 view, float borderWidth) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC8978Ga2.m2707m0(view, EnumC10453cT0.f22516b, Float.valueOf(borderWidth));
    }

    @InterfaceC13680wB1(name = "defaultSource")
    public final void setDefaultSource(C10577dA1 view, String source) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDefaultSource(source);
    }

    @InterfaceC13680wB1(name = "fadeDuration")
    public final void setFadeDuration(C10577dA1 view, int durationMs) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setFadeDuration(durationMs);
    }

    @InterfaceC13680wB1(name = "headers")
    public final void setHeaders(C10577dA1 view, ReadableMap headers) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (headers != null) {
            view.setHeaders(headers);
        }
    }

    @InterfaceC13680wB1(name = "internal_analyticTag")
    public final void setInternal_AnalyticsTag(C10577dA1 view, String analyticTag) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @InterfaceC13680wB1(name = "shouldNotifyLoadEvents")
    public final void setLoadHandlersRegistered(C10577dA1 view, boolean shouldNotifyLoadEvents) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setShouldNotifyLoadEvents(shouldNotifyLoadEvents);
    }

    @InterfaceC13680wB1(name = "loadingIndicatorSrc")
    public final void setLoadingIndicatorSource(C10577dA1 view, String source) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setLoadingIndicatorSource(source);
    }

    @InterfaceC13680wB1(customType = "Color", name = "overlayColor")
    public final void setOverlayColor(C10577dA1 view, Integer overlayColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (overlayColor == null) {
            view.setOverlayColor(0);
        } else {
            view.setOverlayColor(overlayColor.intValue());
        }
    }

    @InterfaceC13680wB1(name = "progressiveRenderingEnabled")
    public final void setProgressiveRenderingEnabled(C10577dA1 view, boolean enabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setProgressiveRenderingEnabled(enabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r3.equals("auto") == false) goto L22;
     */
    @p000.InterfaceC13680wB1(name = "resizeMethod")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setResizeMethod(p000.C10577dA1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L62
            int r0 = r3.hashCode()
            switch(r0) {
                case -934437708: goto L36;
                case 3005871: goto L2d;
                case 3387192: goto L1e;
                case 109250890: goto Lf;
                default: goto Le;
            }
        Le:
            goto L3e
        Lf:
            java.lang.String r0 = "scale"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L18
            goto L3e
        L18:
            Kr0 r3 = p000.EnumC9228Kr0.f8233c
            r2.setResizeMethod(r3)
            return
        L1e:
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L27
            goto L3e
        L27:
            Kr0 r3 = p000.EnumC9228Kr0.f8234d
            r2.setResizeMethod(r3)
            return
        L2d:
            java.lang.String r0 = "auto"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L62
            goto L3e
        L36:
            java.lang.String r0 = "resize"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5c
        L3e:
            Kr0 r0 = p000.EnumC9228Kr0.f8231a
            r2.setResizeMethod(r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid resize method: '"
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r3 = "'"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r3, r2)
            return
        L5c:
            Kr0 r3 = p000.EnumC9228Kr0.f8232b
            r2.setResizeMethod(r3)
            return
        L62:
            Kr0 r3 = p000.EnumC9228Kr0.f8231a
            r2.setResizeMethod(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.ReactImageManager.setResizeMethod(dA1, java.lang.String):void");
    }

    @InterfaceC13680wB1(name = "resizeMode")
    public final void setResizeMode(C10577dA1 view, String resizeMode) {
        Shader.TileMode tileMode;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScaleType(AbstractC13100sh0.m34348Z(resizeMode));
        if ("contain".equals(resizeMode) || "cover".equals(resizeMode) || "stretch".equals(resizeMode) || "center".equals(resizeMode) || "none".equals(resizeMode)) {
            tileMode = Shader.TileMode.CLAMP;
        } else if ("repeat".equals(resizeMode)) {
            tileMode = Shader.TileMode.REPEAT;
        } else {
            if (resizeMode != null) {
                AbstractC13498v50.m35073s("ReactNative", "Invalid resize mode: '" + resizeMode + "'");
            }
            tileMode = Shader.TileMode.CLAMP;
        }
        view.setTileMode(tileMode);
    }

    @InterfaceC13680wB1(name = "resizeMultiplier")
    public final void setResizeMultiplier(C10577dA1 view, float resizeMultiplier) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (resizeMultiplier < 0.01f) {
            AbstractC13498v50.m35073s("ReactNative", "Invalid resize multiplier: '" + resizeMultiplier + "'");
        }
        view.setResizeMultiplier(resizeMultiplier);
    }

    @InterfaceC13680wB1(name = "source")
    public final void setSource(C10577dA1 view, ReadableArray sources) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSource(sources);
    }

    @InterfaceC13680wB1(name = "src")
    public final void setSrc(C10577dA1 view, ReadableArray sources) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setSource(view, sources);
    }

    @InterfaceC13680wB1(customType = "Color", name = "tintColor")
    public final void setTintColor(C10577dA1 view, Integer tintColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (tintColor == null) {
            view.clearColorFilter();
        } else {
            view.setColorFilter(tintColor.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    public ReactImageManager(AbstractC8541z0 abstractC8541z0) {
        this(abstractC8541z0, null, null, 6, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C10577dA1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        Object obj = this.callerContext;
        if (obj == null) {
            obj = null;
        }
        AbstractC8541z0 abstractC8541z0 = this.draweeControllerBuilder;
        if (abstractC8541z0 == null) {
            abstractC8541z0 = AbstractC11621je0.f50165a.get();
        }
        return new C10577dA1(context, abstractC8541z0, obj);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C10577dA1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((ReactImageManager) view);
        view.m28788d();
    }

    public ReactImageManager(AbstractC8541z0 abstractC8541z0, InterfaceC8830Dh0 interfaceC8830Dh0) {
        this(abstractC8541z0, interfaceC8830Dh0, null, 4, null);
    }

    public /* synthetic */ ReactImageManager(AbstractC8541z0 abstractC8541z0, InterfaceC8830Dh0 interfaceC8830Dh0, InterfaceC9837Vy1 interfaceC9837Vy1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : abstractC8541z0, (i & 2) != 0 ? null : interfaceC8830Dh0, (i & 4) != 0 ? null : interfaceC9837Vy1);
    }

    public ReactImageManager(AbstractC8541z0 abstractC8541z0, InterfaceC8830Dh0 interfaceC8830Dh0, InterfaceC9837Vy1 interfaceC9837Vy1) {
        this.draweeControllerBuilder = abstractC8541z0;
    }

    @InterfaceC7607lR
    public ReactImageManager(AbstractC8541z0 abstractC8541z0, Object obj) {
        this(abstractC8541z0, (InterfaceC8830Dh0) null, (InterfaceC9837Vy1) null);
        this.callerContext = obj;
    }

    @InterfaceC7607lR
    public ReactImageManager(AbstractC8541z0 abstractC8541z0, InterfaceC8830Dh0 interfaceC8830Dh0, Object obj) {
        this(abstractC8541z0, interfaceC8830Dh0, (InterfaceC9837Vy1) null);
        this.callerContext = obj;
    }
}
