package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.react.bridge.Promise;
import expo.modules.kotlin.exception.CodedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZE0 implements InterfaceC11830kt1 {

    /* renamed from: a */
    public final Promise f19112a;

    public ZE0(Promise promise) {
        AbstractC10379bz0.m10865q(promise, "bridgePromise");
        this.f19112a = promise;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: a */
    public final void mo8865a(boolean z) {
        resolve(Boolean.valueOf(z));
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: b */
    public final void mo8866b(int i) {
        resolve(Integer.valueOf(i));
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: c */
    public final void mo8867c(double d) {
        resolve(Double.valueOf(d));
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: d */
    public final void mo8868d(float f) {
        resolve(Float.valueOf(f));
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: e */
    public final void mo8869e() {
        resolve((Object) null);
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: f */
    public final void mo8870f(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    @Override // p000.InterfaceC11830kt1
    public final void reject(String str, String str2, Throwable th) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        this.f19112a.reject(str, str2, th);
    }

    @Override // p000.InterfaceC11830kt1
    public final void resolve(String str) {
        AbstractC10379bz0.m10865q(str, "result");
        resolve((Object) str);
    }

    @Override // p000.InterfaceC11830kt1
    public final void resolve(Object obj) {
        this.f19112a.resolve(Y81.m8445p(6, obj));
    }
}
