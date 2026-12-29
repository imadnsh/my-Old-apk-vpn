package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.element.TimerElement;
import com.adapty.p007ui.internal.store.TimerSetCommand;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC11621je0;
import p000.AbstractC8207tz;
import p000.AbstractC9028Gz0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.C9325Ml1;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC13254te0;
import p000.InterfaceC13982y31;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TimerElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ TimerElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TimerElement$toComposable$1$2 */
    public static final class C23062 extends EI0 implements Function2 {
        final /* synthetic */ StringWrapper $displayText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23062(StringWrapper stringWrapper) {
            super(2);
            this.$displayText = stringWrapper;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        }

        public final StringWrapper invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(1758521331);
            StringWrapper stringWrapper = this.$displayText;
            c6548fC.m29367p(false);
            return stringWrapper;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerElement$toComposable$1(TimerElement timerElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = timerElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$1(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long invoke$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).longValue();
    }

    private static final long invoke$lambda$5(InterfaceC13982y31 interfaceC13982y31) {
        return ((C9325Ml1) interfaceC13982y31).m4778h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$6(InterfaceC13982y31 interfaceC13982y31, long j) {
        ((C9325Ml1) interfaceC13982y31).m4779i(j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        Object injectTimerTag;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        Map map = (Map) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalTexts());
        TimerSetCommand timerSetCommand = (TimerSetCommand) ((Map) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalTimerCommands())).get(this.this$0.getId());
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        Object format = this.this$0.getFormat();
        TimerElement timerElement = this.this$0;
        boolean m29349f = c6548fC2.m29349f(format) | c6548fC2.m29349f(map);
        Object m29325L = c6548fC2.m29325L();
        Object obj = C1472WB.f16785a;
        if (m29349f || m29325L == obj) {
            m29325L = AbstractC11621je0.m31691t(new TimerElement$toComposable$1$updatesPerSecond$2$1(timerElement, map));
            c6548fC2.m29358j0(m29325L);
        }
        InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L;
        boolean m29349f2 = c6548fC2.m29349f(Integer.valueOf(invoke$lambda$1(interfaceC10548d02)));
        Object m29325L2 = c6548fC2.m29325L();
        if (m29349f2 || m29325L2 == obj) {
            m29325L2 = AbstractC11621je0.m31691t(new TimerElement$toComposable$1$tickIntervalMs$2$1(interfaceC10548d02));
            c6548fC2.m29358j0(m29325L2);
        }
        InterfaceC10548d02 interfaceC10548d022 = (InterfaceC10548d02) m29325L2;
        Object[] objArr = {timerSetCommand != null ? Long.valueOf(timerSetCommand.getEndAtSeconds()) : null};
        boolean m29349f3 = c6548fC2.m29349f(timerSetCommand);
        Object m29325L3 = c6548fC2.m29325L();
        if (m29349f3 || m29325L3 == obj) {
            m29325L3 = new TimerElement$toComposable$1$timerMillis$2$1(timerSetCommand);
            c6548fC2.m29358j0(m29325L3);
        }
        InterfaceC13982y31 interfaceC13982y31 = (InterfaceC13982y31) C90.m1072X(objArr, null, (InterfaceC13254te0) m29325L3, c6548fC2, 8, 6);
        Long valueOf = timerSetCommand != null ? Long.valueOf(timerSetCommand.getEndAtSeconds()) : null;
        Long valueOf2 = Long.valueOf(invoke$lambda$3(interfaceC10548d022));
        Function1 function1 = this.$dispatch;
        TimerElement timerElement2 = this.this$0;
        Object[] objArr2 = {timerSetCommand, interfaceC13982y31, interfaceC10548d022, function1, timerElement2, navigationEntry};
        boolean z = false;
        for (int i2 = 0; i2 < 6; i2++) {
            z |= c6548fC2.m29349f(objArr2[i2]);
        }
        Object m29325L4 = c6548fC2.m29325L();
        if (z || m29325L4 == obj) {
            Object timerElement$toComposable$1$1$1 = new TimerElement$toComposable$1$1$1(timerSetCommand, function1, timerElement2, navigationEntry, interfaceC13982y31, interfaceC10548d022, null);
            interfaceC13982y31 = interfaceC13982y31;
            c6548fC2.m29358j0(timerElement$toComposable$1$1$1);
            m29325L4 = timerElement$toComposable$1$1$1;
        }
        AbstractC9028Gz0.m2884i(valueOf, valueOf2, (Function2) m29325L4, c6548fC2);
        long invoke$lambda$5 = invoke$lambda$5(interfaceC13982y31) / 1000;
        Iterator<TimerElement.FormatItem> it = this.this$0.getFormat().getFormatItemsDesc().iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (it.next().getFromSeconds() <= invoke$lambda$5) {
                break;
            } else {
                i3++;
            }
        }
        Integer valueOf3 = i3 != -1 ? Integer.valueOf(i3) : null;
        TimerElement.FormatItem formatItem = (TimerElement.FormatItem) AbstractC8207tz.m34798T0(valueOf3 != null ? valueOf3.intValue() : Uv2.m7475H(this.this$0.getFormat().getFormatItemsDesc()), this.this$0.getFormat().getFormatItemsDesc());
        if (formatItem == null) {
            return;
        }
        injectTimerTag = TimerElementKt.injectTimerTag(formatItem.getStringId(), invoke$lambda$5(interfaceC13982y31) / 1000.0d);
        StringWrapper stringWrapper = (StringWrapper) CompositionLocalUtilsKt.getResolveText(c6548fC2, 0).invoke(injectTimerTag, this.this$0.getAttributes(), c6548fC2, 64);
        if (stringWrapper == null) {
            return;
        }
        TimerElement timerElement3 = this.this$0;
        timerElement3.renderTextInternal(timerElement3.getAttributes(), this.this$0.getTextAlign(), this.this$0.getMaxRows(), this.this$0.getOnOverflowMode(), this.$modifier, this.$dispatch, new C23062(stringWrapper), c6548fC2, 8, 0);
    }
}
