package p000;

import android.graphics.Bitmap;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.replay.C7070i;
import io.sentry.android.replay.ReplayIntegration;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: d3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6406d3 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f42994i;

    /* renamed from: j */
    public final /* synthetic */ Object f42995j;

    /* renamed from: k */
    public final /* synthetic */ Object f42996k;

    /* renamed from: l */
    public final /* synthetic */ Object f42997l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6406d3(Object obj, Object obj2, InterfaceC8986Ge0 interfaceC8986Ge0, int i, int i2) {
        super(2);
        this.f42994i = i2;
        this.f42995j = obj;
        this.f42996k = obj2;
        this.f42997l = interfaceC8986Ge0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f42994i) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC14007yB2.m36031h((XN0) this.f42995j, (Function1) this.f42996k, (InterfaceC13254te0) this.f42997l, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return Ti2.f14964a;
            case 1:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    AbstractC1277TC.m6962a((AndroidComposeView) this.f42995j, (C7819ob) this.f42996k, (Function2) this.f42997l, c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 2:
                ((Number) obj2).intValue();
                AbstractC1277TC.m6962a((InterfaceC9159Jj1) this.f42995j, (C7819ob) this.f42996k, (Function2) this.f42997l, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                return Ti2.f14964a;
            case 3:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        return Ti2.f14964a;
                    }
                }
                C0510Hh c0510Hh = AbstractC0785Lh.f8816f;
                C8352wB c8352wB = (C8352wB) this.f42995j;
                Function2 function2 = (Function2) this.f42996k;
                C8352wB c8352wB2 = (C8352wB) this.f42997l;
                C10713e11 c10713e11 = C10713e11.f43760a;
                C1734aA m8779a = AbstractC1655Yz.m8779a(c0510Hh, C14046yV0.f61203n, interfaceC1537XB2, 6);
                int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB2);
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB2, c10713e11);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc = C1276TB.f14533b;
                c6548fC3.m29344c0();
                if (c6548fC3.f44762S) {
                    c6548fC3.m29359k(c1081qc);
                } else {
                    c6548fC3.m29364m0();
                }
                C0039Ab c0039Ab = C1276TB.f14537f;
                C90.m1074Z(interfaceC1537XB2, m8779a, c0039Ab);
                C0039Ab c0039Ab2 = C1276TB.f14536e;
                C90.m1074Z(interfaceC1537XB2, m29361l, c0039Ab2);
                C0039Ab c0039Ab3 = C1276TB.f14538g;
                if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(m33931y))) {
                    AbstractC0804Lz.m4602s(m33931y, c6548fC3, m33931y, c0039Ab3);
                }
                C0039Ab c0039Ab4 = C1276TB.f14535d;
                C90.m1074Z(interfaceC1537XB2, m34941E, c0039Ab4);
                C6415dA c6415dA = C6415dA.f43183a;
                InterfaceC11202h11 m28785b = c6415dA.m28785b(c10713e11, 1.0f, false);
                C0250Dn c0250Dn = C14046yV0.f61191b;
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
                int m33931y2 = AbstractC12937rh0.m33931y(interfaceC1537XB2);
                InterfaceC13119sn1 m29361l2 = c6548fC3.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(interfaceC1537XB2, m28785b);
                c6548fC3.m29344c0();
                if (c6548fC3.f44762S) {
                    c6548fC3.m29359k(c1081qc);
                } else {
                    c6548fC3.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB2, m10735d, c0039Ab);
                C90.m1074Z(interfaceC1537XB2, m29361l2, c0039Ab2);
                if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(m33931y2))) {
                    AbstractC0804Lz.m4602s(m33931y2, c6548fC3, m33931y2, c0039Ab3);
                }
                C90.m1074Z(interfaceC1537XB2, m34941E2, c0039Ab4);
                c8352wB.invoke(c6415dA, interfaceC1537XB2, 6);
                c6548fC3.m29367p(true);
                C0117Bn c0117Bn = C14046yV0.f61205p;
                c6415dA.getClass();
                C9808Vk0 c9808Vk0 = new C9808Vk0(c0117Bn);
                c10713e11.then(c9808Vk0);
                InterfaceC11202h11 m2908G = H02.m2908G(c9808Vk0, AbstractC1745aL.f19958a);
                InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
                int m33931y3 = AbstractC12937rh0.m33931y(interfaceC1537XB2);
                InterfaceC13119sn1 m29361l3 = c6548fC3.m29361l();
                InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(interfaceC1537XB2, m2908G);
                c6548fC3.m29344c0();
                if (c6548fC3.f44762S) {
                    c6548fC3.m29359k(c1081qc);
                } else {
                    c6548fC3.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB2, m10735d2, c0039Ab);
                C90.m1074Z(interfaceC1537XB2, m29361l3, c0039Ab2);
                if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(m33931y3))) {
                    AbstractC0804Lz.m4602s(m33931y3, c6548fC3, m33931y3, c0039Ab3);
                }
                C90.m1074Z(interfaceC1537XB2, m34941E3, c0039Ab4);
                int i = AbstractC0230DT.f2690a;
                AbstractC12937rh0.m33911e(AbstractC0868Mz.m4876c(interfaceC1537XB2, 26), AbstractC13102sh2.m34380a(interfaceC1537XB2, 10), FB1.m2174x0(642347978, new C1532X6(function2, c8352wB2, 3), interfaceC1537XB2), interfaceC1537XB2, 384);
                c6548fC3.m29367p(true);
                c6548fC3.m29367p(true);
                return Ti2.f14964a;
            case 4:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                if ((3 & ((Number) obj2).intValue()) == 2) {
                    C6548fC c6548fC4 = (C6548fC) interfaceC1537XB3;
                    if (c6548fC4.m29314A()) {
                        c6548fC4.m29330R();
                        return Ti2.f14964a;
                    }
                }
                InterfaceC11202h11 m3101E = AbstractC0492HP.m3101E(C10713e11.f43760a, "Container");
                M72 m72 = new M72((V31) this.f42995j, V31.class, "value", "getValue()Ljava/lang/Object;", 0);
                InterfaceC12947rk1 interfaceC12947rk1 = (InterfaceC12947rk1) this.f42996k;
                float f = AbstractC9101Ih1.f6536a;
                InterfaceC11202h11 m34976t = AbstractC13426uh0.m34976t(m3101E, new C6471e3(15, m72, interfaceC12947rk1));
                C8352wB c8352wB3 = (C8352wB) this.f42997l;
                InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
                int m33931y4 = AbstractC12937rh0.m33931y(interfaceC1537XB3);
                C6548fC c6548fC5 = (C6548fC) interfaceC1537XB3;
                InterfaceC13119sn1 m29361l4 = c6548fC5.m29361l();
                InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(interfaceC1537XB3, m34976t);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc2 = C1276TB.f14533b;
                c6548fC5.m29344c0();
                if (c6548fC5.f44762S) {
                    c6548fC5.m29359k(c1081qc2);
                } else {
                    c6548fC5.m29364m0();
                }
                C90.m1074Z(interfaceC1537XB3, m10735d3, C1276TB.f14537f);
                C90.m1074Z(interfaceC1537XB3, m29361l4, C1276TB.f14536e);
                C0039Ab c0039Ab5 = C1276TB.f14538g;
                if (c6548fC5.f44762S || !AbstractC10379bz0.m10859k(c6548fC5.m29325L(), Integer.valueOf(m33931y4))) {
                    AbstractC0804Lz.m4602s(m33931y4, c6548fC5, m33931y4, c0039Ab5);
                }
                C90.m1074Z(interfaceC1537XB3, m34941E4, C1276TB.f14535d);
                c8352wB3.invoke(interfaceC1537XB3, 0);
                c6548fC5.m29367p(true);
                return Ti2.f14964a;
            default:
                C7070i c7070i = (C7070i) obj;
                long longValue = ((Number) obj2).longValue();
                AbstractC10379bz0.m10865q(c7070i, "$this$onScreenshotRecorded");
                SentryAndroidOptions sentryAndroidOptions = ((ReplayIntegration) this.f42995j).f48331d;
                if (sentryAndroidOptions == null) {
                    AbstractC10379bz0.m10851d0("options");
                    throw null;
                }
                sentryAndroidOptions.getSessionReplay().getClass();
                Bitmap bitmap = (Bitmap) this.f42996k;
                String str = (String) ((YE1) this.f42997l).f18428a;
                AbstractC10379bz0.m10865q(bitmap, "bitmap");
                if (c7070i.m30936g() != null && !bitmap.isRecycled()) {
                    File m30936g = c7070i.m30936g();
                    if (m30936g != null) {
                        m30936g.mkdirs();
                    }
                    File file = new File(c7070i.m30936g(), longValue + BrandSafetyUtils.f38767a);
                    file.createNewFile();
                    synchronized (bitmap) {
                        if (!bitmap.isRecycled()) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                bitmap.compress(Bitmap.CompressFormat.JPEG, c7070i.f48425a.getSessionReplay().f47602h.screenshotQuality, fileOutputStream);
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                c7070i.m30934c(file, longValue, str);
                            } finally {
                            }
                        }
                    }
                }
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6406d3(Object obj, Object obj2, Object obj3, int i) {
        super(2);
        this.f42994i = i;
        this.f42995j = obj;
        this.f42996k = obj2;
        this.f42997l = obj3;
    }
}
