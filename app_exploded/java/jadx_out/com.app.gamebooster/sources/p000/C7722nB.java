package p000;

import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.installations.local.IidStore;

/* renamed from: nB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7722nB implements Provider {

    /* renamed from: a */
    public final /* synthetic */ int f52999a;

    /* renamed from: b */
    public final /* synthetic */ Object f53000b;

    public /* synthetic */ C7722nB(Object obj, int i) {
        this.f52999a = i;
        this.f53000b = obj;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ComponentRegistrar instantiate;
        IidStore lambda$new$0;
        switch (this.f52999a) {
            case 0:
                instantiate = ComponentDiscovery.instantiate((String) this.f53000b);
                return instantiate;
            default:
                lambda$new$0 = FirebaseInstallations.lambda$new$0((FirebaseApp) this.f53000b);
                return lambda$new$0;
        }
    }
}
