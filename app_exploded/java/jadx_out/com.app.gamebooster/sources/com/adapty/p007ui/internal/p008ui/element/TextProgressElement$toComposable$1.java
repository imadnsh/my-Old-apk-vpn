package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.AnimationKt;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.TextProgressElement;
import com.adapty.p007ui.internal.script.StateAccessor;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.text.ConverterSpec;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.text.TagValueSource;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0677K8;
import p000.AbstractC10949fW0;
import p000.AbstractC1628Yb;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC9028Gz0;
import p000.C10987fk0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C9217Kl1;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12023m31;
import p000.InterfaceC1537XB;
import p000.NW1;
import p000.Ti2;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextProgressElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ TextProgressElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TextProgressElement$toComposable$1$2 */
    public static final class C23052 extends EI0 implements Function2 {
        final /* synthetic */ StringWrapper $displayText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23052(StringWrapper stringWrapper) {
            super(2);
            this.$displayText = stringWrapper;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        }

        public final StringWrapper invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(709945131);
            StringWrapper stringWrapper = this.$displayText;
            c6548fC.m29367p(false);
            return stringWrapper;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextProgressElement$toComposable$1(TextProgressElement textProgressElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = textProgressElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$1(InterfaceC12023m31 interfaceC12023m31) {
        return ((C9217Kl1) interfaceC12023m31).m4181h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(InterfaceC12023m31 interfaceC12023m31, float f) {
        ((C9217Kl1) interfaceC12023m31).m4182i(f);
    }

    private static final float invoke$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).floatValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        StringWrapper stringWrapper;
        ConverterSpec converterSpec;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        int i2 = 0;
        StateAccessor resolveState = CompositionLocalUtilsKt.resolveState(interfaceC1537XB, 0);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        NavigationEntry navigationEntry = (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance());
        Float jsFloat = StateHandlerKt.toJsFloat(StateHandlerKt.get(resolveState, this.this$0.getValue(), c6548fC2, 64));
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float floatValue = jsFloat != null ? jsFloat.floatValue() : 0.0f;
        float max = this.this$0.getMax() - this.this$0.getMin();
        if (max > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = C10987fk0.m29585q((floatValue - this.this$0.getMin()) / max, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        }
        boolean z = this.this$0.getSkipAnimationOnOverflow() && (floatValue < this.this$0.getMin() || floatValue > this.this$0.getMax());
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = new C9217Kl1(floatValue);
            c6548fC2.m29358j0(m29325L);
        }
        InterfaceC12023m31 interfaceC12023m31 = (InterfaceC12023m31) m29325L;
        InterfaceC10548d02 m8641a = AbstractC1628Yb.m8641a(f, z ? new NW1() : AbstractC0677K8.m4002A0(this.this$0.getDurationMillis(), 0, AnimationKt.toEasing(this.this$0.getInterpolator()), 2), "text_progress", c6548fC2, 3136);
        Float valueOf = Float.valueOf(floatValue);
        Float valueOf2 = Float.valueOf(floatValue);
        TextProgressElement textProgressElement = this.this$0;
        Boolean valueOf3 = Boolean.valueOf(z);
        Function1 function1 = this.$dispatch;
        Object[] objArr = {valueOf2, interfaceC12023m31, textProgressElement, valueOf3, function1, navigationEntry};
        TextProgressElement textProgressElement2 = this.this$0;
        boolean z2 = false;
        for (int i3 = 0; i3 < 6; i3++) {
            z2 |= c6548fC2.m29349f(objArr[i3]);
        }
        Object m29325L2 = c6548fC2.m29325L();
        if (z2 || m29325L2 == z81) {
            m29325L2 = new TextProgressElement$toComposable$1$1$1(floatValue, textProgressElement2, z, function1, navigationEntry, interfaceC12023m31, null);
            c6548fC2.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2883h(c6548fC2, valueOf, (Function2) m29325L2);
        List<TextProgressElement.FormatItem> formatItemsDesc = this.this$0.getFormat().getFormatItemsDesc();
        TextProgressElement textProgressElement3 = this.this$0;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(formatItemsDesc, 10));
        for (TextProgressElement.FormatItem formatItem : formatItemsDesc) {
            StringId stringId = formatItem.getStringId();
            if (stringId instanceof StringId.Str) {
                StringId.Str str = (StringId.Str) stringId;
                Map<String, TagValueSource> tagValues$adapty_ui_release = str.getTagValues$adapty_ui_release();
                LinkedHashMap m29450w0 = tagValues$adapty_ui_release != null ? AbstractC10949fW0.m29450w0(tagValues$adapty_ui_release) : new LinkedHashMap();
                Float valueOf4 = Float.valueOf(invoke$lambda$3(m8641a));
                converterSpec = TextProgressElementKt.DEFAULT_PERCENT_CONVERTER;
                m29450w0.put(TextProgressElementKt.PERCENT_TAG, new TagValueSource.Literal(valueOf4, converterSpec));
                stringId = new StringId.Str(str.getSource(), m29450w0);
            }
            arrayList.add(new Pair(Double.valueOf(formatItem.getFromValue()), CompositionLocalUtilsKt.getResolveText(c6548fC2, 0).invoke(stringId, textProgressElement3.getAttributes(), c6548fC2, 64)));
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            if (((Number) ((Pair) arrayList.get(i4)).f51157a).doubleValue() <= invoke$lambda$3(m8641a)) {
                i2 = i4;
                break;
            }
            i4++;
        }
        Pair pair = (Pair) AbstractC8207tz.m34798T0(i2, arrayList);
        if (pair == null || (stringWrapper = (StringWrapper) pair.f51158b) == null) {
            return;
        }
        TextProgressElement textProgressElement4 = this.this$0;
        textProgressElement4.renderTextInternal(textProgressElement4.getAttributes(), this.this$0.getTextAlign(), 1, BaseTextElement.OnOverflowMode.SCALE, this.$modifier, this.$dispatch, new C23052(stringWrapper), c6548fC2, 3464, 0);
    }
}
