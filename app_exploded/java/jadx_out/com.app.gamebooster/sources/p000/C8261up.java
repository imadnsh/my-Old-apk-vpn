package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import kotlin.jvm.functions.Function1;

/* renamed from: up */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8261up extends P32 implements Function1 {

    /* renamed from: f */
    public int f58661f;

    /* renamed from: g */
    public final /* synthetic */ Context f58662g;

    /* renamed from: h */
    public final /* synthetic */ BroadcastReceiver.PendingResult f58663h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8261up(Context context, BroadcastReceiver.PendingResult pendingResult, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f58662g = context;
        this.f58663h = pendingResult;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C8261up(this.f58662g, this.f58663h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C8261up) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58661f;
        Context context = this.f58662g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Context applicationContext = context.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
            this.f58661f = 1;
            obj = C12929re1.m33861h(applicationContext, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Ti2 ti2 = Ti2.f14964a;
        BroadcastReceiver.PendingResult pendingResult = this.f58663h;
        if (booleanValue) {
            C12929re1.f56291a.getClass();
            ((NotificationRestoreWorkManager) ((InterfaceC9598Rn0) C12929re1.m33858e().mo3855a(InterfaceC9598Rn0.class))).m25006a(context, true);
            if (pendingResult != null) {
                pendingResult.finish();
            }
        } else {
            PS0.m5640g("NotificationRestoreReceiver skipped due to failed OneSignal init", null);
            if (pendingResult != null) {
                pendingResult.finish();
                return ti2;
            }
        }
        return ti2;
    }
}
