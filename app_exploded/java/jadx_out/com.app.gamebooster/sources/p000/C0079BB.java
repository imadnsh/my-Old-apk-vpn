package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.utils.Logger;

/* renamed from: BB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0079BB implements InterfaceC9148Je0 {

    /* renamed from: a */
    public final /* synthetic */ int f898a;

    public /* synthetic */ C0079BB(int i) {
        this.f898a = i;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // p000.InterfaceC9148Je0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        int i2;
        switch (this.f898a) {
            case 0:
                InterfaceC12691q72 interfaceC12691q72 = (InterfaceC12691q72) obj;
                InterfaceC10405c72 interfaceC10405c72 = (InterfaceC10405c72) obj2;
                InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) obj3;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj4;
                int intValue = ((Integer) obj5).intValue();
                if ((intValue & 6) == 0) {
                    i = ((intValue & 8) == 0 ? ((C6548fC) interfaceC1537XB).m29349f(interfaceC12691q72) : ((C6548fC) interfaceC1537XB).m29353h(interfaceC12691q72) ? 4 : 2) | intValue;
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= (intValue & 64) == 0 ? ((C6548fC) interfaceC1537XB).m29349f(interfaceC10405c72) : ((C6548fC) interfaceC1537XB).m29353h(interfaceC10405c72) ? 32 : 16;
                }
                if ((intValue & 384) == 0) {
                    i |= ((C6548fC) interfaceC1537XB).m29353h(interfaceC13254te0) ? 256 : 128;
                }
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(i & 1, (i & 1171) != 1170)) {
                    AbstractC1486WP.m7936c(interfaceC12691q72, interfaceC10405c72, interfaceC13254te0, c6548fC, i & IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW);
                } else {
                    c6548fC.m29330R();
                }
                break;
            case 1:
                InterfaceC12691q72 interfaceC12691q722 = (InterfaceC12691q72) obj;
                InterfaceC10405c72 interfaceC10405c722 = (InterfaceC10405c72) obj2;
                InterfaceC13254te0 interfaceC13254te02 = (InterfaceC13254te0) obj3;
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj4;
                int intValue2 = ((Integer) obj5).intValue();
                if ((intValue2 & 6) == 0) {
                    i2 = ((intValue2 & 8) == 0 ? ((C6548fC) interfaceC1537XB2).m29349f(interfaceC12691q722) : ((C6548fC) interfaceC1537XB2).m29353h(interfaceC12691q722) ? 4 : 2) | intValue2;
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= (intValue2 & 64) == 0 ? ((C6548fC) interfaceC1537XB2).m29349f(interfaceC10405c722) : ((C6548fC) interfaceC1537XB2).m29353h(interfaceC10405c722) ? 32 : 16;
                }
                if ((intValue2 & 384) == 0) {
                    i2 |= ((C6548fC) interfaceC1537XB2).m29353h(interfaceC13254te02) ? 256 : 128;
                }
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (c6548fC2.m29327O(i2 & 1, (i2 & 1171) != 1170)) {
                    AbstractC1486WP.m7936c(interfaceC12691q722, interfaceC10405c722, interfaceC13254te02, c6548fC2, i2 & IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW);
                } else {
                    c6548fC2.m29330R();
                }
                break;
            default:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                long j = ((C13512v92) obj5).f58877a;
                String obj6 = ((CharSequence) obj4).subSequence(C13512v92.m35091f(j), C13512v92.m35090e(j)).toString();
                Intent putExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", booleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = putExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", obj6);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6((Context) obj, className);
                break;
        }
        return Ti2.f14964a;
    }
}
