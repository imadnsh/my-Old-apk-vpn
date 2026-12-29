package com.adapty.p007ui.internal.p008ui;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.utils.ConstsKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC0868Mz;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC14007yB2;
import p000.AbstractC1977bq;
import p000.AbstractC6490eM;
import p000.AbstractC9028Gz0;
import p000.AbstractC9231Ks1;
import p000.AbstractC9393Ns1;
import p000.AbstractC9447Os1;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8604zz;
import p000.C90;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"Lh11;", "modifier", "LTi2;", "Loading", "(Lh11;LXB;II)V", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LoadingKt {
    public static final void Loading(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        long m4876c;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(164545086);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 11) == 2 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C10713e11 c10713e11 = C10713e11.f43760a;
            if (i4 != 0) {
                interfaceC11202h11 = c10713e11;
            }
            C0250Dn c0250Dn = C14046yV0.f61195f;
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(AbstractC13019s81.m34115q(interfaceC11202h11.then(AbstractC1783b.f20567c), LoadingKt$Loading$1.INSTANCE, 6), AbstractC14007yB2.m36029f(ConstsKt.LOADING_BG_COLOR), AbstractC6490eM.f44028d);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2901z);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                Integer progressCustomColorOrNull = UtilsKt.getProgressCustomColorOrNull(context);
                m29325L = progressCustomColorOrNull != null ? new C8604zz(AbstractC14007yB2.m36028e(progressCustomColorOrNull.intValue())) : null;
                c6548fC.m29358j0(m29325L);
            }
            C8604zz c8604zz = (C8604zz) m29325L;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(c10713e11, 64);
            if (c8604zz != null) {
                m4876c = c8604zz.f62156a;
            } else {
                float f = AbstractC9231Ks1.f8245a;
                float f2 = AbstractC9447Os1.f11181a;
                m4876c = AbstractC0868Mz.m4876c(c6548fC, 26);
            }
            AbstractC9393Ns1.m5051a(m9433l, m4876c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, c6548fC, 6);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new LoadingKt$Loading$3(interfaceC11202h11, i, i2);
    }
}
