package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p000.C10381bz2;
import p000.C13996y80;
import p000.C8087sD;
import p000.InterfaceC12327nw0;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WorkManagerInitializer implements InterfaceC12327nw0 {

    /* renamed from: a */
    public static final String f21495a = C13996y80.m35990l("WrkMgrInitializer");

    @Override // p000.InterfaceC12327nw0
    public final Object create(Context context) {
        C13996y80.m35989h().m35991e(f21495a, "Initializing WorkManager with default configuration.");
        Zu2.m9093f(context, new C8087sD(new C10381bz2(15)));
        return Zu2.m9092e(context);
    }

    @Override // p000.InterfaceC12327nw0
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
