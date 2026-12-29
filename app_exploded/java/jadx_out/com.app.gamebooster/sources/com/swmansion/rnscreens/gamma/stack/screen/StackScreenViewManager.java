package com.swmansion.rnscreens.gamma.stack.screen;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC1676ZI;
import p000.AbstractC8323vk;
import p000.C11119gZ1;
import p000.C11445iZ1;
import p000.C11608jZ1;
import p000.C11771kZ1;
import p000.C12260nZ1;
import p000.C7720n9;
import p000.EnumC10793eZ1;
import p000.InterfaceC10864ex1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = StackScreenViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\"B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, m32050d2 = {"Lcom/swmansion/rnscreens/gamma/stack/screen/StackScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LgZ1;", "Lex1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LUn2;", "getDelegate", "()LUn2;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LgZ1;", AdaptyUiEventListener.VIEW, "LTi2;", "addEventEmitters", "(LS92;LgZ1;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "value", "setActivityMode", "(LgZ1;Ljava/lang/String;)V", "setScreenKey", "", "setPreventNativeDismiss", "(LgZ1;Z)V", "delegate", "LUn2;", "Companion", "nZ1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class StackScreenViewManager extends ViewGroupManager<C11119gZ1> implements InterfaceC10864ex1 {
    public static final C12260nZ1 Companion = new C12260nZ1();
    public static final String REACT_CLASS = "RNSStackScreen";
    private final Un2 delegate;

    public StackScreenViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 24);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29439l0(AbstractC1676ZI.m8909I(C11445iZ1.f47184f), AbstractC1676ZI.m8909I(C11445iZ1.f47185g), AbstractC1676ZI.m8909I(C11445iZ1.f47181c), AbstractC1676ZI.m8909I(C11445iZ1.f47182d), AbstractC1676ZI.m8909I(C11608jZ1.f50111d), AbstractC1676ZI.m8909I(C11445iZ1.f47183e));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, C11119gZ1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.addEventEmitters(reactContext, (S92) view);
        if (view.getId() == -1) {
            throw new IllegalStateException("[RNScreens] StackScreen must have its tag set when registering event emitters");
        }
        S92 s92 = view.f45652a;
        int id = view.getId();
        AbstractC10379bz0.m10865q(s92, "reactContext");
        view.setEventEmitter$react_native_screens_release(new C11771kZ1(s92, id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C11119gZ1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new C11119gZ1(reactContext);
    }

    @Override // p000.InterfaceC10864ex1
    public void setActivityMode(C11119gZ1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (AbstractC10379bz0.m10859k(value, "attached")) {
            view.setActivityMode(EnumC10793eZ1.f44235b);
        } else {
            if (!AbstractC10379bz0.m10859k(value, "detached")) {
                throw new JSApplicationIllegalArgumentException(AbstractC8323vk.m35203n("[RNScreens] Invalid activity mode: ", value, "."));
            }
            view.setActivityMode(EnumC10793eZ1.f44234a);
        }
    }

    @Override // p000.InterfaceC10864ex1
    public void setPreventNativeDismiss(C11119gZ1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setPreventNativeDismissEnabled$react_native_screens_release(value);
    }

    @Override // p000.InterfaceC10864ex1
    public void setScreenKey(C11119gZ1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null) {
            throw new IllegalArgumentException("[RNScreens] screenKey must not be null.");
        }
        view.setScreenKey(value);
    }
}
