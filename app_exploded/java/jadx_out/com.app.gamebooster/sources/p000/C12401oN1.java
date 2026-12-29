package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;

/* renamed from: oN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12401oN1 extends YJ0 {

    /* renamed from: z */
    public final ReactContext f53960z;

    public C12401oN1(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "context");
        this.f53960z = reactApplicationContext;
    }

    @Override // p000.C10909fC1, p000.InterfaceC10746eC1
    /* renamed from: f */
    public final void mo1842f(O61 o61) {
        AbstractC10379bz0.m10865q(o61, "nativeViewHierarchyOptimizer");
        UIManagerModule uIManagerModule = (UIManagerModule) this.f53960z.getNativeModule(UIManagerModule.class);
        if (uIManagerModule != null) {
            uIManagerModule.addUIBlock(new WX0(this, 12));
        }
    }
}
