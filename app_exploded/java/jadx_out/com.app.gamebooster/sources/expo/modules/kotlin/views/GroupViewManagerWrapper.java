package expo.modules.kotlin.views;

import android.view.View;
import android.view.ViewGroup;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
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
import p000.InterfaceC13159t02;
import p000.S92;
import p000.T70;
import p000.Tn2;

@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010\u0017J\u001d\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001a\u0018\u00010!H\u0016¢\u0006\u0004\b\"\u0010\u001fJ'\u0010(\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020&2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020$H\u0016¢\u0006\u0004\b0\u00101R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u00104¨\u00065"}, m32050d2 = {"Lexpo/modules/kotlin/views/GroupViewManagerWrapper;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Landroid/view/ViewGroup;", "Lnp2;", "Leo2;", "viewWrapperDelegate", "<init>", "(Leo2;)V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Landroid/view/ViewGroup;", "viewToUpdate", "LiC1;", "props", "LTi2;", "updateProperties", "(Landroid/view/ViewGroup;LiC1;)V", AdaptyUiEventListener.VIEW, "onAfterUpdateTransaction", "(Landroid/view/ViewGroup;)V", "Lt02;", "stateWrapper", "", "updateState", "(Landroid/view/ViewGroup;LiC1;Lt02;)Ljava/lang/Object;", "", "getNativeProps", "()Ljava/util/Map;", "onDropViewInstance", "", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "addView", "(Landroid/view/ViewGroup;Landroid/view/View;I)V", "getChildCount", "(Landroid/view/ViewGroup;)I", "getChildAt", "(Landroid/view/ViewGroup;I)Landroid/view/View;", "removeViewAt", "(Landroid/view/ViewGroup;I)V", "removeView", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Leo2;", "getViewWrapperDelegate", "()Leo2;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class GroupViewManagerWrapper extends ViewGroupManager<ViewGroup> implements InterfaceC12308np2 {
    private final C10838eo2 viewWrapperDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupViewManagerWrapper(C10838eo2 c10838eo2) {
        super(null, 1, null);
        AbstractC10379bz0.m10865q(c10838eo2, "viewWrapperDelegate");
        this.viewWrapperDelegate = c10838eo2;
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

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(ViewGroup parent, View view) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        getViewWrapperDelegate().f44415b.getClass();
        super.removeView(parent, view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ViewGroup view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void addView(ViewGroup parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        getViewWrapperDelegate().f44415b.getClass();
        super.addView((GroupViewManagerWrapper) parent, child, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public ViewGroup createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        C10838eo2 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        Tn2 tn2 = viewWrapperDelegate.f44415b;
        C6709hg m32571b = viewWrapperDelegate.f44414a.f59469a.m32571b();
        tn2.getClass();
        return (ViewGroup) ((View) tn2.f14989b.invoke(reactContext, m32571b));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public View getChildAt(ViewGroup parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        getViewWrapperDelegate().f44415b.getClass();
        return super.getChildAt((GroupViewManagerWrapper) parent, index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public int getChildCount(ViewGroup parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        getViewWrapperDelegate().f44415b.getClass();
        return super.getChildCount((GroupViewManagerWrapper) parent);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ViewGroup view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((GroupViewManagerWrapper) view);
        C10838eo2 viewWrapperDelegate = getViewWrapperDelegate();
        viewWrapperDelegate.getClass();
        viewWrapperDelegate.f44415b.getClass();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ViewGroup view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance((GroupViewManagerWrapper) view);
        getViewWrapperDelegate().m29203b(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeViewAt(ViewGroup parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        getViewWrapperDelegate().f44415b.getClass();
        super.removeViewAt((GroupViewManagerWrapper) parent, index);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateProperties(ViewGroup viewToUpdate, C11398iC1 props) {
        AbstractC10379bz0.m10865q(viewToUpdate, "viewToUpdate");
        AbstractC10379bz0.m10865q(props, "props");
        ReadableMap m31451a = AbstractC11561jC1.m31451a(props);
        super.updateProperties((GroupViewManagerWrapper) viewToUpdate, new C11398iC1(new T70(m31451a, getViewWrapperDelegate().m29204c(viewToUpdate, m31451a))));
    }
}
