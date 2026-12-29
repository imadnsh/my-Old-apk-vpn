package p000;

import com.onesignal.common.exceptions.BackendException;
import kotlin.jvm.functions.Function1;

/* renamed from: Ga1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8977Ga1 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final C8977Ga1 f5093i = new C8977Ga1();

    public C8977Ga1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        AbstractC10379bz0.m10865q(exc, "ex");
        if (exc instanceof BackendException) {
            StringBuilder sb = new StringBuilder("Notification opened confirmation failed with statusCode: ");
            BackendException backendException = (BackendException) exc;
            sb.append(backendException.f38453a);
            sb.append(" response: ");
            sb.append(backendException.f38454b);
            PS0.m5636c(sb.toString(), null);
        } else {
            PS0.m5636c("Unexpected error in notification opened confirmation", exc);
        }
        return Ti2.f14964a;
    }
}
