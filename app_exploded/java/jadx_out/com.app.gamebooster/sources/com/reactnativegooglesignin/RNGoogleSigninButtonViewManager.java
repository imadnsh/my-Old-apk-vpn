package com.reactnativegooglesignin;

import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.SimpleViewManager;
import com.google.android.gms.common.SignInButton;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10369bv2;
import p000.C12848r52;
import p000.C7720n9;
import p000.InterfaceC13680wB1;
import p000.InterfaceC9779Uw1;
import p000.LV1;
import p000.S92;
import p000.Un2;
import p000.ViewOnClickListenerC8861Dw1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RNGoogleSigninButtonViewManager extends SimpleViewManager<SignInButton> implements InterfaceC9779Uw1 {
    public static final String MODULE_NAME = "RNGoogleSigninButton";
    private static final View.OnClickListener mOnClickListener = new ViewOnClickListenerC8861Dw1(1);
    private final Un2 mDelegate = new C7720n9(this, 13);

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$static$0(View view) {
        ReactContext reactContext = (ReactContext) view.getContext();
        int id = view.getId();
        LV1.m4412z(reactContext, id).mo85g(new C12848r52(LV1.m4349E(reactContext), id, 24));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new HashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.put("topPress", AbstractC10369bv2.m10765B("phasedRegistrationNames", AbstractC10369bv2.m10765B("bubbled", "onPress")));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return MODULE_NAME;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 s92, SignInButton signInButton) {
        signInButton.setOnClickListener(mOnClickListener);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public SignInButton createViewInstance2(S92 s92) {
        return new SignInButton(s92);
    }

    @Override // p000.InterfaceC9779Uw1
    @InterfaceC13680wB1(name = C5126m4.i.f35949V)
    public void setColor(SignInButton signInButton, String str) {
        if (str == null) {
            signInButton.setColorScheme(2);
        } else {
            signInButton.setColorScheme(!"dark".equals(str) ? 1 : 0);
        }
    }

    @Override // p000.InterfaceC9779Uw1
    @InterfaceC13680wB1(name = C5266r2.f37147e)
    public void setDisabled(SignInButton signInButton, boolean z) {
        signInButton.setEnabled(!z);
    }

    @Override // p000.InterfaceC9779Uw1
    @InterfaceC13680wB1(name = "size")
    public void setSize(SignInButton signInButton, int i) {
        signInButton.setSize(i);
    }
}
