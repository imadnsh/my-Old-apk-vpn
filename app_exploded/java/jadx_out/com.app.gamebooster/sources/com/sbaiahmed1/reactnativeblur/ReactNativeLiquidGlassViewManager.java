package com.sbaiahmed1.reactnativeblur;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11842kx1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;
import p000.XA1;
import p000.YA1;
import p000.ZA1;

@InterfaceC13840xA1(name = ReactNativeLiquidGlassViewManager.NAME)
@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0007\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u00018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\"\u0010\u0018J!\u0010$\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020\u001dH\u0017¢\u0006\u0004\b$\u0010 J!\u0010'\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020%H\u0017¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010)\u001a\u00020%H\u0017¢\u0006\u0004\b*\u0010(J!\u0010,\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010+\u001a\u00020%H\u0017¢\u0006\u0004\b,\u0010(J!\u0010.\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010-\u001a\u00020%H\u0017¢\u0006\u0004\b.\u0010(J!\u00100\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010/\u001a\u00020%H\u0017¢\u0006\u0004\b0\u0010(J\u0017\u00101\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, m32050d2 = {"Lcom/sbaiahmed1/reactnativeblur/ReactNativeLiquidGlassViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LXA1;", "LZA1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LXA1;", AdaptyUiEventListener.VIEW, "glassType", "LTi2;", "setGlassType", "(LXA1;Ljava/lang/String;)V", "", "glassTintColor", "setGlassTintColor", "(LXA1;Ljava/lang/Integer;)V", "", "glassOpacity", "setGlassOpacity", "(LXA1;D)V", "", "isInteractive", "setIsInteractive", "(LXA1;Z)V", "reducedTransparencyFallbackColor", "setReducedTransparencyFallbackColor", "ignoreSafeArea", "setIgnoreSafeArea", "", Snapshot.BORDER_RADIUS, "setBorderRadius", "(LXA1;F)V", Snapshot.BORDER_TOP_LEFT_RADIUS, "setBorderTopLeftRadius", Snapshot.BORDER_TOP_RIGHT_RADIUS, "setBorderTopRightRadius", Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "setBorderBottomLeftRadius", Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, "setBorderBottomRightRadius", "onDropViewInstance", "(LXA1;)V", "needsCustomLayoutForChildren", "()Z", "mDelegate", "LUn2;", "Companion", "YA1", "sbaiahmed1_react-native-blur_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactNativeLiquidGlassViewManager extends ViewGroupManager<XA1> implements ZA1 {
    public static final YA1 Companion = new YA1();
    public static final String NAME = "ReactNativeLiquidGlassView";
    private final Un2 mDelegate;

    public ReactNativeLiquidGlassViewManager() {
        super(null, 1, null);
        this.mDelegate = new C11842kx1(this, 28);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: getDelegate, reason: from getter */
    public Un2 getMDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public XA1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new XA1(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(XA1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance((ReactNativeLiquidGlassViewManager) view);
        view.m8155c();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_BOTTOM_LEFT_RADIUS)
    public void setBorderBottomLeftRadius(XA1 view, float borderBottomLeftRadius) {
        if (view != null) {
            view.setBorderBottomLeftRadius(borderBottomLeftRadius);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)
    public void setBorderBottomRightRadius(XA1 view, float borderBottomRightRadius) {
        if (view != null) {
            view.setBorderBottomRightRadius(borderBottomRightRadius);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_RADIUS)
    public void setBorderRadius(XA1 view, float borderRadius) {
        if (view != null) {
            view.setBorderRadius(borderRadius);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_TOP_LEFT_RADIUS)
    public void setBorderTopLeftRadius(XA1 view, float borderTopLeftRadius) {
        if (view != null) {
            view.setBorderTopLeftRadius(borderTopLeftRadius);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_TOP_RIGHT_RADIUS)
    public void setBorderTopRightRadius(XA1 view, float borderTopRightRadius) {
        if (view != null) {
            view.setBorderTopRightRadius(borderTopRightRadius);
        }
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(name = "glassOpacity")
    public void setGlassOpacity(XA1 view, double glassOpacity) {
        if (view != null) {
            view.setGlassOpacity((float) glassOpacity);
        }
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(customType = "Color", name = "glassTintColor")
    public void setGlassTintColor(XA1 view, Integer glassTintColor) {
        if (view != null) {
            view.setGlassTintColor(glassTintColor);
        }
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(name = "glassType")
    public void setGlassType(XA1 view, String glassType) {
        if (view != null) {
            if (glassType == null) {
                glassType = "clear";
            }
            view.setGlassType(glassType);
        }
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(name = "ignoreSafeArea")
    public void setIgnoreSafeArea(XA1 view, boolean ignoreSafeArea) {
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(name = "isInteractive")
    public void setIsInteractive(XA1 view, boolean isInteractive) {
        if (view != null) {
            view.setIsInteractive(isInteractive);
        }
    }

    @Override // p000.ZA1
    @InterfaceC13680wB1(customType = "Color", name = "reducedTransparencyFallbackColor")
    public void setReducedTransparencyFallbackColor(XA1 view, Integer reducedTransparencyFallbackColor) {
    }
}
