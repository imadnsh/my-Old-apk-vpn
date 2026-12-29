package p000;

import android.content.Context;
import com.onesignal.common.AndroidUtils;
import com.safedk.android.internal.SafeDKWebAppInterface;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rk2 {

    /* renamed from: a */
    public final InterfaceC8790Co0 f13320a;

    /* renamed from: b */
    public final InterfaceC9976Yn0 f13321b;

    /* renamed from: c */
    public final C10777eR1 f13322c;

    /* renamed from: d */
    public final C11645jm0 f13323d;

    /* renamed from: e */
    public final C9280Lq0 f13324e;

    /* renamed from: f */
    public final C12811qt1 f13325f;

    /* renamed from: g */
    public final C13980y22 f13326g;

    /* renamed from: h */
    public final C7791oD f13327h;

    /* renamed from: i */
    public final C10157af1 f13328i;

    /* renamed from: j */
    public final String f13329j;

    /* renamed from: k */
    public final String f13330k;

    /* renamed from: l */
    public final AndroidUtils f13331l;

    /* renamed from: m */
    public final InterfaceC13254te0 f13332m;

    public Rk2(InterfaceC8790Co0 interfaceC8790Co0, InterfaceC9976Yn0 interfaceC9976Yn0, C10777eR1 c10777eR1, C11645jm0 c11645jm0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C13980y22 c13980y22, C7791oD c7791oD, C10157af1 c10157af1, String str, String str2, AndroidUtils androidUtils, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC8790Co0, "preferencesService");
        AbstractC10379bz0.m10865q(interfaceC9976Yn0, "operationRepo");
        AbstractC10379bz0.m10865q(c10777eR1, "services");
        AbstractC10379bz0.m10865q(c11645jm0, "idManager");
        AbstractC10379bz0.m10865q(c9280Lq0, "identityModelStore");
        AbstractC10379bz0.m10865q(c12811qt1, "propertiesModelStore");
        AbstractC10379bz0.m10865q(c13980y22, "subscriptionModelStore");
        AbstractC10379bz0.m10865q(c7791oD, "configModel");
        AbstractC10379bz0.m10865q(c10157af1, "oneSignalUtils");
        AbstractC10379bz0.m10865q(androidUtils, "androidUtils");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "appContextProvider");
        this.f13320a = interfaceC8790Co0;
        this.f13321b = interfaceC9976Yn0;
        this.f13322c = c10777eR1;
        this.f13323d = c11645jm0;
        this.f13324e = c9280Lq0;
        this.f13325f = c12811qt1;
        this.f13326g = c13980y22;
        this.f13327h = c7791oD;
        this.f13328i = c10157af1;
        this.f13329j = str;
        this.f13330k = str2;
        this.f13331l = androidUtils;
        this.f13332m = interfaceC13254te0;
    }

    /* renamed from: a */
    public static void m6472a(Rk2 rk2, boolean z, C11106gT0 c11106gT0, int i) {
        Object obj;
        String m31771a;
        String str;
        K22 k22;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            c11106gT0 = null;
        }
        PS0.m5634a("createAndSwitchToNewUser()", null);
        rk2.f13323d.getClass();
        String m31771a2 = C11645jm0.m31771a();
        C9226Kq0 c9226Kq0 = new C9226Kq0();
        AbstractC10379bz0.m10865q(m31771a2, "value");
        Q01.m5820J(c9226Kq0, "onesignal_id", m31771a2, 12);
        C12648pt1 c12648pt1 = new C12648pt1();
        Q01.m5820J(c12648pt1, "onesignalId", m31771a2, 12);
        if (c11106gT0 != null) {
            c11106gT0.invoke(c9226Kq0, c12648pt1);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = rk2.f13326g.m10931f().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC10379bz0.m10859k(((C13817x22) obj).getId(), rk2.f13327h.getPushSubscriptionId())) {
                    break;
                }
            }
        }
        C13817x22 c13817x22 = (C13817x22) obj;
        C13817x22 c13817x222 = new C13817x22();
        if (c13817x22 == null || (m31771a = c13817x22.getId()) == null) {
            rk2.f13323d.getClass();
            m31771a = C11645jm0.m31771a();
        }
        c13817x222.m5843z(m31771a);
        c13817x222.m35646T(L22.PUSH);
        c13817x222.m35643P(c13817x22 != null ? c13817x22.getOptedIn() : true);
        if (c13817x22 == null || (str = c13817x22.getAddress()) == null) {
            str = "";
        }
        Q01.m5820J(c13817x222, SafeDKWebAppInterface.f40850j, str, 12);
        if (c13817x22 == null || (k22 = c13817x22.getStatus()) == null) {
            k22 = K22.NO_PERMISSION;
        }
        c13817x222.m35645S(k22);
        Q01.m5813B(c13817x222, "remoteDisabledReason", c13817x22 != null ? c13817x22.getRemoteDisabledReason() : 0, null, 12);
        c13817x222.f60102e = c13817x22 != null ? c13817x22.getRemoteDisableClearedByUser() : false;
        rk2.f13328i.getClass();
        c13817x222.m35644R(C10157af1.m9308a());
        String str2 = rk2.f13330k;
        if (str2 == null) {
            str2 = "";
        }
        c13817x222.m35642O(str2);
        String str3 = rk2.f13329j;
        if (str3 == null) {
            str3 = "";
        }
        c13817x222.m35641N(str3);
        AndroidUtils androidUtils = rk2.f13331l;
        Context context = (Context) rk2.f13332m.invoke();
        androidUtils.getClass();
        String m24979a = AndroidUtils.m24979a(context);
        c13817x222.m35640L(m24979a != null ? m24979a : "");
        rk2.f13327h.m32955L(c13817x222.getId());
        arrayList.add(c13817x222);
        rk2.f13326g.m10929c("NO_PROPOGATE");
        rk2.f13324e.m32483b(c9226Kq0, "NORMAL");
        rk2.f13325f.m32483b(c12648pt1, "NORMAL");
        if (z) {
            rk2.f13326g.mo10936m("NO_PROPOGATE", arrayList);
        } else {
            rk2.f13326g.mo10936m("NORMAL", arrayList);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0117, code lost:
    
        if (r16 == null) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6473b(boolean r18) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Rk2.m6473b(boolean):void");
    }

    public /* synthetic */ Rk2(InterfaceC8790Co0 interfaceC8790Co0, InterfaceC9976Yn0 interfaceC9976Yn0, C10777eR1 c10777eR1, C11645jm0 c11645jm0, C9280Lq0 c9280Lq0, C12811qt1 c12811qt1, C13980y22 c13980y22, C7791oD c7791oD, C10157af1 c10157af1, String str, String str2, AndroidUtils androidUtils, InterfaceC13254te0 interfaceC13254te0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC8790Co0, interfaceC9976Yn0, c10777eR1, (i & 8) != 0 ? C11645jm0.f50358a : c11645jm0, c9280Lq0, c12811qt1, c13980y22, c7791oD, (i & 256) != 0 ? C10157af1.f20200a : c10157af1, (i & 512) != 0 ? null : str, (i & 1024) != 0 ? null : str2, (i & 2048) != 0 ? AndroidUtils.f38450a : androidUtils, interfaceC13254te0);
    }
}
