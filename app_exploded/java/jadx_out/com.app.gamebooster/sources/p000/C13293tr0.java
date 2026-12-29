package p000;

import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.image.ImageLoaderModule;

/* renamed from: tr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13293tr0 extends AbstractC7759nm {

    /* renamed from: a */
    public final /* synthetic */ ImageLoaderModule f58024a;

    /* renamed from: b */
    public final /* synthetic */ int f58025b;

    /* renamed from: c */
    public final /* synthetic */ Promise f58026c;

    public C13293tr0(ImageLoaderModule imageLoaderModule, int i, Promise promise) {
        this.f58024a = imageLoaderModule;
        this.f58025b = i;
        this.f58026c = promise;
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: d */
    public final void mo16839d(InterfaceC0890NJ interfaceC0890NJ) {
        try {
            this.f58024a.removeRequest(this.f58025b);
            this.f58026c.reject("E_PREFETCH_FAILURE", ((AbstractC8140t0) interfaceC0890NJ).m34530c());
        } finally {
            interfaceC0890NJ.close();
        }
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: e */
    public final void mo16840e(AbstractC8140t0 abstractC8140t0) {
        Promise promise = this.f58026c;
        if (abstractC8140t0.m34533f()) {
            try {
                this.f58024a.removeRequest(this.f58025b);
                promise.resolve(Boolean.TRUE);
            } catch (Exception e) {
                promise.reject("E_PREFETCH_FAILURE", e);
            } finally {
                abstractC8140t0.close();
            }
        }
    }
}
