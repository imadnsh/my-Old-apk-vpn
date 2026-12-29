package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.OverflowResult;
import com.adapty.p007ui.internal.p008ui.ScaleDownToFitTextAutoSize;
import com.adapty.p007ui.internal.p008ui.element.TextFieldElement;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.text.StringWrapperKt;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC13814x12;
import p000.B82;
import p000.C0056Aq;
import p000.C10428cG1;
import p000.C1181Rh;
import p000.C6548fC;
import p000.C8380wd;
import p000.EI0;
import p000.EnumC1281TG;
import p000.F92;
import p000.InterfaceC11202h11;
import p000.InterfaceC1218SG;
import p000.InterfaceC1537XB;
import p000.InterfaceC6427dM;
import p000.InterfaceC8462xq;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.InterfaceC9094Ie0;
import p000.P32;
import p000.Ti2;
import p000.Uv2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class TextFieldElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ TextFieldElement this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$1", m28806f = "TextFieldElement.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$1 */
    public static final class C23001 extends P32 implements Function2 {
        final /* synthetic */ String $currentText;
        final /* synthetic */ V31 $fieldValue$delegate;
        final /* synthetic */ C1181Rh $pendingTexts;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23001(C1181Rh c1181Rh, String str, V31 v31, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$pendingTexts = c1181Rh;
            this.$currentText = str;
            this.$fieldValue$delegate = v31;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23001(this.$pendingTexts, this.$currentText, this.$fieldValue$delegate, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23001) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            if (this.$pendingTexts.contains(this.$currentText)) {
                while (!this.$pendingTexts.isEmpty() && !AbstractC10379bz0.m10859k(this.$pendingTexts.removeFirst(), this.$currentText)) {
                }
            } else if (!AbstractC10379bz0.m10859k(this.$currentText, TextFieldElement$toComposable$1.invoke$lambda$1(this.$fieldValue$delegate).f882a.f59823b)) {
                this.$pendingTexts.clear();
                V31 v31 = this.$fieldValue$delegate;
                String str = this.$currentText;
                int length = str.length();
                TextFieldElement$toComposable$1.invoke$lambda$2(v31, new B82(str, AbstractC10369bv2.m10785g(length, length), 4));
            }
            return Ti2.f14964a;
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$10 */
    public static final class C230110 extends EI0 implements Function1 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ V31 $fieldValue$delegate;
        final /* synthetic */ C1181Rh $pendingTexts;
        final /* synthetic */ NavigationEntry $screen;
        final /* synthetic */ TextFieldElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230110(TextFieldElement textFieldElement, C1181Rh c1181Rh, Function1 function1, NavigationEntry navigationEntry, V31 v31) {
            super(1);
            this.this$0 = textFieldElement;
            this.$pendingTexts = c1181Rh;
            this.$dispatch = function1;
            this.$screen = navigationEntry;
            this.$fieldValue$delegate = v31;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((B82) obj);
            return Ti2.f14964a;
        }

        public final void invoke(B82 b82) {
            String str;
            C10428cG1 regex;
            int intValue;
            AbstractC10379bz0.m10865q(b82, "newValue");
            C8380wd c8380wd = b82.f882a;
            TextFieldElement.InputConstraints inputConstraints = this.this$0.getInputConstraints();
            if (inputConstraints != null) {
                str = c8380wd.f59823b;
                Integer maxLength = inputConstraints.getMaxLength();
                if (maxLength != null && str.length() > (intValue = maxLength.intValue())) {
                    str = AbstractC13814x12.m35625k1(intValue, str);
                }
                if (str.length() > 0 && (regex = inputConstraints.getRegex()) != null && !regex.m11017c(str)) {
                    return;
                }
            } else {
                str = c8380wd.f59823b;
            }
            boolean m10859k = AbstractC10379bz0.m10859k(str, TextFieldElement$toComposable$1.invoke$lambda$1(this.$fieldValue$delegate).f882a.f59823b);
            V31 v31 = this.$fieldValue$delegate;
            if (!AbstractC10379bz0.m10859k(str, c8380wd.f59823b)) {
                int length = str.length();
                b82 = new B82(str, AbstractC10369bv2.m10785g(length, length), 4);
            }
            TextFieldElement$toComposable$1.invoke$lambda$2(v31, b82);
            if (m10859k) {
                return;
            }
            this.$pendingTexts.addLast(str);
            while (true) {
                C1181Rh c1181Rh = this.$pendingTexts;
                if (c1181Rh.f13290c <= 32) {
                    this.$dispatch.invoke(new Message.ValueChanged(this.this$0.getValue(), str, this.$screen));
                    return;
                }
                c1181Rh.removeFirst();
            }
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$11 */
    public static final class C230211 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ V31 $fieldValue$delegate;
        final /* synthetic */ ScaleDownToFitTextAutoSize $phAutoSize;
        final /* synthetic */ V31 $phOverflowAtMinState;
        final /* synthetic */ F92 $placeholderTextStyle;
        final /* synthetic */ InterfaceC9094Ie0 $resolveTextFn;
        final /* synthetic */ int $resolvedMaxLines;
        final /* synthetic */ TextFieldElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230211(TextFieldElement textFieldElement, F92 f92, InterfaceC9094Ie0 interfaceC9094Ie0, V31 v31, ScaleDownToFitTextAutoSize scaleDownToFitTextAutoSize, int i, V31 v312) {
            super(3);
            this.this$0 = textFieldElement;
            this.$placeholderTextStyle = f92;
            this.$resolveTextFn = interfaceC9094Ie0;
            this.$phOverflowAtMinState = v31;
            this.$phAutoSize = scaleDownToFitTextAutoSize;
            this.$resolvedMaxLines = i;
            this.$fieldValue$delegate = v312;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((Function2) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(Function2 function2, InterfaceC1537XB interfaceC1537XB, int i) {
            int i2;
            String str;
            ScaleDownToFitTextAutoSize scaleDownToFitTextAutoSize;
            AbstractC10379bz0.m10865q(function2, "innerTextField");
            if ((i & 14) == 0) {
                i2 = i | (((C6548fC) interfaceC1537XB).m29353h(function2) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 91) == 18) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29338Z(-1492963379);
            if (TextFieldElement$toComposable$1.invoke$lambda$1(this.$fieldValue$delegate).f882a.f59823b.length() == 0 && this.this$0.getPlaceholder() != null && this.$placeholderTextStyle != null) {
                StringWrapper stringWrapper = (StringWrapper) this.$resolveTextFn.invoke(this.this$0.getPlaceholder().getStringId(), this.this$0.getPlaceholder().getAttributes(), c6548fC2, 64);
                if (stringWrapper == null || (str = StringWrapperKt.toPlainString(stringWrapper)) == null) {
                    str = "";
                }
                String str2 = str;
                if (str2.length() > 0) {
                    OverflowResult overflowResult = (OverflowResult) this.$phOverflowAtMinState.getValue();
                    Uv2.m7496c(str2, null, (overflowResult == null || (scaleDownToFitTextAutoSize = this.$phAutoSize) == null) ? this.$placeholderTextStyle : F92.m2119a(this.$placeholderTextStyle, 0L, scaleDownToFitTextAutoSize.getMinFontSize(), null, null, 0L, null, 0L, null, null, 16777213), null, 2, false, this.$resolvedMaxLines, 0, overflowResult != null ? null : this.$phAutoSize, c6548fC2, 1073766400, FTPReply.TRANSFER_ABORTED);
                }
            }
            c6548fC2.m29367p(false);
            function2.invoke(c6548fC2, Integer.valueOf(i2 & 14));
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$4", m28806f = "TextFieldElement.kt", m28807l = {303}, m28808m = "invokeSuspend")
    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.TextFieldElement$toComposable$1$4 */
    public static final class C23034 extends P32 implements Function2 {
        final /* synthetic */ InterfaceC8462xq $bringIntoViewRequester;
        final /* synthetic */ V31 $isFieldFocused$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23034(V31 v31, InterfaceC8462xq interfaceC8462xq, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$isFieldFocused$delegate = v31;
            this.$bringIntoViewRequester = interfaceC8462xq;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C23034 c23034 = new C23034(this.$isFieldFocused$delegate, this.$bringIntoViewRequester, interfaceC8489yF);
            c23034.L$0 = obj;
            return c23034;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23034) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            try {
            } catch (Throwable th) {
                AbstractC13426uh0.m34972o(th);
            }
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                if (TextFieldElement$toComposable$1.invoke$lambda$17(this.$isFieldFocused$delegate)) {
                    InterfaceC8462xq interfaceC8462xq = this.$bringIntoViewRequester;
                    this.label = 1;
                    if (((C0056Aq) interfaceC8462xq).m322a(null, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
                return Ti2.f14964a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldElement$toComposable$1(TextFieldElement textFieldElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = textFieldElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B82 invoke$lambda$1(V31 v31) {
        return (B82) v31.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$17(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$18(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(V31 v31, B82 b82) {
        v31.setValue(b82);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$6(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$7(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0580, code lost:
    
        if (r13 == null) goto L232;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r55, int r56) {
        /*
            Method dump skipped, instructions count: 1548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.TextFieldElement$toComposable$1.invoke(XB, int):void");
    }
}
