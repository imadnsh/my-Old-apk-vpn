package p000;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import kotlin.jvm.functions.Function2;

/* renamed from: ei0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10818ei0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C10491ci0 f44308f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10818ei0(C10491ci0 c10491ci0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44308f = c10491ci0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10818ei0(this.f44308f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10818ei0 c10818ei0 = (C10818ei0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10818ei0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C10491ci0 c10491ci0 = this.f44308f;
        Activity activity = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10491ci0.f22717a).f38469f;
        Ti2 ti2 = Ti2.f14964a;
        if (activity == null) {
            return ti2;
        }
        AndroidUtils.f38450a.getClass();
        String m24982d = AndroidUtils.m24982d(activity, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
        String m24982d2 = AndroidUtils.m24982d(activity, "onesignal_gms_missing_alert_button_update", "Update");
        String m24982d3 = AndroidUtils.m24982d(activity, "onesignal_gms_missing_alert_button_skip", "Skip");
        new AlertDialog.Builder(activity).setMessage(m24982d).setPositiveButton(m24982d2, new DialogInterfaceOnClickListenerC0421GS(1, c10491ci0, activity)).setNegativeButton(m24982d3, new DialogInterfaceOnClickListenerC10655di0(c10491ci0, 0)).setNeutralButton(AndroidUtils.m24982d(activity, "onesignal_gms_missing_alert_button_close", "Close"), (DialogInterface.OnClickListener) null).create().show();
        return ti2;
    }
}
