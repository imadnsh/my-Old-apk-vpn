package p000;

import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function1;

/* renamed from: y40, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13984y40 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f60892a;

    /* renamed from: b */
    public final /* synthetic */ C14146z40 f60893b;

    public /* synthetic */ C13984y40(C14146z40 c14146z40, int i) {
        this.f60892a = i;
        this.f60893b = c14146z40;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f60892a) {
            case 0:
                AbstractC10379bz0.m10865q((Object[]) obj, "it");
                C14146z40 c14146z40 = this.f60893b;
                return new NativeResponse(c14146z40.m32571b(), (InterfaceC1218SG) c14146z40.f61618f.getValue());
            default:
                Object[] objArr = (Object[]) obj;
                AbstractC10379bz0.m10865q(objArr, "<destruct>");
                return new NativeRequest(this.f60893b.m32571b(), (NativeResponse) objArr[0]);
        }
    }
}
