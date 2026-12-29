package com.facebook.react.views.progressbar;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.widget.ProgressBar;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.BaseViewManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC11330hp2;
import p000.AbstractC13263th0;
import p000.C13517vB1;
import p000.C7720n9;
import p000.C9069Hs1;
import p000.C9177Js1;
import p000.EnumC10372bw2;
import p000.InterfaceC0104Ba;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = ReactProgressBarViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 I2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0012\u0004\u0012\u00020\u00020\u0004:\u0001JB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0017H\u0017¢\u0006\u0004\b \u0010\u001aJ!\u0010\"\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\"\u0010\u0012J!\u0010#\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b#\u0010\u0012J\u000f\u0010$\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030&H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00022\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200H\u0014¢\u0006\u0004\b1\u00102JY\u0010A\u001a\u00020@2\u0006\u0010\u000b\u001a\u0002032\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u0002042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u0002082\u0006\u0010=\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bA\u0010BR,\u0010E\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006K"}, m32050d2 = {"Lcom/facebook/react/views/progressbar/ReactProgressBarViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "LHs1;", "LJs1;", "LBa;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LHs1;", AdaptyUiEventListener.VIEW, "styleName", "LTi2;", "setStyleAttr", "(LHs1;Ljava/lang/String;)V", "", C5126m4.i.f35949V, "setColor", "(LHs1;Ljava/lang/Integer;)V", "", ReactProgressBarViewManager.PROP_INDETERMINATE, "setIndeterminate", "(LHs1;Z)V", "", ReactProgressBarViewManager.PROP_PROGRESS, "setProgress", "(LHs1;D)V", ReactProgressBarViewManager.PROP_ANIMATING, "setAnimating", "value", "setTestID", "setTypeAttr", "createShadowNodeInstance", "()LJs1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "root", "", "extraData", "updateExtraData", "(LHs1;Ljava/lang/Object;)V", "onAfterUpdateTransaction", "(LHs1;)V", "LUn2;", "getDelegate", "()LUn2;", "Landroid/content/Context;", "Lcom/facebook/react/bridge/ReadableMap;", "localData", "props", "state", "", "width", "Lbw2;", "widthMode", "height", "heightMode", "", "attachmentsPositions", "", "measure", "(Landroid/content/Context;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/ReadableMap;FLbw2;FLbw2;[F)J", "Ljava/util/WeakHashMap;", "Landroid/util/Pair;", "measuredStyles", "Ljava/util/WeakHashMap;", "delegate", "LUn2;", "Companion", "vB1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ReactProgressBarViewManager extends BaseViewManager<C9069Hs1, C9177Js1> implements InterfaceC0104Ba {
    public static final String DEFAULT_STYLE = "Normal";
    public static final String PROP_ANIMATING = "animating";
    public static final String PROP_ATTR = "typeAttr";
    public static final String PROP_INDETERMINATE = "indeterminate";
    public static final String PROP_PROGRESS = "progress";
    public static final String PROP_STYLE = "styleAttr";
    public static final String REACT_CLASS = "AndroidProgressBar";
    public static final C13517vB1 Companion = new C13517vB1();
    private static final Object progressBarCtorLock = new Object();
    private final WeakHashMap<Integer, Pair<Integer, Integer>> measuredStyles = new WeakHashMap<>();
    private final Un2 delegate = new C7720n9(this, 1);

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<C9177Js1> getShadowNodeClass() {
        return C9177Js1.class;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public long measure(Context context, ReadableMap localData, ReadableMap props, ReadableMap state, float width, EnumC10372bw2 widthMode, float height, EnumC10372bw2 heightMode, float[] attachmentsPositions) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(localData, "localData");
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(state, "state");
        AbstractC10379bz0.m10865q(widthMode, "widthMode");
        AbstractC10379bz0.m10865q(heightMode, "heightMode");
        C13517vB1 c13517vB1 = Companion;
        String string = props.getString(PROP_STYLE);
        c13517vB1.getClass();
        int m35095b = C13517vB1.m35095b(string);
        WeakHashMap<Integer, Pair<Integer, Integer>> weakHashMap = this.measuredStyles;
        Integer valueOf = Integer.valueOf(m35095b);
        Pair<Integer, Integer> pair = weakHashMap.get(valueOf);
        if (pair == null) {
            ProgressBar m35094a = C13517vB1.m35094a(m35095b, context);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            m35094a.measure(makeMeasureSpec, makeMeasureSpec);
            pair = Pair.create(Integer.valueOf(m35094a.getMeasuredWidth()), Integer.valueOf(m35094a.getMeasuredHeight()));
            weakHashMap.put(valueOf, pair);
        }
        Pair<Integer, Integer> pair2 = pair;
        return AbstractC11330hp2.m30129b(AbstractC13263th0.m34702W(((Number) pair2.first).intValue()), AbstractC13263th0.m34702W(((Number) pair2.second).intValue()));
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(name = PROP_ATTR)
    public void setTypeAttr(C9069Hs1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C9069Hs1 root, Object extraData) {
        AbstractC10379bz0.m10865q(root, "root");
        AbstractC10379bz0.m10865q(extraData, "extraData");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C9177Js1 createShadowNodeInstance() {
        return new C9177Js1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C9069Hs1 createViewInstance(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C9069Hs1 c9069Hs1 = new C9069Hs1(context);
        c9069Hs1.f6047b = true;
        c9069Hs1.f6048c = true;
        return c9069Hs1;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C9069Hs1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.m3327a();
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(name = PROP_ANIMATING)
    public void setAnimating(C9069Hs1 view, boolean animating) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setAnimating$ReactAndroid_release(animating);
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public void setColor(C9069Hs1 view, Integer color) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setColor$ReactAndroid_release(color);
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(name = PROP_INDETERMINATE)
    public void setIndeterminate(C9069Hs1 view, boolean indeterminate) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setIndeterminate$ReactAndroid_release(indeterminate);
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(name = PROP_PROGRESS)
    public void setProgress(C9069Hs1 view, double progress) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setProgress$ReactAndroid_release(progress);
    }

    @Override // p000.InterfaceC0104Ba
    @InterfaceC13680wB1(name = PROP_STYLE)
    public void setStyleAttr(C9069Hs1 view, String styleName) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStyle$ReactAndroid_release(styleName);
    }

    @Override // p000.InterfaceC0104Ba
    public void setTestID(C9069Hs1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.setTestId(view, value);
    }
}
