package com.swmansion.gesturehandler.react;

import android.annotation.TargetApi;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C7720n9;
import p000.C8915Ew1;
import p000.C8969Fw1;
import p000.EnumC9441Op1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC8807Cw1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = RNGestureHandlerButtonViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002\u0002AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0018\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001bH\u0017¢\u0006\u0004\b \u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\"\u0010\u001eJ\u001f\u0010$\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u001bH\u0017¢\u0006\u0004\b$\u0010\u001eJ\u001f\u0010&\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001bH\u0017¢\u0006\u0004\b&\u0010\u001eJ\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u001bH\u0017¢\u0006\u0004\b(\u0010\u001eJ!\u0010*\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010,\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010/\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b0\u0010+J\u001f\u00102\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0013H\u0017¢\u0006\u0004\b2\u0010\u0016J\u001f\u00104\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u000eH\u0017¢\u0006\u0004\b4\u0010\u0012J\u001f\u00106\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u000eH\u0017¢\u0006\u0004\b6\u0010\u0012J!\u00108\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b8\u0010.J\u0017\u00109\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010;H\u0014¢\u0006\u0004\b<\u0010=R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006B"}, m32050d2 = {"Lcom/swmansion/gesturehandler/react/RNGestureHandlerButtonViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LEw1;", "LCw1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LEw1;", AdaptyUiEventListener.VIEW, "", "useDrawableOnForeground", "LTi2;", "setForeground", "(LEw1;Z)V", "", "backgroundColor", "setBackgroundColor", "(LEw1;I)V", "useBorderlessDrawable", "setBorderless", "enabled", "setEnabled", "", Snapshot.BORDER_RADIUS, "setBorderRadius", "(LEw1;F)V", Snapshot.BORDER_TOP_LEFT_RADIUS, "setBorderTopLeftRadius", Snapshot.BORDER_TOP_RIGHT_RADIUS, "setBorderTopRightRadius", Snapshot.BORDER_BOTTOM_LEFT_RADIUS, "setBorderBottomLeftRadius", Snapshot.BORDER_BOTTOM_RIGHT_RADIUS, "setBorderBottomRightRadius", "borderWidth", "setBorderWidth", "borderColor", "setBorderColor", "(LEw1;Ljava/lang/Integer;)V", "borderStyle", "setBorderStyle", "(LEw1;Ljava/lang/String;)V", "rippleColor", "setRippleColor", "rippleRadius", "setRippleRadius", "exclusive", "setExclusive", "touchSoundDisabled", "setTouchSoundDisabled", "pointerEvents", "setPointerEvents", "onAfterUpdateTransaction", "(LEw1;)V", "LUn2;", "getDelegate", "()LUn2;", "mDelegate", "LUn2;", "Companion", "Fw1", "react-native-gesture-handler_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RNGestureHandlerButtonViewManager extends ViewGroupManager<C8915Ew1> implements InterfaceC8807Cw1 {
    public static final C8969Fw1 Companion = new C8969Fw1();
    public static final String REACT_CLASS = "RNGestureHandlerButton";
    private final Un2 mDelegate;

    public RNGestureHandlerButtonViewManager() {
        super(null, 1, null);
        this.mDelegate = new C7720n9(this, 11);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: getDelegate, reason: from getter */
    public Un2 getMDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C8915Ew1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C8915Ew1 c8915Ew1 = new C8915Ew1(context);
        c8915Ew1.f3848l = "solid";
        c8915Ew1.f3849m = true;
        c8915Ew1.f3850n = EnumC9441Op1.f11162e;
        c8915Ew1.f3853q = -1L;
        c8915Ew1.f3854r = -1;
        c8915Ew1.setOnClickListener(C8915Ew1.f3836x);
        c8915Ew1.setClickable(true);
        c8915Ew1.setFocusable(true);
        c8915Ew1.f3852p = true;
        c8915Ew1.setClipChildren(false);
        return c8915Ew1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C8915Ew1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((RNGestureHandlerButtonViewManager) view);
        view.m2041l();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = "backgroundColor")
    public void setBackgroundColor(C8915Ew1 view, int backgroundColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBackgroundColor(backgroundColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_BOTTOM_LEFT_RADIUS)
    public void setBorderBottomLeftRadius(C8915Ew1 view, float borderBottomLeftRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderBottomLeftRadius(borderBottomLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_BOTTOM_RIGHT_RADIUS)
    public void setBorderBottomRightRadius(C8915Ew1 view, float borderBottomRightRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderBottomRightRadius(borderBottomRightRadius);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "borderColor")
    public void setBorderColor(C8915Ew1 view, Integer borderColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderColor(borderColor);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_RADIUS)
    public void setBorderRadius(C8915Ew1 view, float borderRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderRadius(borderRadius);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "borderStyle")
    public void setBorderStyle(C8915Ew1 view, String borderStyle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderStyle(borderStyle);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_TOP_LEFT_RADIUS)
    public void setBorderTopLeftRadius(C8915Ew1 view, float borderTopLeftRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderTopLeftRadius(borderTopLeftRadius);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    @InterfaceC13680wB1(name = Snapshot.BORDER_TOP_RIGHT_RADIUS)
    public void setBorderTopRightRadius(C8915Ew1 view, float borderTopRightRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderTopRightRadius(borderTopRightRadius);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "borderWidth")
    public void setBorderWidth(C8915Ew1 view, float borderWidth) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBorderWidth(borderWidth);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "borderless")
    public void setBorderless(C8915Ew1 view, boolean useBorderlessDrawable) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setUseBorderlessDrawable(useBorderlessDrawable);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "enabled")
    public void setEnabled(C8915Ew1 view, boolean enabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(enabled);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "exclusive")
    public void setExclusive(C8915Ew1 view, boolean exclusive) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setExclusive(exclusive);
    }

    @Override // p000.InterfaceC8807Cw1
    @TargetApi(23)
    @InterfaceC13680wB1(name = "foreground")
    public void setForeground(C8915Ew1 view, boolean useDrawableOnForeground) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setUseDrawableOnForeground(useDrawableOnForeground);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r3.equals("auto") == false) goto L19;
     */
    @Override // p000.InterfaceC8807Cw1
    @p000.InterfaceC13680wB1(name = "pointerEvents")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setPointerEvents(p000.C8915Ew1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L3d
            int r0 = r3.hashCode()
            switch(r0) {
                case -2089141766: goto L2f;
                case -2089112978: goto L23;
                case 3005871: goto L1a;
                case 3387192: goto Lf;
                default: goto Le;
            }
        Le:
            goto L37
        Lf:
            java.lang.String r0 = "none"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L37
            Op1 r3 = p000.EnumC9441Op1.f11159b
            goto L3f
        L1a:
            java.lang.String r0 = "auto"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3d
            goto L37
        L23:
            java.lang.String r0 = "box-only"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L2c
            goto L37
        L2c:
            Op1 r3 = p000.EnumC9441Op1.f11161d
            goto L3f
        L2f:
            java.lang.String r0 = "box-none"
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto L3a
        L37:
            Op1 r3 = p000.EnumC9441Op1.f11162e
            goto L3f
        L3a:
            Op1 r3 = p000.EnumC9441Op1.f11160c
            goto L3f
        L3d:
            Op1 r3 = p000.EnumC9441Op1.f11162e
        L3f:
            r2.setPointerEvents(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.gesturehandler.react.RNGestureHandlerButtonViewManager.setPointerEvents(Ew1, java.lang.String):void");
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "rippleColor")
    public void setRippleColor(C8915Ew1 view, Integer rippleColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRippleColor(rippleColor);
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "rippleRadius")
    public void setRippleRadius(C8915Ew1 view, int rippleRadius) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRippleRadius(Integer.valueOf(rippleRadius));
    }

    @Override // p000.InterfaceC8807Cw1
    @InterfaceC13680wB1(name = "touchSoundDisabled")
    public void setTouchSoundDisabled(C8915Ew1 view, boolean touchSoundDisabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSoundEffectsEnabled(!touchSoundDisabled);
    }
}
