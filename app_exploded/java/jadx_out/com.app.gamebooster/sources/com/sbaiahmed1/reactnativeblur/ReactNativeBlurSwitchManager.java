package com.sbaiahmed1.reactnativeblur;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import p000.AA1;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC8432xM;
import p000.BA1;
import p000.C11842kx1;
import p000.C1201S;
import p000.C14165zA1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Ti2;
import p000.Un2;
import p000.WX0;

@InterfaceC13840xA1(name = ReactNativeBlurSwitchManager.NAME)
@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0019\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010 \u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b\"\u0010!J#\u0010#\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0017¢\u0006\u0004\b#\u0010!J!\u0010%\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010$\u001a\u00020\u0011H\u0017¢\u0006\u0004\b%\u0010\u0015J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b&\u0010'J\u001b\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b*\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, m32050d2 = {"Lcom/sbaiahmed1/reactnativeblur/ReactNativeBlurSwitchManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "LzA1;", "LBA1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LzA1;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setValue", "(LzA1;Z)V", "setNativeValue", "", "blurAmount", "setBlurAmount", "(LzA1;D)V", "", "blurRounds", "setBlurRounds", "(LzA1;I)V", C5126m4.i.f35949V, "setThumbColor", "(LzA1;Ljava/lang/Integer;)V", "setTrackColorOff", "setTrackColorOn", C5266r2.f37147e, "setDisabled", "onDropViewInstance", "(LzA1;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "mDelegate", "LUn2;", "Companion", "AA1", "sbaiahmed1_react-native-blur_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ReactNativeBlurSwitchManager extends SimpleViewManager<C14165zA1> implements BA1 {
    public static final AA1 Companion = new AA1();
    public static final String NAME = "ReactNativeBlurSwitch";
    private final Un2 mDelegate = new C11842kx1(this, 26);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 createViewInstance$lambda$1(S92 s92, C14165zA1 c14165zA1, boolean z) {
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) s92.getJSModule(RCTEventEmitter.class);
        int id = c14165zA1.getId();
        WritableMap createMap = Arguments.createMap();
        createMap.putBoolean("value", z);
        rCTEventEmitter.receiveEvent(id, "topValueChange", createMap);
        return Ti2.f14964a;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        HashMap hashMap = new HashMap();
        hashMap.put("topValueChange", AbstractC10369bv2.m10765B("registrationName", "onValueChange"));
        return hashMap;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C14165zA1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C14165zA1 c14165zA1 = new C14165zA1(context, null);
        try {
            c14165zA1.setBlurRounds(5);
            c14165zA1.setOnCheckedChangeListener(new WX0(c14165zA1, 11));
        } catch (Exception e) {
            AbstractC8432xM.m35734t("Failed to initialize switch: ", e.getMessage(), NAME, e);
        }
        c14165zA1.setOnValueChangeListener(new C1201S(26, context, c14165zA1));
        return c14165zA1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C14165zA1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance((ReactNativeBlurSwitchManager) view);
        view.setOnCheckedChangeListener(null);
        view.f61707a = null;
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(name = "blurAmount")
    public void setBlurAmount(C14165zA1 view, double blurAmount) {
        if (view != null) {
            view.setBlurAmount((float) blurAmount);
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(name = "blurRounds")
    public void setBlurRounds(C14165zA1 view, int blurRounds) {
        if (view != null) {
            view.setRounds(blurRounds);
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(name = C5266r2.f37147e)
    public void setDisabled(C14165zA1 view, boolean disabled) {
        if (view != null) {
            view.setDisabled(disabled);
        }
    }

    @Override // p000.BA1
    public void setNativeValue(C14165zA1 view, boolean value) {
        if (view != null) {
            view.setValue(value);
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(customType = "Color", name = "thumbColor")
    public void setThumbColor(C14165zA1 view, Integer color) {
        if (color != null) {
            int intValue = color.intValue();
            if (view != null) {
                view.setThumbColor(intValue);
            }
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(customType = "Color", name = "trackColorOff")
    public void setTrackColorOff(C14165zA1 view, Integer color) {
        if (color != null) {
            int intValue = color.intValue();
            if (view != null) {
                view.setTrackColorOff(intValue);
            }
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(customType = "Color", name = "trackColorOn")
    public void setTrackColorOn(C14165zA1 view, Integer color) {
        if (color != null) {
            int intValue = color.intValue();
            if (view != null) {
                view.setTrackColorOn(intValue);
            }
        }
    }

    @Override // p000.BA1
    @InterfaceC13680wB1(name = "value")
    public void setValue(C14165zA1 view, boolean value) {
        if (view != null) {
            view.setValue(value);
        }
    }
}
