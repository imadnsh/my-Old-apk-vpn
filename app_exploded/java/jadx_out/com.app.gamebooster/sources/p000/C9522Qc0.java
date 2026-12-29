package p000;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: Qc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9522Qc0 extends FrameLayout {

    /* renamed from: a */
    public final TextView f12554a;

    /* renamed from: b */
    public final ChoreographerFrameCallbackC9360Nc0 f12555b;

    /* renamed from: c */
    public final RunnableC9468Pc0 f12556c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9522Qc0(ReactContext reactContext) {
        super(reactContext);
        AbstractC10379bz0.m10862n(reactContext);
        View.inflate(reactContext, 2131558755, this);
        View findViewById = findViewById(2131362229);
        AbstractC10379bz0.m10863o(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f12554a = (TextView) findViewById;
        ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0 = new ChoreographerFrameCallbackC9360Nc0(reactContext);
        this.f12555b = choreographerFrameCallbackC9360Nc0;
        this.f12556c = new RunnableC9468Pc0(this);
        m6067a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 0, 0, choreographerFrameCallbackC9360Nc0.f10300k);
    }

    /* renamed from: a */
    public final void m6067a(double d, double d2, int i, int i2, boolean z) {
        Locale locale = Locale.US;
        String format = String.format(locale, "UI: %.1f fps\n%d dropped so far\n%d stutters (4+) so far", Arrays.copyOf(new Object[]{Double.valueOf(d), Integer.valueOf(i), Integer.valueOf(i2)}, 3));
        if (!z) {
            format = format.concat(String.format(locale, "\nJS: %.1f fps", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1)));
        }
        this.f12554a.setText(format);
        AbstractC13498v50.m35056b("ReactNative", format);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0 = this.f12555b;
        choreographerFrameCallbackC9360Nc0.f10293d = -1L;
        choreographerFrameCallbackC9360Nc0.f10294e = -1L;
        choreographerFrameCallbackC9360Nc0.f10295f = 0;
        choreographerFrameCallbackC9360Nc0.f10297h = 0;
        choreographerFrameCallbackC9360Nc0.f10298i = 0;
        double d = choreographerFrameCallbackC9360Nc0.f10299j;
        C0359FT c0359ft = choreographerFrameCallbackC9360Nc0.f10292c;
        ReactContext reactContext = choreographerFrameCallbackC9360Nc0.f10290a;
        UIManagerModule uIManagerModule = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
        if (reactContext.isBridgeless()) {
            choreographerFrameCallbackC9360Nc0.f10300k = true;
        } else {
            reactContext.getCatalystInstance().addBridgeIdleDebugListener(c0359ft);
            choreographerFrameCallbackC9360Nc0.f10300k = false;
        }
        if (uIManagerModule != null) {
            uIManagerModule.setViewHierarchyUpdateDebugListener(c0359ft);
        }
        choreographerFrameCallbackC9360Nc0.f10299j = d;
        UiThreadUtil.runOnUiThread(new RunnableC9306Mc0(choreographerFrameCallbackC9360Nc0, 0));
        RunnableC9468Pc0 runnableC9468Pc0 = this.f12556c;
        runnableC9468Pc0.f11695a = false;
        runnableC9468Pc0.f11698d.post(runnableC9468Pc0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ChoreographerFrameCallbackC9360Nc0 choreographerFrameCallbackC9360Nc0 = this.f12555b;
        ReactContext reactContext = choreographerFrameCallbackC9360Nc0.f10290a;
        UIManagerModule uIManagerModule = (UIManagerModule) reactContext.getNativeModule(UIManagerModule.class);
        if (!reactContext.isBridgeless()) {
            reactContext.getCatalystInstance().removeBridgeIdleDebugListener(choreographerFrameCallbackC9360Nc0.f10292c);
        }
        if (uIManagerModule != null) {
            uIManagerModule.setViewHierarchyUpdateDebugListener(null);
        }
        UiThreadUtil.runOnUiThread(new RunnableC9306Mc0(choreographerFrameCallbackC9360Nc0, 1));
        this.f12556c.f11695a = true;
    }
}
