package p000;

import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import com.facebook.react.devsupport.InspectorFlags;

/* renamed from: vS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8303vS extends AbstractC9625Sa1 {

    /* renamed from: a */
    public final /* synthetic */ int f59061a;

    /* renamed from: b */
    public final /* synthetic */ C13316ty2 f59062b;

    public /* synthetic */ C8303vS(C13316ty2 c13316ty2, int i) {
        this.f59061a = i;
        this.f59062b = c13316ty2;
    }

    @Override // p000.AbstractC9625Sa1
    /* renamed from: a */
    public final void mo6743a() {
        CxxInspectorPackagerConnection cxxInspectorPackagerConnection;
        switch (this.f59061a) {
            case 0:
                AbstractC0622JS abstractC0622JS = (AbstractC0622JS) this.f59062b.f58126a;
                if (!InspectorFlags.getFuseboxEnabled() && (cxxInspectorPackagerConnection = abstractC0622JS.f7148h.f60385i) != null) {
                    cxxInspectorPackagerConnection.sendEventToAllConnections("{ \"id\":1,\"method\":\"Debugger.disable\" }");
                }
                UiThreadUtil.runOnUiThread(new RunnableC0292ES(abstractC0622JS, 2));
                break;
            default:
                UiThreadUtil.runOnUiThread(new RunnableC0292ES((AbstractC0622JS) this.f59062b.f58126a, 3));
                break;
        }
    }
}
