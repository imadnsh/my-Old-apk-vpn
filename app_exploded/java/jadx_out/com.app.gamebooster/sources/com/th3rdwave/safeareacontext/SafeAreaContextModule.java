package com.th3rdwave.safeareacontext;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.react.bridge.ReactApplicationContext;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.C11240hE1;
import p000.C1363UY;
import p000.DK1;
import p000.H02;
import p000.InterfaceC13840xA1;

@InterfaceC13840xA1(name = "RNCSafeAreaContext")
@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006H\u0016¢\u0006\u0004\b\r\u0010\n¨\u0006\u0010"}, m32050d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaContextModule;", "Lcom/th3rdwave/safeareacontext/NativeSafeAreaContextSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "", "", "getInitialWindowMetrics", "()Ljava/util/Map;", "getName", "()Ljava/lang/String;", "getTypedExportedConstants", "Companion", "DK1", "react-native-safe-area-context_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SafeAreaContextModule extends NativeSafeAreaContextSpec {
    public static final DK1 Companion = new DK1();
    public static final String NAME = "RNCSafeAreaContext";

    public SafeAreaContextModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    private final Map<String, Object> getInitialWindowMetrics() {
        View findViewById;
        Window window;
        Activity currentActivity = getReactApplicationContext().getCurrentActivity();
        ViewGroup viewGroup = (ViewGroup) ((currentActivity == null || (window = currentActivity.getWindow()) == null) ? null : window.getDecorView());
        if (viewGroup != null && (findViewById = viewGroup.findViewById(R.id.content)) != null) {
            C1363UY m2903B = H02.m2903B(viewGroup);
            C11240hE1 m2951z = H02.m2951z(viewGroup, findViewById);
            if (m2903B != null && m2951z != null) {
                return AbstractC10949fW0.m29437j0(new Pair("insets", AbstractC10949fW0.m29437j0(new Pair("top", Float.valueOf(AbstractC13263th0.m34702W(m2903B.f15550a))), new Pair("right", Float.valueOf(AbstractC13263th0.m34702W(m2903B.f15551b))), new Pair("bottom", Float.valueOf(AbstractC13263th0.m34702W(m2903B.f15552c))), new Pair("left", Float.valueOf(AbstractC13263th0.m34702W(m2903B.f15553d))))), new Pair("frame", AbstractC10949fW0.m29437j0(new Pair("x", Float.valueOf(AbstractC13263th0.m34702W(m2951z.f46186a))), new Pair("y", Float.valueOf(AbstractC13263th0.m34702W(m2951z.f46187b))), new Pair("width", Float.valueOf(AbstractC13263th0.m34702W(m2951z.f46188c))), new Pair("height", Float.valueOf(AbstractC13263th0.m34702W(m2951z.f46189d))))));
            }
        }
        return null;
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCSafeAreaContext";
    }

    @Override // com.th3rdwave.safeareacontext.NativeSafeAreaContextSpec
    public Map<String, Object> getTypedExportedConstants() {
        return AbstractC11112gW0.m29787f0(new Pair("initialWindowMetrics", getInitialWindowMetrics()));
    }
}
