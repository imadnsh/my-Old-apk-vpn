package com.facebook.react.views.switchview;

import android.content.Context;
import android.view.View;
import android.widget.CompoundButton;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11330hp2;
import p000.AbstractC13263th0;
import p000.C12376oC1;
import p000.C12542pC1;
import p000.C12705qC1;
import p000.C12868rC1;
import p000.C7720n9;
import p000.C9201Kd1;
import p000.EnumC10372bw2;
import p000.InterfaceC1173Ra;
import p000.InterfaceC13680wB1;
import p000.LV1;
import p000.S92;
import p000.Un2;

@Metadata(m32049d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u0004:\u0001JB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001e\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0019H\u0017¢\u0006\u0004\b \u0010\u001cJ\u001f\u0010\"\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\"\u0010\u001cJ!\u0010$\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b&\u0010%J!\u0010'\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b'\u0010%J!\u0010(\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b(\u0010%J!\u0010)\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b)\u0010%J\u001f\u0010*\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b*\u0010\u001cJ\u001f\u0010,\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00022\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u000203H\u0014¢\u0006\u0004\b4\u00105J_\u0010D\u001a\u00020C2\u0006\u0010\u0010\u001a\u0002062\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u0001072\b\u0010:\u001a\u0004\u0018\u0001072\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020=2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010F\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0019H\u0002¢\u0006\u0004\bF\u0010\u001cR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, m32050d2 = {"Lcom/facebook/react/views/switchview/ReactSwitchManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "LoC1;", "LrC1;", "LRa;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "createShadowNodeInstance", "()LrC1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "LS92;", "context", "createViewInstance", "(LS92;)LoC1;", AdaptyUiEventListener.VIEW, "", "backgroundColor", "LTi2;", "setBackgroundColor", "(LoC1;I)V", "", C5266r2.f37147e, "setDisabled", "(LoC1;Z)V", "enabled", "setEnabled", "on", "setOn", "value", "setValue", C5126m4.i.f35949V, "setThumbTintColor", "(LoC1;Ljava/lang/Integer;)V", "setThumbColor", "setTrackColorForFalse", "setTrackColorForTrue", "setTrackTintColor", "setNativeValue", "reactContext", "addEventEmitters", "(LS92;LoC1;)V", "root", "", "extraData", "updateExtraData", "(LoC1;Ljava/lang/Object;)V", "LUn2;", "getDelegate", "()LUn2;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Lbw2;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLbw2;FLbw2;[F)J", "setValueInternal", "delegate", "LUn2;", "Companion", "qC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ReactSwitchManager extends BaseViewManager<C12376oC1, C12868rC1> implements InterfaceC1173Ra {
    public static final C12705qC1 Companion = new C12705qC1();
    private static final CompoundButton.OnCheckedChangeListener ON_CHECKED_CHANGE_LISTENER = new C12542pC1();
    public static final String REACT_CLASS = "AndroidSwitch";
    private final Un2 delegate = new C7720n9(this, 3);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ON_CHECKED_CHANGE_LISTENER$lambda$2(CompoundButton compoundButton, boolean z) {
        AbstractC10379bz0.m10865q(compoundButton, "buttonView");
        Context context = compoundButton.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int id = compoundButton.getId();
        EventDispatcher m4412z = LV1.m4412z(reactContext, id);
        if (m4412z != null) {
            m4412z.mo85g(new C9201Kd1(LV1.m4349E(reactContext), id, 1, z));
        }
    }

    private final void setValueInternal(C12376oC1 view, boolean value) {
        view.setOnCheckedChangeListener(null);
        view.setOn(value);
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<C12868rC1> getShadowNodeClass() {
        return C12868rC1.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, EnumC10372bw2 widthMode, float height, EnumC10372bw2 heightMode, float[] attachmentsPositions) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(widthMode, "widthMode");
        AbstractC10379bz0.m10865q(heightMode, "heightMode");
        C12376oC1 c12376oC1 = new C12376oC1(context);
        c12376oC1.setShowText(false);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        c12376oC1.measure(makeMeasureSpec, makeMeasureSpec);
        return AbstractC11330hp2.m30129b(AbstractC13263th0.m34702W(c12376oC1.getMeasuredWidth()), AbstractC13263th0.m34702W(c12376oC1.getMeasuredHeight()));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C12376oC1 root, Object extraData) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(extraData, "extraData");
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, C12376oC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOnCheckedChangeListener(ON_CHECKED_CHANGE_LISTENER);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C12868rC1 createShadowNodeInstance() {
        C12868rC1 c12868rC1 = new C12868rC1();
        c12868rC1.m29381D(c12868rC1);
        return c12868rC1;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C12376oC1 createViewInstance(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C12376oC1 c12376oC1 = new C12376oC1(context);
        c12376oC1.setShowText(false);
        return c12376oC1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setBackgroundColor(C12376oC1 view, int backgroundColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBackgroundColor(backgroundColor);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(defaultBoolean = false, name = C5266r2.f37147e)
    public void setDisabled(C12376oC1 view, boolean disabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(!disabled);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(defaultBoolean = true, name = "enabled")
    public void setEnabled(C12376oC1 view, boolean enabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(enabled);
    }

    @Override // p000.InterfaceC1173Ra
    public void setNativeValue(C12376oC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setValueInternal(view, value);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(name = "on")
    public void setOn(C12376oC1 view, boolean on) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setValueInternal(view, on);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(customType = "Color", name = "thumbColor")
    public void setThumbColor(C12376oC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setThumbColor(color);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(customType = "Color", name = "thumbTintColor")
    public void setThumbTintColor(C12376oC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setThumbColor(view, color);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(customType = "Color", name = "trackColorForFalse")
    public void setTrackColorForFalse(C12376oC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTrackColorForFalse(color);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(customType = "Color", name = "trackColorForTrue")
    public void setTrackColorForTrue(C12376oC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTrackColorForTrue(color);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(customType = "Color", name = "trackTintColor")
    public void setTrackTintColor(C12376oC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTrackColor(color);
    }

    @Override // p000.InterfaceC1173Ra
    @InterfaceC13680wB1(name = "value")
    public void setValue(C12376oC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setValueInternal(view, value);
    }
}
