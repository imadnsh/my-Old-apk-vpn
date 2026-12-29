package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.defaults.DefaultComponentsRegistry;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManagerProviderImpl;
import java.util.List;

/* renamed from: wP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8366wP extends UA1 {
    /* renamed from: f */
    public boolean mo31967f() {
        return false;
    }

    @Override // p000.UA1
    public AbstractC12702qB1 getReactPackageTurboModuleManagerDelegateBuilder() {
        if (mo31967f()) {
            return new C7957qQ();
        }
        return null;
    }

    @Override // p000.UA1
    public UIManagerProvider getUIManagerProvider() {
        if (mo31967f()) {
            return new UIManagerProvider() { // from class: vP
                @Override // com.facebook.react.bridge.UIManagerProvider
                public final UIManager createUIManager(ReactApplicationContext reactApplicationContext) {
                    AbstractC10379bz0.m10865q(reactApplicationContext, "reactApplicationContext");
                    ComponentFactory componentFactory = new ComponentFactory();
                    DefaultComponentsRegistry.register(componentFactory);
                    List m32603f = AbstractC8366wP.this.m7287a().m32603f(reactApplicationContext);
                    AbstractC10379bz0.m10864p(m32603f, "getOrCreateViewManagers(...)");
                    return new FabricUIManagerProviderImpl(componentFactory, new ComponentCallbacks2C10185ao2(m32603f)).createUIManager(reactApplicationContext);
                }
            };
        }
        return null;
    }
}
