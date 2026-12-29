package expo.modules.kotlin.views;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11561jC1;
import p000.AbstractC8323vk;
import p000.C10838eo2;
import p000.C11398iC1;
import p000.C1937bD;
import p000.C6709hg;
import p000.GV0;
import p000.InterfaceC12308np2;
import p000.S92;
import p000.T70;
import p000.Tn2;

@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u001d\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, m32050d2 = {"Lexpo/modules/kotlin/views/SimpleViewManagerWrapper;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Landroid/view/View;", "Lnp2;", "Leo2;", "viewWrapperDelegate", "<init>", "(Leo2;)V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Landroid/view/View;", "viewToUpdate", "LiC1;", "props", "LTi2;", "updateProperties", "(Landroid/view/View;LiC1;)V", AdaptyUiEventListener.VIEW, "onAfterUpdateTransaction", "(Landroid/view/View;)V", "", "getNativeProps", "()Ljava/util/Map;", "onDropViewInstance", "", "", "getExportedCustomDirectEventTypeConstants", "Leo2;", "getViewWrapperDelegate", "()Leo2;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SimpleViewManagerWrapper extends SimpleViewManager<View> implements InterfaceC12308np2 {
    private final C10838eo2 viewWrapperDelegate;

    public SimpleViewManagerWrapper(C10838eo2 c10838eo2) {
        AbstractC10379bz0.m10865q(c10838eo2, "viewWrapperDelegate");
        this.viewWrapperDelegate = c10838eo2;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public View createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        C10838eo2 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        Tn2 tn2 = viewWrapperDelegate.f44415b;
        C6709hg m32571b = viewWrapperDelegate.f44414a.f59469a.m32571b();
        tn2.getClass();
        return (View) tn2.f14989b.invoke(reactContext, m32571b);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        C10838eo2 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        GV0 gv0 = new GV0();
        viewWrapperDelegate.f44415b.getClass();
        GV0 m2639b = gv0.m2639b();
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        return exportedCustomDirectEventTypeConstants != null ? AbstractC10949fW0.m29441n0(exportedCustomDirectEventTypeConstants, m2639b) : m2639b;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return AbstractC8323vk.m35202m("ViewManagerAdapter_", getViewWrapperDelegate().m29202a());
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, String> getNativeProps() {
        Map<String, String> nativeProps = super.getNativeProps();
        for (Map.Entry entry : getViewWrapperDelegate().f44415b.f14991d.entrySet()) {
            String str = (String) entry.getKey();
            C1937bD c1937bD = (C1937bD) entry.getValue();
            AbstractC10379bz0.m10862n(nativeProps);
            nativeProps.put(str, String.valueOf(c1937bD.f21710b.f50162a.mo492f()));
        }
        AbstractC10379bz0.m10862n(nativeProps);
        return nativeProps;
    }

    @Override // p000.InterfaceC12308np2
    public C10838eo2 getViewWrapperDelegate() {
        return this.viewWrapperDelegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction(view);
        C10838eo2 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        viewWrapperDelegate.f44415b.getClass();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance(view);
        getViewWrapperDelegate().m29203b(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateProperties(View viewToUpdate, C11398iC1 props) {
        AbstractC10379bz0.m10865q(viewToUpdate, "viewToUpdate");
        AbstractC10379bz0.m10865q(props, "props");
        ReadableMap m31451a = AbstractC11561jC1.m31451a(props);
        super.updateProperties(viewToUpdate, new C11398iC1(new T70(m31451a, getViewWrapperDelegate().m29204c(viewToUpdate, m31451a))));
    }
}
