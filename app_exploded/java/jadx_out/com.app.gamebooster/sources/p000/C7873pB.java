package p000;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.inject.Provider;

/* renamed from: pB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7873pB implements Provider {

    /* renamed from: a */
    public final /* synthetic */ int f54628a;

    /* renamed from: b */
    public final /* synthetic */ ComponentRegistrar f54629b;

    public /* synthetic */ C7873pB(ComponentRegistrar componentRegistrar, int i) {
        this.f54628a = i;
        this.f54629b = componentRegistrar;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        ComponentRegistrar lambda$toProviders$1;
        ComponentRegistrar lambda$addComponentRegistrar$0;
        switch (this.f54628a) {
            case 0:
                lambda$toProviders$1 = ComponentRuntime.lambda$toProviders$1(this.f54629b);
                return lambda$toProviders$1;
            default:
                lambda$addComponentRegistrar$0 = ComponentRuntime.Builder.lambda$addComponentRegistrar$0(this.f54629b);
                return lambda$addComponentRegistrar$0;
        }
    }
}
