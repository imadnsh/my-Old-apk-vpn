package p000;

import com.safedk.android.analytics.events.CrashEvent;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QR0 extends EI0 implements Function1 {

    /* renamed from: i */
    public static final QR0 f12469i = new QR0();

    public QR0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C10061a12 c10061a12 = (C10061a12) obj;
        AbstractC10379bz0.m10865q(c10061a12, CrashEvent.f40716e);
        return "id=" + c10061a12.f19777a + " bytes=" + c10061a12.f19778b.length;
    }
}
