package p000;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import com.facebook.react.modules.dialog.DialogModule;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;

/* renamed from: Vb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9790Vb1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C12920rb1 f16358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9790Vb1(C12920rb1 c12920rb1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16358f = c12920rb1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9790Vb1(this.f16358f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9790Vb1 c9790Vb1 = (C9790Vb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c9790Vb1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C12920rb1 c12920rb1 = this.f16358f;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c12920rb1.f56226a).f38468e;
        AbstractC10379bz0.m10862n(context);
        C13243ta1.f57823a.getClass();
        NotificationManager m34658e = C13243ta1.m34658e(context);
        InterfaceC11808km0 interfaceC11808km0 = c12920rb1.f56228c;
        R81.m6217O(((C0760LK) interfaceC11808km0).m4331a(), "notification", new String[]{"android_notification_id"}, "dismissed = 0 AND opened = 0", null, null, null, new C9736Ub1(m34658e), TelnetCommand.f54356EL);
        ContentValues contentValues = new ContentValues();
        contentValues.put(DialogModule.ACTION_DISMISSED, new Integer(1));
        ((C0760LK) interfaceC11808km0).m4331a().m1923C("notification", contentValues, "opened = 0", null);
        ((C0854Ml) c12920rb1.f56230e).m4777c(0);
        return Ti2.f14964a;
    }
}
