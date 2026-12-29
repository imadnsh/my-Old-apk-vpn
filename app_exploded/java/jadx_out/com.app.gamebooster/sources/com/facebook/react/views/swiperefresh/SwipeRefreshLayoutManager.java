package com.facebook.react.views.swiperefresh;

import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5166j;
import com.unity3d.ads.BuildConfig;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C11538j42;
import p000.C12213nC1;
import p000.C12848r52;
import p000.C7720n9;
import p000.C8585zg;
import p000.InterfaceC1105Qa;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.LV1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = SwipeRefreshLayoutManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0011\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u00016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001fJ\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020 H\u0007¢\u0006\u0004\b\u001c\u0010!J\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u000eH\u0017¢\u0006\u0004\b#\u0010\u0012J\u001f\u0010&\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010\u0012J\u001f\u0010)\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b/\u0010.J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0014¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m32050d2 = {"Lcom/facebook/react/views/swiperefresh/SwipeRefreshLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LnC1;", "LQa;", "<init>", "()V", "LS92;", "reactContext", "createViewInstance", "(LS92;)LnC1;", "", "getName", "()Ljava/lang/String;", AdaptyUiEventListener.VIEW, "", "enabled", "LTi2;", "setEnabled", "(LnC1;Z)V", "Lcom/facebook/react/bridge/ReadableArray;", "colors", "setColors", "(LnC1;Lcom/facebook/react/bridge/ReadableArray;)V", "", C5126m4.i.f35949V, "setProgressBackgroundColor", "(LnC1;Ljava/lang/Integer;)V", "value", "setSize", "(LnC1;I)V", "size", "(LnC1;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/Dynamic;", "(LnC1;Lcom/facebook/react/bridge/Dynamic;)V", "refreshing", "setRefreshing", "", "offset", "setProgressViewOffset", "(LnC1;F)V", "setNativeRefreshing", "addEventEmitters", "(LS92;LnC1;)V", "", "", "getExportedViewConstants", "()Ljava/util/Map;", "getExportedCustomDirectEventTypeConstants", "LUn2;", "getDelegate", "()LUn2;", "delegate", "LUn2;", "Companion", "j42", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SwipeRefreshLayoutManager extends ViewGroupManager<C12213nC1> implements InterfaceC1105Qa {
    public static final C11538j42 Companion = new C11538j42();
    public static final String REACT_CLASS = "AndroidSwipeRefreshLayout";
    private final Un2 delegate;

    public SwipeRefreshLayoutManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(S92 s92, C12213nC1 c12213nC1) {
        EventDispatcher m4412z = LV1.m4412z(s92, c12213nC1.getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(LV1.m4350F(c12213nC1), c12213nC1.getId(), 12));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(AbstractC10949fW0.m29439l0(new Pair("topRefresh", AbstractC10949fW0.m29439l0(new Pair("registrationName", "onRefresh")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return AbstractC10949fW0.m29439l0(new Pair("SIZE", AbstractC10949fW0.m29439l0(new Pair("DEFAULT", 1), new Pair(C5166j.f36413b, 0))));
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
    public void addEventEmitters(S92 reactContext, C12213nC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setOnRefreshListener(new C8585zg(20, reactContext, view));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C12213nC1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new C12213nC1(reactContext);
    }

    @Override // p000.InterfaceC1105Qa
    @InterfaceC13680wB1(customType = "ColorArray", name = "colors")
    public void setColors(C12213nC1 view, ReadableArray colors) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (colors == null) {
            view.setColorSchemeColors(new int[0]);
            return;
        }
        int size = colors.size();
        int[] iArr = new int[size];
        int size2 = colors.size();
        for (int i = 0; i < size2; i++) {
            if (colors.getType(i) == ReadableType.Map) {
                ReadableMap map = colors.getMap(i);
                Context context = view.getContext();
                AbstractC10379bz0.m10864p(context, "getContext(...)");
                iArr[i] = ColorPropConverter.getColor(map, context, 0);
            } else {
                iArr[i] = colors.getInt(i);
            }
        }
        view.setColorSchemeColors(Arrays.copyOf(iArr, size));
    }

    @Override // p000.InterfaceC1105Qa
    @InterfaceC13680wB1(defaultBoolean = true, name = "enabled")
    public void setEnabled(C12213nC1 view, boolean enabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setEnabled(enabled);
    }

    @Override // p000.InterfaceC1105Qa
    public void setNativeRefreshing(C12213nC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setRefreshing(view, value);
    }

    @Override // p000.InterfaceC1105Qa
    @InterfaceC13680wB1(customType = "Color", name = "progressBackgroundColor")
    public void setProgressBackgroundColor(C12213nC1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setProgressBackgroundColorSchemeColor(color != null ? color.intValue() : 0);
    }

    @Override // p000.InterfaceC1105Qa
    @InterfaceC13680wB1(defaultFloat = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, name = "progressViewOffset")
    public void setProgressViewOffset(C12213nC1 view, float offset) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setProgressViewOffset(offset);
    }

    @Override // p000.InterfaceC1105Qa
    @InterfaceC13680wB1(name = "refreshing")
    public void setRefreshing(C12213nC1 view, boolean refreshing) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setRefreshing(refreshing);
    }

    public final void setSize(C12213nC1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSize(value);
    }

    @Override // p000.InterfaceC1105Qa
    public void setSize(C12213nC1 view, String size) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (size != null && !size.equals(BuildConfig.FLAVOR)) {
            if (size.equals(Constants.LARGE)) {
                view.setSize(0);
                return;
            }
            throw new IllegalArgumentException("Size must be 'default' or 'large', received: ".concat(size));
        }
        view.setSize(1);
    }

    @InterfaceC13680wB1(name = "size")
    public final void setSize(C12213nC1 view, Dynamic size) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(size, "size");
        if (size.isNull()) {
            view.setSize(1);
        } else if (size.getType() == ReadableType.Number) {
            view.setSize(size.asInt());
        } else {
            if (size.getType() != ReadableType.String) {
                throw new IllegalArgumentException("Size must be 'default' or 'large'");
            }
            setSize(view, size.asString());
        }
    }
}
