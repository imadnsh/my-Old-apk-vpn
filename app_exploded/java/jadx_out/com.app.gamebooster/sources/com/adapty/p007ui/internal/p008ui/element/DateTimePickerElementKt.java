package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import androidx.media3.common.C1848C;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.DateTime;
import com.adapty.p007ui.internal.p008ui.element.DateTimePickerElement;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC0868Mz;
import p000.AbstractC0892NL;
import p000.AbstractC10379bz0;
import p000.AbstractC11415iK1;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.AbstractC14007yB2;
import p000.AbstractC1977bq;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0184Cn;
import p000.C0648Jh;
import p000.C0737Kz;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1090QL;
import p000.C10987fk0;
import p000.C11578jK1;
import p000.C12067mK1;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C1546XK;
import p000.C6548fC;
import p000.C8604zz;
import p000.C8700Ax0;
import p000.C8754Bx0;
import p000.C90;
import p000.D02;
import p000.EnumC1281TG;
import p000.FB1;
import p000.H02;
import p000.InterfaceC11202h11;
import p000.InterfaceC11588jP1;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC8489yF;
import p000.InterfaceC9981Yp1;
import p000.ND1;
import p000.S32;
import p000.TJ1;
import p000.Ti2;
import p000.UW0;
import p000.V31;
import p000.V82;
import p000.Z32;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a3\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\t\u001a]\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0015\u001a]\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0015\u001a3\u0010!\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 \u001a?\u0010\"\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u0002H\u0003¢\u0006\u0004\b\"\u0010#\u001a1\u0010&\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040$H\u0003¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)\u001a!\u0010-\u001a\u00020**\u00020*2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b+\u0010,\u001a#\u0010/\u001a\u00020.2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u00103\u001a\u0017\u00104\u001a\u00020%2\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105\u001a\u001f\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00108\u001a'\u0010;\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020%H\u0002¢\u0006\u0004\b;\u0010<\u001a7\u0010@\u001a\u00020\n2\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%2\u0006\u0010?\u001a\u00020%2\u0006\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020%H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010B\u001a\u00020%2\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%H\u0002¢\u0006\u0004\bB\u0010C\u001a+\u0010D\u001a\u00020\n2\u0006\u00101\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010E\u001a\u0017\u0010F\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\bF\u0010G\u001a\u0017\u0010H\u001a\u00020\u001b2\u0006\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\bH\u0010G\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006I"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;", "element", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "DateTimePickerContent", "(Lcom/adapty/ui/internal/ui/element/DateTimePickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V", "", "currentMs", "", "showDate", "showTime", "minMs", "maxMs", "Lzz;", "tint", "onChange", "GraphicalPicker-V-9fs2A", "(JZZLjava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function1;LXB;I)V", "GraphicalPicker", "WheelPicker-V-9fs2A", "WheelPicker", "CompactPicker-V-9fs2A", "CompactPicker", "", "label", "Lkotlin/Function0;", "onClick", "CompactChip-iJQMabo", "(Ljava/lang/String;JLte0;LXB;I)V", "CompactChip", "InlineDatePicker", "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;LXB;I)V", "Lkotlin/Function2;", "", "InlineTimePicker", "(JLkotlin/jvm/functions/Function2;LXB;I)V", "consumePointerInput", "(Lh11;)Lh11;", "LKz;", "withTint-4WTKRHQ", "(LKz;J)LKz;", "withTint", "LjP1;", "rangeSelectableDates", "(Ljava/lang/Long;Ljava/lang/Long;)LjP1;", "ms", "startOfDayUtc", "(J)J", "yearOf", "(J)I", "dateMs", "combineDateAndTime", "(JJ)J", "hour", "minute", "replaceTime", "(JII)J", "year", "month", "day", "buildMs", "(IIIII)J", "daysInMonth", "(II)I", "clampMs", "(JLjava/lang/Long;Ljava/lang/Long;)J", "formatDate", "(J)Ljava/lang/String;", "formatTime", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DateTimePickerElement.Kind.values().length];
            try {
                iArr[DateTimePickerElement.Kind.Compact.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DateTimePickerElement.Kind.Wheel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DateTimePickerElement.Kind.Graphical.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: CompactChip-iJQMabo, reason: not valid java name */
    public static final void m36562CompactChipiJQMabo(String str, long j, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1948376565);
        if ((i & 14) == 0) {
            i2 = (c6548fC2.m29349f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC2.m29347e(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC2.m29353h(interfaceC13254te0) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            float f = 8;
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(C10713e11.f43760a, C8604zz.m36408b(0.12f, j), TJ1.m6991a(f));
            boolean m29349f = c6548fC2.m29349f(interfaceC13254te0);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new DateTimePickerElementKt$CompactChip$1$1(interfaceC13254te0);
                c6548fC2.m29358j0(m29325L);
            }
            InterfaceC11202h11 m2910I = H02.m2910I(AbstractC13019s81.m34115q(m2901z, (InterfaceC13254te0) m29325L, 7), 12, f);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m2910I);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            V82.m7584b(str, null, j, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6548fC2, (i2 & 14) | ((i2 << 3) & 896), 0, 131066);
            c6548fC = c6548fC2;
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new DateTimePickerElementKt$CompactChip$3(str, j, interfaceC13254te0, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x020c, code lost:
    
        if (r1 == r16) goto L103;
     */
    /* renamed from: CompactPicker-V-9fs2A, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m36563CompactPickerV9fs2A(long r17, boolean r19, boolean r20, java.lang.Long r21, java.lang.Long r22, long r23, kotlin.jvm.functions.Function1 r25, p000.InterfaceC1537XB r26, int r27) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.DateTimePickerElementKt.m36563CompactPickerV9fs2A(long, boolean, boolean, java.lang.Long, java.lang.Long, long, kotlin.jvm.functions.Function1, XB, int):void");
    }

    private static final boolean CompactPicker_V_9fs2A$lambda$26(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactPicker_V_9fs2A$lambda$27(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    private static final boolean CompactPicker_V_9fs2A$lambda$29(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactPicker_V_9fs2A$lambda$30(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DateTimePickerContent(DateTimePickerElement dateTimePickerElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        AdaptyUI.FlowConfiguration.Asset.Composite composite;
        boolean z;
        AdaptyUI.FlowConfiguration.Asset.Color color;
        AdaptyUI.FlowConfiguration.Asset.Color color2;
        Long l;
        Long l2;
        C6548fC c6548fC;
        AdaptyUI.FlowConfiguration.Asset.Color color3;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1124676387);
        int i2 = (i & 14) == 0 ? (c6548fC2.m29349f(dateTimePickerElement) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i2 |= c6548fC2.m29353h(function1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(c6548fC2, 0);
            NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = Long.valueOf(System.currentTimeMillis());
                c6548fC2.m29358j0(m29325L);
            }
            long longValue = ((Number) m29325L).longValue();
            Long jsLong = StateHandlerKt.toJsLong(StateHandlerKt.get(resolveState, dateTimePickerElement.getValue(), c6548fC2, 64));
            long longValue2 = jsLong != null ? jsLong.longValue() : longValue;
            VisualValue color4 = dateTimePickerElement.getColor();
            c6548fC2.m29338Z(745785991);
            if (color4 == null) {
                z = false;
                composite = null;
            } else {
                String m4591h = AbstractC0804Lz.m4591h(c6548fC2, 903680242, color4, c6548fC2, 0);
                if (m4591h == null) {
                    z = false;
                } else {
                    Iterator<T> it = color4.getOrderedTypes().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (((Boolean) ((VisualValue.Type) obj).getCondition().invoke(m4591h)).booleanValue()) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    VisualValue.Type type = (VisualValue.Type) obj;
                    int i3 = type == null ? -1 : AssetKt.WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i3 == 1) {
                        c6548fC2.m29338Z(778861027);
                        boolean m29349f = c6548fC2.m29349f(m4591h);
                        Object m29325L2 = c6548fC2.m29325L();
                        if (m29349f || m29325L2 == z81) {
                            AdaptyUI.FlowConfiguration.Asset.Composite composite2 = new AdaptyUI.FlowConfiguration.Asset.Composite(new AdaptyUI.FlowConfiguration.Asset.Color(ColorKt.parseColorInt(m4591h), null, 2, null), null, 2, null);
                            if (!(composite2.getMain() instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                composite2 = null;
                            }
                            c6548fC2.m29358j0(composite2);
                            m29325L2 = composite2;
                        }
                        composite = (AdaptyUI.FlowConfiguration.Asset.Composite) m29325L2;
                        z = false;
                        c6548fC2.m29367p(false);
                    } else if (i3 != 2) {
                        c6548fC2.m29338Z(-1625105397);
                        c6548fC2.m29367p(false);
                        z = false;
                    } else {
                        Map m4598o = AbstractC0804Lz.m4598o(c6548fC2, 778861199, c6548fC2, 0, -1200797525);
                        AdaptyUI.FlowConfiguration.Asset asset = UtilsKt.getAsset(m4598o, m4591h, true, c6548fC2, 392);
                        if (asset != null) {
                            if (!(asset instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                asset = null;
                            }
                            color = (AdaptyUI.FlowConfiguration.Asset.Color) asset;
                        } else {
                            color = null;
                        }
                        AdaptyUI.FlowConfiguration.Asset asset2 = UtilsKt.getAsset(m4598o, m4591h, false, c6548fC2, 392);
                        if (asset2 != null) {
                            if (!(asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                asset2 = null;
                            }
                            color2 = (AdaptyUI.FlowConfiguration.Asset.Color) asset2;
                        } else {
                            color2 = null;
                        }
                        AdaptyUI.FlowConfiguration.Asset.Composite composite3 = (color == null || color2 == null) ? color2 != null ? new AdaptyUI.FlowConfiguration.Asset.Composite(color2, null, 2, null) : null : new AdaptyUI.FlowConfiguration.Asset.Composite(color, color2);
                        z = false;
                        c6548fC2.m29367p(false);
                        c6548fC2.m29367p(false);
                        composite = composite3;
                    }
                    c6548fC2.m29367p(z);
                }
                composite = null;
                c6548fC2.m29367p(z);
            }
            c6548fC2.m29367p(z);
            C8604zz c8604zz = (composite == null || (color3 = (AdaptyUI.FlowConfiguration.Asset.Color) composite.getMain()) == null) ? null : new C8604zz(AbstractC14007yB2.m36028e(color3.getValue()));
            c6548fC2.m29338Z(745785976);
            long j = c8604zz == null ? ((C0737Kz) c6548fC2.m29357j(AbstractC0868Mz.f9806a)).f8327a : c8604zz.f62156a;
            c6548fC2.m29367p(false);
            DateTime minDate = dateTimePickerElement.getMinDate();
            Long valueOf = minDate != null ? Long.valueOf(minDate.resolveTimestampMs(longValue)) : null;
            DateTime maxDate = dateTimePickerElement.getMaxDate();
            Long valueOf2 = maxDate != null ? Long.valueOf(maxDate.resolveTimestampMs(longValue)) : null;
            c6548fC2.m29338Z(745786273);
            if (valueOf == null || valueOf2 == null || valueOf.longValue() <= valueOf2.longValue()) {
                l = valueOf;
            } else {
                boolean m29349f2 = c6548fC2.m29349f(valueOf) | c6548fC2.m29349f(valueOf2);
                Object m29325L3 = c6548fC2.m29325L();
                if (m29349f2 || m29325L3 == z81) {
                    m29325L3 = new DateTimePickerElementKt$DateTimePickerContent$1$1(valueOf, valueOf2, null);
                    c6548fC2.m29358j0(m29325L3);
                }
                AbstractC9028Gz0.m2883h(c6548fC2, Ti2.f14964a, (Function2) m29325L3);
                l = valueOf2;
            }
            c6548fC2.m29367p(false);
            DateTimePickerElement.Components components = (dateTimePickerElement.getComponents().getDate() || dateTimePickerElement.getComponents().getHourAndMinute()) ? dateTimePickerElement.getComponents() : DateTimePickerElement.Components.INSTANCE.getDefault();
            Object[] objArr = {l, valueOf2, function1, dateTimePickerElement, navigationEntry};
            boolean z2 = false;
            for (int i4 = 0; i4 < 5; i4++) {
                z2 |= c6548fC2.m29349f(objArr[i4]);
            }
            Object m29325L4 = c6548fC2.m29325L();
            if (z2 || m29325L4 == z81) {
                l2 = valueOf2;
                m29325L4 = new DateTimePickerElementKt$DateTimePickerContent$onDateChanged$1$1(l, l2, function1, dateTimePickerElement, navigationEntry);
                c6548fC2.m29358j0(m29325L4);
            } else {
                l2 = valueOf2;
            }
            Function1 function12 = (Function1) m29325L4;
            InterfaceC11202h11 consumePointerInput = ((Boolean) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalUiEnabled())).booleanValue() ? interfaceC11202h11 : consumePointerInput(interfaceC11202h11);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, consumePointerInput);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            int i5 = WhenMappings.$EnumSwitchMapping$0[dateTimePickerElement.getKind().ordinal()];
            if (i5 == 1) {
                long j2 = longValue2;
                Long l3 = l2;
                c6548fC = c6548fC2;
                c6548fC.m29338Z(1828241728);
                m36563CompactPickerV9fs2A(j2, components.getDate(), components.getHourAndMinute(), l, l3, j, function12, c6548fC, 0);
                c6548fC.m29367p(false);
            } else if (i5 == 2) {
                long j3 = longValue2;
                Long l4 = l2;
                c6548fC = c6548fC2;
                c6548fC.m29338Z(1828242080);
                m36565WheelPickerV9fs2A(j3, components.getDate(), components.getHourAndMinute(), l, l4, j, function12, c6548fC, 0);
                c6548fC.m29367p(false);
            } else if (i5 != 3) {
                c6548fC2.m29338Z(1828242749);
                c6548fC2.m29367p(false);
                c6548fC = c6548fC2;
            } else {
                c6548fC2.m29338Z(1828242434);
                m36564GraphicalPickerV9fs2A(longValue2, components.getDate(), components.getHourAndMinute(), l, l2, j, function12, c6548fC2, 0);
                c6548fC = c6548fC2;
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new DateTimePickerElementKt$DateTimePickerContent$3(dateTimePickerElement, function1, interfaceC11202h11, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: GraphicalPicker-V-9fs2A, reason: not valid java name */
    public static final void m36564GraphicalPickerV9fs2A(long j, boolean z, boolean z2, Long l, Long l2, long j2, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        boolean z3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-2023112487);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29347e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            z3 = z2;
            i2 |= c6548fC.m29351g(z3) ? 256 : 128;
        } else {
            z3 = z2;
        }
        if ((i & 7168) == 0) {
            i2 |= c6548fC.m29349f(l) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c6548fC.m29349f(l2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c6548fC.m29347e(j2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 1048576 : 524288;
        }
        int i3 = i2;
        if ((i3 & 2995931) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            UW0.m7321a(m36570withTint4WTKRHQ((C0737Kz) c6548fC.m29357j(AbstractC0868Mz.f9806a), j2), null, null, FB1.m2147S(c6548fC, 615565485, new DateTimePickerElementKt$GraphicalPicker$1(z, j, l, l2, function1, i3, z3)), c6548fC, 3072);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new DateTimePickerElementKt$GraphicalPicker$2(j, z, z2, l, l2, j2, function1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineDatePicker(long j, Long l, Long l2, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1217629880);
        if ((i & 14) == 0) {
            i2 = (c6548fC.m29347e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c6548fC.m29349f(l) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c6548fC.m29349f(l2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Long valueOf = Long.valueOf(j);
            boolean m29349f = c6548fC.m29349f(l) | c6548fC.m29349f(l2);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                m29325L = rangeSelectableDates(l, l2);
                c6548fC.m29358j0(m29325L);
            }
            C1090QL m4946o = AbstractC0892NL.m4946o(valueOf, (InterfaceC11588jP1) m29325L, c6548fC, i2 & 14, 6);
            AbstractC0892NL.m4933b(m4946o, null, null, null, null, false, null, c6548fC, 224256, 70);
            boolean m29349f2 = c6548fC.m29349f(Long.valueOf(j)) | c6548fC.m29349f(m4946o) | c6548fC.m29349f(function1);
            Object m29325L2 = c6548fC.m29325L();
            if (m29349f2 || m29325L2 == z81) {
                DateTimePickerElementKt$InlineDatePicker$1$1 dateTimePickerElementKt$InlineDatePicker$1$1 = new DateTimePickerElementKt$InlineDatePicker$1$1(m4946o, j, function1, null);
                m4946o = m4946o;
                c6548fC.m29358j0(dateTimePickerElementKt$InlineDatePicker$1$1);
                m29325L2 = dateTimePickerElementKt$InlineDatePicker$1$1;
            }
            AbstractC9028Gz0.m2883h(c6548fC, m4946o, (Function2) m29325L2);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new DateTimePickerElementKt$InlineDatePicker$2(j, l, l2, function1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r0 == p000.C1472WB.f16785a) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void InlineTimePicker(long r11, kotlin.jvm.functions.Function2 r13, p000.InterfaceC1537XB r14, int r15) {
        /*
            r4 = r14
            fC r4 = (p000.C6548fC) r4
            r14 = 664089206(0x27953276, float:4.1410518E-15)
            r4.m29340a0(r14)
            r14 = r15 & 14
            if (r14 != 0) goto L18
            boolean r14 = r4.m29347e(r11)
            if (r14 == 0) goto L15
            r14 = 4
            goto L16
        L15:
            r14 = 2
        L16:
            r14 = r14 | r15
            goto L19
        L18:
            r14 = r15
        L19:
            r0 = r15 & 112(0x70, float:1.57E-43)
            if (r0 != 0) goto L29
            boolean r0 = r4.m29353h(r13)
            if (r0 == 0) goto L26
            r0 = 32
            goto L28
        L26:
            r0 = 16
        L28:
            r14 = r14 | r0
        L29:
            r14 = r14 & 91
            r0 = 18
            if (r14 != r0) goto L3b
            boolean r14 = r4.m29314A()
            if (r14 != 0) goto L36
            goto L3b
        L36:
            r4.m29330R()
            r9 = r13
            goto L7c
        L3b:
            java.lang.Long r14 = java.lang.Long.valueOf(r11)
            boolean r14 = r4.m29349f(r14)
            java.lang.Object r0 = r4.m29325L()
            if (r14 != 0) goto L4d
            Z81 r14 = p000.C1472WB.f16785a
            if (r0 != r14) goto L57
        L4d:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r0.setTimeInMillis(r11)
            r4.m29358j0(r0)
        L57:
            java.util.Calendar r0 = (java.util.Calendar) r0
            r14 = 11
            int r7 = r0.get(r14)
            r14 = 12
            int r8 = r0.get(r14)
            zb2 r0 = p000.AbstractC13573vb2.m35171t(r7, r8, r4)
            r3 = 0
            r5 = 8
            r1 = 0
            r2 = 0
            p000.AbstractC13573vb2.m35158g(r0, r1, r2, r3, r4, r5)
            com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1 r5 = new com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$1
            r10 = 0
            r9 = r13
            r6 = r0
            r5.<init>(r6, r7, r8, r9, r10)
            p000.AbstractC9028Gz0.m2883h(r4, r0, r5)
        L7c:
            ND1 r13 = r4.m29369r()
            if (r13 != 0) goto L83
            return
        L83:
            com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$2 r14 = new com.adapty.ui.internal.ui.element.DateTimePickerElementKt$InlineTimePicker$2
            r14.<init>(r11, r9, r15)
            r13.f9985d = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.DateTimePickerElementKt.InlineTimePicker(long, kotlin.jvm.functions.Function2, XB, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: WheelPicker-V-9fs2A, reason: not valid java name */
    public static final void m36565WheelPickerV9fs2A(long j, boolean z, boolean z2, Long l, Long l2, long j2, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i) {
        List list;
        List list2;
        int i2;
        Object obj;
        List list3;
        List list4;
        int i3;
        int i4;
        Z81 z81;
        int i5;
        int i6;
        C6548fC c6548fC;
        Object dateTimePickerElementKt$WheelPicker$1$1$1;
        int i7;
        int i8;
        int i9;
        int i10;
        C6548fC c6548fC2;
        C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
        c6548fC3.m29340a0(-1900617183);
        int i11 = (i & 14) == 0 ? (c6548fC3.m29347e(j) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i11 |= c6548fC3.m29351g(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i11 |= c6548fC3.m29351g(z2) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i11 |= c6548fC3.m29349f(l) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i11 |= c6548fC3.m29349f(l2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i11 |= c6548fC3.m29347e(j2) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((3670016 & i) == 0) {
            i11 |= c6548fC3.m29353h(function1) ? 1048576 : 524288;
        }
        if ((i11 & 2995931) == 599186 && c6548fC3.m29314A()) {
            c6548fC3.m29330R();
            c6548fC2 = c6548fC3;
        } else {
            boolean m29349f = c6548fC3.m29349f(Long.valueOf(j));
            Object m29325L = c6548fC3.m29325L();
            Z81 z812 = C1472WB.f16785a;
            Object obj2 = m29325L;
            if (m29349f || m29325L == z812) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j);
                c6548fC3.m29358j0(calendar);
                obj2 = calendar;
            }
            Calendar calendar2 = (Calendar) obj2;
            int i12 = calendar2.get(1);
            int i13 = calendar2.get(2);
            int i14 = calendar2.get(5);
            int i15 = calendar2.get(11);
            int i16 = calendar2.get(12);
            int yearOf = l != null ? yearOf(l.longValue()) : i12 - 100;
            int yearOf2 = l2 != null ? yearOf(l2.longValue()) : i12 + 100;
            boolean m29349f2 = c6548fC3.m29349f(Integer.valueOf(yearOf)) | c6548fC3.m29349f(Integer.valueOf(yearOf2));
            Object m29325L2 = c6548fC3.m29325L();
            if (m29349f2 || m29325L2 == z812) {
                m29325L2 = AbstractC8207tz.m34825u1(new C8754Bx0(Math.min(yearOf, yearOf2), Math.max(yearOf, yearOf2), 1));
                c6548fC3.m29358j0(m29325L2);
            }
            List list5 = (List) m29325L2;
            boolean m29349f3 = c6548fC3.m29349f(list5);
            Object m29325L3 = c6548fC3.m29325L();
            Object obj3 = m29325L3;
            if (m29349f3 || m29325L3 == z812) {
                List list6 = list5;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list6, 10));
                Iterator it = list6.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                }
                c6548fC3.m29358j0(arrayList);
                obj3 = arrayList;
            }
            List list7 = (List) obj3;
            Object m29325L4 = c6548fC3.m29325L();
            if (m29325L4 == z812) {
                String[] shortMonths = DateFormatSymbols.getInstance(Locale.getDefault()).getShortMonths();
                AbstractC10379bz0.m10864p(shortMonths, "symbols.shortMonths");
                if (12 >= shortMonths.length) {
                    m29325L4 = AbstractC7626li.m32278P0(shortMonths);
                    list = list7;
                } else {
                    ArrayList arrayList2 = new ArrayList(12);
                    int length = shortMonths.length;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        if (i17 >= length) {
                            list = list7;
                            break;
                        }
                        int i19 = i17;
                        arrayList2.add(shortMonths[i19]);
                        int i20 = i18 + 1;
                        list = list7;
                        if (i20 == 12) {
                            break;
                        }
                        i18 = i20;
                        i17 = i19 + 1;
                        list7 = list;
                    }
                    m29325L4 = arrayList2;
                }
                c6548fC3.m29358j0(m29325L4);
            } else {
                list = list7;
            }
            List list8 = (List) m29325L4;
            boolean m29349f4 = c6548fC3.m29349f(Integer.valueOf(i12)) | c6548fC3.m29349f(Integer.valueOf(i13));
            Object m29325L5 = c6548fC3.m29325L();
            if (m29349f4 || m29325L5 == z812) {
                m29325L5 = Integer.valueOf(daysInMonth(i12, i13));
                c6548fC3.m29358j0(m29325L5);
            }
            int intValue = ((Number) m29325L5).intValue();
            boolean m29349f5 = c6548fC3.m29349f(Integer.valueOf(intValue));
            Object m29325L6 = c6548fC3.m29325L();
            if (m29349f5 || m29325L6 == z812) {
                C8754Bx0 c8754Bx0 = new C8754Bx0(1, intValue, 1);
                list2 = list8;
                i2 = intValue;
                ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(c8754Bx0, 10));
                C8700Ax0 it2 = c8754Bx0.iterator();
                while (it2.f700c) {
                    arrayList3.add(String.valueOf(it2.nextInt()));
                }
                c6548fC3.m29358j0(arrayList3);
                obj = arrayList3;
            } else {
                list2 = list8;
                i2 = intValue;
                obj = m29325L6;
            }
            List list9 = (List) obj;
            Object m29325L7 = c6548fC3.m29325L();
            if (m29325L7 == z812) {
                list3 = list9;
                C8754Bx0 c8754Bx02 = new C8754Bx0(0, 23, 1);
                ArrayList arrayList4 = new ArrayList(AbstractC8272uz.m35021t0(c8754Bx02, 10));
                C8700Ax0 it3 = c8754Bx02.iterator();
                while (it3.f700c) {
                    arrayList4.add(AbstractC13814x12.m35604P0(2, String.valueOf(it3.nextInt())));
                }
                c6548fC3.m29358j0(arrayList4);
                m29325L7 = arrayList4;
            } else {
                list3 = list9;
            }
            List list10 = (List) m29325L7;
            Object m29325L8 = c6548fC3.m29325L();
            if (m29325L8 == z812) {
                list4 = list10;
                C8754Bx0 c8754Bx03 = new C8754Bx0(0, 59, 1);
                ArrayList arrayList5 = new ArrayList(AbstractC8272uz.m35021t0(c8754Bx03, 10));
                C8700Ax0 it4 = c8754Bx03.iterator();
                while (it4.f700c) {
                    arrayList5.add(AbstractC13814x12.m35604P0(2, String.valueOf(it4.nextInt())));
                }
                c6548fC3.m29358j0(arrayList5);
                m29325L8 = arrayList5;
            } else {
                list4 = list10;
            }
            List list11 = (List) m29325L8;
            long m36408b = C8604zz.m36408b(0.12f, j2);
            D02 d02 = AbstractC0868Mz.f9806a;
            long j3 = ((C0737Kz) c6548fC3.m29357j(d02)).f8343q;
            long j4 = ((C0737Kz) c6548fC3.m29357j(d02)).f8345s;
            int indexOf = list5.indexOf(Integer.valueOf(i12));
            int i21 = indexOf < 0 ? 0 : indexOf;
            long j5 = j4;
            int m29587r = C10987fk0.m29587r(i14 - 1, 0, i2 - 1);
            C0648Jh m4472g = AbstractC0785Lh.m4472g(4);
            C0184Cn c0184Cn = C14046yV0.f61201l;
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            long j6 = j3;
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(m4472g, c0184Cn, c6548fC3, 54);
            int hashCode = Long.hashCode(c6548fC3.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, m9425d);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC3.m29344c0();
            if (c6548fC3.f44762S) {
                c6548fC3.m29359k(c1081qc);
            } else {
                c6548fC3.m29364m0();
            }
            C90.m1074Z(c6548fC3, m30281a, C1276TB.f14537f);
            C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC3, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
            c6548fC3.m29338Z(-301899815);
            C12067mK1 c12067mK1 = C12067mK1.f52348a;
            if (z) {
                InterfaceC11202h11 mo690a = c12067mK1.mo690a(c10713e11, 1.2f);
                z81 = z812;
                Object[] objArr = {Integer.valueOf(i13), function1, Integer.valueOf(i12), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16)};
                int i22 = 0;
                boolean z3 = false;
                for (int i23 = 6; i22 < i23; i23 = 6) {
                    z3 |= c6548fC3.m29349f(objArr[i22]);
                    i22++;
                }
                Object m29325L9 = c6548fC3.m29325L();
                if (z3 || m29325L9 == z81) {
                    dateTimePickerElementKt$WheelPicker$1$1$1 = new DateTimePickerElementKt$WheelPicker$1$1$1(i13, function1, i12, i14, i15, i16);
                    i3 = i12;
                    i7 = i14;
                    i8 = i15;
                    i9 = i16;
                    i10 = i13;
                    c6548fC3.m29358j0(dateTimePickerElementKt$WheelPicker$1$1$1);
                } else {
                    dateTimePickerElementKt$WheelPicker$1$1$1 = m29325L9;
                    i10 = i13;
                    i3 = i12;
                    i7 = i14;
                    i8 = i15;
                    i9 = i16;
                }
                int i24 = i10;
                WheelColumnKt.m36603WheelColumnVED5Zb4(list2, i24, (Function1) dateTimePickerElementKt$WheelPicker$1$1$1, mo690a, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, j5, j6, null, null, m36408b, null, null, 0L, c6548fC3, 8, 0, 30320);
                InterfaceC11202h11 mo690a2 = c12067mK1.mo690a(c10713e11, 0.8f);
                Object[] objArr2 = {Integer.valueOf(i7), function1, Integer.valueOf(i3), Integer.valueOf(i24), Integer.valueOf(i8), Integer.valueOf(i9)};
                boolean z4 = false;
                for (int i25 = 0; i25 < 6; i25++) {
                    z4 |= c6548fC3.m29349f(objArr2[i25]);
                }
                Object m29325L10 = c6548fC3.m29325L();
                if (z4 || m29325L10 == z81) {
                    int i26 = i7;
                    int i27 = i8;
                    int i28 = i9;
                    DateTimePickerElementKt$WheelPicker$1$2$1 dateTimePickerElementKt$WheelPicker$1$2$1 = new DateTimePickerElementKt$WheelPicker$1$2$1(i26, function1, i3, i24, i27, i28);
                    i4 = i26;
                    i13 = i24;
                    i5 = i27;
                    i6 = i28;
                    c6548fC3.m29358j0(dateTimePickerElementKt$WheelPicker$1$2$1);
                    m29325L10 = dateTimePickerElementKt$WheelPicker$1$2$1;
                } else {
                    i6 = i9;
                    i5 = i8;
                    i4 = i7;
                    i13 = i24;
                }
                WheelColumnKt.m36603WheelColumnVED5Zb4(list3, m29587r, (Function1) m29325L10, mo690a2, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, j5, j6, null, null, m36408b, null, null, 0L, c6548fC3, 8, 0, 30320);
                WheelColumnKt.m36603WheelColumnVED5Zb4(list, i21, new DateTimePickerElementKt$WheelPicker$1$3(list5, i3, function1, i13, i4, i5, i6), c12067mK1.mo690a(c10713e11, 1.1f), false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, j5, j6, null, null, m36408b, null, null, 0L, c6548fC3, 8, 0, 30320);
                j5 = j5;
                j6 = j6;
                c6548fC = c6548fC3;
            } else {
                i3 = i12;
                i4 = i14;
                z81 = z812;
                i5 = i15;
                i6 = i16;
                c6548fC = c6548fC3;
            }
            boolean z5 = false;
            c6548fC.m29367p(false);
            if (z2) {
                InterfaceC11202h11 mo690a3 = c12067mK1.mo690a(c10713e11, 0.8f);
                Object[] objArr3 = {Integer.valueOf(i5), function1, Integer.valueOf(i3), Integer.valueOf(i13), Integer.valueOf(i4), Integer.valueOf(i6)};
                boolean z6 = false;
                for (int i29 = 0; i29 < 6; i29++) {
                    z6 |= c6548fC.m29349f(objArr3[i29]);
                }
                Object m29325L11 = c6548fC.m29325L();
                if (z6 || m29325L11 == z81) {
                    DateTimePickerElementKt$WheelPicker$1$4$1 dateTimePickerElementKt$WheelPicker$1$4$1 = new DateTimePickerElementKt$WheelPicker$1$4$1(i5, function1, i3, i13, i4, i6);
                    c6548fC.m29358j0(dateTimePickerElementKt$WheelPicker$1$4$1);
                    m29325L11 = dateTimePickerElementKt$WheelPicker$1$4$1;
                }
                long j7 = j5;
                long j8 = j6;
                WheelColumnKt.m36603WheelColumnVED5Zb4(list4, i5, (Function1) m29325L11, mo690a3, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, j7, j8, null, null, m36408b, null, null, 0L, c6548fC, 8, 0, 30320);
                InterfaceC11202h11 mo690a4 = c12067mK1.mo690a(c10713e11, 0.8f);
                Object[] objArr4 = {Integer.valueOf(i6), function1, Integer.valueOf(i3), Integer.valueOf(i13), Integer.valueOf(i4), Integer.valueOf(i5)};
                for (int i30 = 0; i30 < 6; i30++) {
                    z5 |= c6548fC.m29349f(objArr4[i30]);
                }
                Object m29325L12 = c6548fC.m29325L();
                if (z5 || m29325L12 == z81) {
                    DateTimePickerElementKt$WheelPicker$1$5$1 dateTimePickerElementKt$WheelPicker$1$5$1 = new DateTimePickerElementKt$WheelPicker$1$5$1(i6, function1, i3, i13, i4, i5);
                    c6548fC.m29358j0(dateTimePickerElementKt$WheelPicker$1$5$1);
                    m29325L12 = dateTimePickerElementKt$WheelPicker$1$5$1;
                }
                WheelColumnKt.m36603WheelColumnVED5Zb4(list11, i6, (Function1) m29325L12, mo690a4, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, j7, j8, null, null, m36408b, null, null, 0L, c6548fC, 8, 0, 30320);
            }
            c6548fC.m29367p(true);
            c6548fC2 = c6548fC;
        }
        ND1 m29369r = c6548fC2.m29369r();
        if (m29369r == null) {
            return;
        }
        m29369r.f9985d = new DateTimePickerElementKt$WheelPicker$2(j, z, z2, l, l2, j2, function1, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long buildMs(int i, int i2, int i3, int i4, int i5) {
        int m29587r = C10987fk0.m29587r(i3, 1, daysInMonth(i, i2));
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, m29587r);
        calendar.set(11, i4);
        calendar.set(12, i5);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long clampMs(long j, Long l, Long l2) {
        if (l != null && j < l.longValue()) {
            j = l.longValue();
        }
        return (l2 == null || j <= l2.longValue()) ? j : l2.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long combineDateAndTime(long j, long j2) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        calendar2.set(1, calendar.get(1));
        calendar2.set(2, calendar.get(2));
        calendar2.set(5, calendar.get(5));
        return calendar2.getTimeInMillis();
    }

    private static final InterfaceC11202h11 consumePointerInput(InterfaceC11202h11 interfaceC11202h11) {
        return S32.m6632a(interfaceC11202h11, Ti2.f14964a, new PointerInputEventHandler() { // from class: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$consumePointerInput$1
            @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
            public final Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
                Object m8799r0 = ((Z32) interfaceC9981Yp1).m8799r0(new DateTimePickerElementKt$consumePointerInput$1$invoke$2(null), interfaceC8489yF);
                return m8799r0 == EnumC1281TG.f14601a ? m8799r0 : Ti2.f14964a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int daysInMonth(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, i);
        calendar.set(2, i2);
        calendar.set(5, 1);
        return calendar.getActualMaximum(5);
    }

    private static final String formatDate(long j) {
        String format = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(new Date(j));
        AbstractC10379bz0.m10864p(format, "SimpleDateFormat(\"MMM d,…fault()).format(Date(ms))");
        return format;
    }

    private static final String formatTime(long j) {
        String format = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date(j));
        AbstractC10379bz0.m10864p(format, "SimpleDateFormat(\"h:mm a…fault()).format(Date(ms))");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC11588jP1 rangeSelectableDates(final Long l, final Long l2) {
        return (l == null && l2 == null) ? C1546XK.f17604d : new InterfaceC11588jP1() { // from class: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$rangeSelectableDates$1
            @Override // p000.InterfaceC11588jP1
            public boolean isSelectableDate(long utcTimeMillis) {
                long startOfDayUtc;
                long startOfDayUtc2;
                Long l3 = l;
                if (l3 != null) {
                    startOfDayUtc2 = DateTimePickerElementKt.startOfDayUtc(l3.longValue());
                    if (utcTimeMillis < startOfDayUtc2) {
                        return false;
                    }
                }
                Long l4 = l2;
                if (l4 == null) {
                    return true;
                }
                startOfDayUtc = DateTimePickerElementKt.startOfDayUtc(l4.longValue());
                return utcTimeMillis <= startOfDayUtc;
            }

            @Override // p000.InterfaceC11588jP1
            public boolean isSelectableYear(int year) {
                Long l3 = l;
                int yearOf = l3 != null ? DateTimePickerElementKt.yearOf(l3.longValue()) : Integer.MIN_VALUE;
                Long l4 = l2;
                return yearOf <= year && year <= (l4 != null ? DateTimePickerElementKt.yearOf(l4.longValue()) : Integer.MAX_VALUE);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long replaceTime(long j, int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long startOfDayUtc(long j) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    /* renamed from: withTint-4WTKRHQ, reason: not valid java name */
    private static final C0737Kz m36570withTint4WTKRHQ(C0737Kz c0737Kz, long j) {
        return new C0737Kz(j, c0737Kz.f8328b, C8604zz.m36408b(0.12f, j), j, c0737Kz.f8331e, c0737Kz.f8332f, c0737Kz.f8333g, c0737Kz.f8334h, c0737Kz.f8335i, j, c0737Kz.f8337k, C8604zz.m36408b(0.12f, j), j, c0737Kz.f8340n, c0737Kz.f8341o, c0737Kz.f8342p, c0737Kz.f8343q, c0737Kz.f8344r, c0737Kz.f8345s, c0737Kz.f8346t, c0737Kz.f8347u, c0737Kz.f8348v, c0737Kz.f8349w, c0737Kz.f8350x, c0737Kz.f8351y, c0737Kz.f8352z, c0737Kz.f8310A, c0737Kz.f8311B, c0737Kz.f8312C, c0737Kz.f8313D, c0737Kz.f8314E, c0737Kz.f8315F, c0737Kz.f8316G, c0737Kz.f8317H, c0737Kz.f8318I, c0737Kz.f8319J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int yearOf(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(1);
    }
}
