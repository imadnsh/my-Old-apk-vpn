package expo.modules.kotlin.jni;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.PromiseAlreadySettledException;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC11830kt1;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lexpo/modules/kotlin/jni/PromiseImpl;", "Lkt1;", "Lexpo/modules/kotlin/jni/JavaCallback;", "callback", "<init>", "(Lexpo/modules/kotlin/jni/JavaCallback;)V", "Lexpo/modules/kotlin/jni/JavaCallback;", "g", "()Lexpo/modules/kotlin/jni/JavaCallback;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class PromiseImpl implements InterfaceC11830kt1 {

    /* renamed from: a */
    public boolean f44523a;
    private final JavaCallback callback;

    public PromiseImpl(JavaCallback javaCallback) {
        AbstractC10379bz0.m10865q(javaCallback, "callback");
        this.callback = javaCallback;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: a */
    public final void mo8865a(boolean z) {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29246i(z);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: b */
    public final void mo8866b(int i) {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29242e(i);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: c */
    public final void mo8867c(double d) {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29240b(d);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: d */
    public final void mo8868d(float f) {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29241d(f);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: e */
    public final void mo8869e() {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29239a();
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    /* renamed from: f */
    public final void mo8870f(CodedException codedException) {
        reject(codedException.getCode(), codedException.getLocalizedMessage(), codedException.getCause());
    }

    /* renamed from: g, reason: from getter */
    public final JavaCallback getCallback() {
        return this.callback;
    }

    @Override // p000.InterfaceC11830kt1
    public final void reject(String str, String str2, Throwable th) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        JavaCallback javaCallback = this.callback;
        if (str2 == null) {
            str2 = th != null ? th.getMessage() : null;
            if (str2 == null) {
                str2 = "unknown";
            }
        }
        javaCallback.m29245h(str, str2);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    public final void resolve(Object obj) {
        if (this.f44523a) {
            throw new PromiseAlreadySettledException();
        }
        this.callback.m29243f(obj);
        this.f44523a = true;
    }

    @Override // p000.InterfaceC11830kt1
    public final void resolve(String str) {
        AbstractC10379bz0.m10865q(str, "result");
        if (!this.f44523a) {
            this.callback.m29244g(str);
            this.f44523a = true;
            return;
        }
        throw new PromiseAlreadySettledException();
    }
}
