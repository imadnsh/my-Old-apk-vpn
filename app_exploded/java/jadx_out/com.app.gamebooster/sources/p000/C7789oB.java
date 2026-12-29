package p000;

import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.platforminfo.LibraryVersion;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.tracing.ComponentMonitor;

/* renamed from: oB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C7789oB implements ComponentFactory {

    /* renamed from: a */
    public final /* synthetic */ int f53821a;

    /* renamed from: b */
    public final /* synthetic */ String f53822b;

    /* renamed from: c */
    public final /* synthetic */ Object f53823c;

    public /* synthetic */ C7789oB(String str, Object obj, int i) {
        this.f53821a = i;
        this.f53822b = str;
        this.f53823c = obj;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        Object lambda$processRegistrar$0;
        LibraryVersion lambda$fromContext$0;
        switch (this.f53821a) {
            case 0:
                lambda$processRegistrar$0 = ComponentMonitor.lambda$processRegistrar$0(this.f53822b, (Component) this.f53823c, componentContainer);
                return lambda$processRegistrar$0;
            default:
                lambda$fromContext$0 = LibraryVersionComponent.lambda$fromContext$0(this.f53822b, (LibraryVersionComponent.VersionExtractor) this.f53823c, componentContainer);
                return lambda$fromContext$0;
        }
    }
}
