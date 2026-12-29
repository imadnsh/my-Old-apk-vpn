package com.adapty.p007ui.internal.p008ui;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0677K8;
import p000.AbstractC10379bz0;
import p000.AbstractC1037PY;
import p000.AbstractC11621je0;
import p000.AbstractC1628Yb;
import p000.AbstractC9028Gz0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C9121Ir1;
import p000.Cg2;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC1537XB;
import p000.InterfaceC9672Sx0;
import p000.V31;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, m32050d2 = {"Lh11;", "LSx0;", "interactionSource", "buttonPressDim", "(Lh11;LSx0;LXB;I)Lh11;", "", "PRESSED_CONTENT_ALPHA", "F", "", "PRESS_FADE_IN_MS", "I", "PRESS_FADE_OUT_MS", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PressFeedbackKt {
    private static final float PRESSED_CONTENT_ALPHA = 0.83f;
    private static final int PRESS_FADE_IN_MS = 0;
    private static final int PRESS_FADE_OUT_MS = 100;

    public static final InterfaceC11202h11 buttonPressDim(InterfaceC11202h11 interfaceC11202h11, InterfaceC9672Sx0 interfaceC9672Sx0, InterfaceC1537XB interfaceC1537XB, int i) {
        AbstractC10379bz0.m10865q(interfaceC11202h11, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9672Sx0, "interactionSource");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(379546001);
        int i2 = i >> 3;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC.m29358j0(m29325L);
        }
        V31 v31 = (V31) m29325L;
        boolean z = (((i2 & 14) ^ 6) > 4 && c6548fC.m29349f(interfaceC9672Sx0)) || (i2 & 6) == 4;
        Object m29325L2 = c6548fC.m29325L();
        if (z || m29325L2 == z81) {
            m29325L2 = new C9121Ir1(interfaceC9672Sx0, v31, null);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2883h(c6548fC, interfaceC9672Sx0, (Function2) m29325L2);
        InterfaceC10548d02 m8641a = AbstractC1628Yb.m8641a(buttonPressDim$lambda$0(v31) ? PRESSED_CONTENT_ALPHA : 1.0f, AbstractC0677K8.m4002A0(buttonPressDim$lambda$0(v31) ? 0 : 100, 0, AbstractC1037PY.f11648b, 2), "buttonPressAlpha", c6548fC, 3072);
        boolean m29349f = c6548fC.m29349f(m8641a);
        Object m29325L3 = c6548fC.m29325L();
        if (m29349f || m29325L3 == z81) {
            m29325L3 = new PressFeedbackKt$buttonPressDim$1$1(m8641a);
            c6548fC.m29358j0(m29325L3);
        }
        InterfaceC11202h11 m1307W = Cg2.m1307W(interfaceC11202h11, (Function1) m29325L3);
        c6548fC.m29367p(false);
        return m1307W;
    }

    private static final boolean buttonPressDim$lambda$0(InterfaceC10548d02 interfaceC10548d02) {
        return ((Boolean) interfaceC10548d02.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float buttonPressDim$lambda$1(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).floatValue();
    }
}
