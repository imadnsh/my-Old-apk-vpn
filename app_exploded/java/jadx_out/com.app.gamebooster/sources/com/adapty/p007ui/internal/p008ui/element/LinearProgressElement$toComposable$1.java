package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.attributes.HorizontalAlign;
import com.adapty.p007ui.internal.p008ui.attributes.VerticalAlign;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.nntp.NNTPReply;
import p000.AbstractC1191Rq;
import p000.AbstractC1977bq;
import p000.AbstractC6490eM;
import p000.AbstractC9028Gz0;
import p000.C6548fC;
import p000.C8604zz;
import p000.C90;
import p000.C9217Kl1;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12023m31;
import p000.InterfaceC1537XB;
import p000.InterfaceC2003cF;
import p000.InterfaceC7495jq;
import p000.InterfaceC7869p7;
import p000.InterfaceC9040He0;
import p000.InterfaceC9928Xq0;
import p000.SJ1;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class LinearProgressElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ LinearProgressElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.LinearProgressElement$toComposable$1$2 */
    public static final class C22882 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ InterfaceC10548d02 $animatedValue$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ AbstractC1191Rq $fillBrush;
        final /* synthetic */ C8604zz $fillColor;
        final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> $fillImage;
        final /* synthetic */ InterfaceC7869p7 $imageAlignment;
        final /* synthetic */ InterfaceC2003cF $imageContentScale;
        final /* synthetic */ boolean $isSystemInDarkTheme;
        final /* synthetic */ SJ1 $shape;
        final /* synthetic */ LinearProgressElement this$0;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.element.LinearProgressElement$toComposable$1$2$WhenMappings */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[HorizontalAlign.values().length];
                try {
                    iArr[HorizontalAlign.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HorizontalAlign.END.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HorizontalAlign.LEFT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[HorizontalAlign.RIGHT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[HorizontalAlign.CENTER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[VerticalAlign.values().length];
                try {
                    iArr2[VerticalAlign.TOP.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[VerticalAlign.CENTER.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[VerticalAlign.BOTTOM.ordinal()] = 3;
                } catch (NoSuchFieldError unused8) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22882(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, boolean z, LinearProgressElement linearProgressElement, Context context, InterfaceC10548d02 interfaceC10548d02, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, AbstractC1191Rq abstractC1191Rq, C8604zz c8604zz, SJ1 sj1) {
            super(3);
            this.$fillImage = composite;
            this.$isSystemInDarkTheme = z;
            this.this$0 = linearProgressElement;
            this.$context = context;
            this.$animatedValue$delegate = interfaceC10548d02;
            this.$imageAlignment = interfaceC7869p7;
            this.$imageContentScale = interfaceC2003cF;
            this.$fillBrush = abstractC1191Rq;
            this.$fillColor = c8604zz;
            this.$shape = sj1;
        }

        private static final void invoke$assetContent(InterfaceC9928Xq0 interfaceC9928Xq0, InterfaceC7869p7 interfaceC7869p7, InterfaceC2003cF interfaceC2003cF, AbstractC1191Rq abstractC1191Rq, C8604zz c8604zz, InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(1988973817);
            if (interfaceC9928Xq0 != null) {
                c6548fC.m29338Z(-1399048093);
                C90.m1083e(interfaceC9928Xq0, AbstractC1783b.f20567c, interfaceC7869p7, interfaceC2003cF, null, c6548fC, NNTPReply.POSTING_NOT_ALLOWED, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE);
                c6548fC.m29367p(false);
            } else if (abstractC1191Rq != null) {
                c6548fC.m29338Z(-1399047757);
                AbstractC1977bq.m10732a(AbstractC9028Gz0.m2900y(AbstractC1783b.f20567c, abstractC1191Rq, null, 6), c6548fC, 0);
                c6548fC.m29367p(false);
            } else if (c8604zz != null) {
                c6548fC.m29338Z(-1399047647);
                AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC1783b.f20567c, c8604zz.f62156a, AbstractC6490eM.f44028d), c6548fC, 0);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29338Z(-1399047561);
                c6548fC.m29367p(false);
            }
            c6548fC.m29367p(false);
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        /* JADX WARN: Code restructure failed: missing block: B:113:0x03b1, code lost:
        
            if (p000.AbstractC10379bz0.m10859k(r1.m29325L(), java.lang.Integer.valueOf(r10)) == false) goto L131;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x02b3, code lost:
        
            if (p000.AbstractC10379bz0.m10859k(r1.m29325L(), java.lang.Integer.valueOf(r7)) == false) goto L98;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void invoke(p000.InterfaceC7495jq r23, p000.InterfaceC1537XB r24, int r25) {
            /*
                Method dump skipped, instructions count: 1067
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.LinearProgressElement$toComposable$1.C22882.invoke(jq, XB, int):void");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearProgressElement$toComposable$1(LinearProgressElement linearProgressElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = linearProgressElement;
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final float invoke$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).floatValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r29, int r30) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.LinearProgressElement$toComposable$1.invoke(XB, int):void");
    }
}
