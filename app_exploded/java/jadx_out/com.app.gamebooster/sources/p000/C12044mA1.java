package p000;

import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: mA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12044mA1 implements ReactInstanceManagerInspectorTarget.TargetDelegate {

    /* renamed from: a */
    public WeakReference f52167a;

    @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
    public final Map getMetadata() {
        C12207nA1 c12207nA1 = (C12207nA1) this.f52167a.get();
        return V81.m7577l(c12207nA1 != null ? c12207nA1.f52984n : null);
    }

    @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
    public final void loadNetworkResource(String str, InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        AbstractC10700dx0.m28950a(str, inspectorNetworkRequestListener);
    }

    @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
    public final void onReload() {
        UiThreadUtil.runOnUiThread(new RunnableC10740eA1(this, 2));
    }

    @Override // com.facebook.react.bridge.ReactInstanceManagerInspectorTarget.TargetDelegate
    public final void onSetPausedInDebuggerMessage(String str) {
        C12207nA1 c12207nA1 = (C12207nA1) this.f52167a.get();
        if (c12207nA1 == null) {
            return;
        }
        InterfaceC0096BS interfaceC0096BS = c12207nA1.f52979i;
        if (str == null) {
            interfaceC0096BS.mo615n();
        } else {
            interfaceC0096BS.mo621t(str, new T41(c12207nA1, 24));
        }
    }
}
