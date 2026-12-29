package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C6548fC;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ElementBaseKt$withActiveAnimations$2 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ BaseProps $baseProps;
    final /* synthetic */ Function2 $content;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.ElementBaseKt$withActiveAnimations$2$1 */
    public static final class C22831 extends EI0 implements Function2 {
        final /* synthetic */ int $$dirty;
        final /* synthetic */ Function2 $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22831(Function2 function2, int i) {
            super(2);
            this.$content = function2;
            this.$$dirty = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
            if ((i & 11) == 2) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            this.$content.invoke(interfaceC1537XB, Integer.valueOf((this.$$dirty >> 6) & 14));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementBaseKt$withActiveAnimations$2(BaseProps baseProps, Function2 function2, int i) {
        super(2);
        this.$baseProps = baseProps;
        this.$content = function2;
        this.$$dirty = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r7, int r8) {
        /*
            r6 = this;
            r8 = r8 & 11
            r0 = 2
            if (r8 != r0) goto L13
            r8 = r7
            fC r8 = (p000.C6548fC) r8
            boolean r0 = r8.m29314A()
            if (r0 != 0) goto Lf
            goto L13
        Lf:
            r8.m29330R()
            return
        L13:
            com.adapty.ui.internal.ui.element.BaseProps r8 = r6.$baseProps
            com.adapty.ui.internal.utils.OneWayBinding r8 = r8.getUiEnabled$adapty_ui_release()
            dv1 r0 = com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt.getLocalUiEnabled()
            fC r7 = (p000.C6548fC) r7
            java.lang.Object r0 = r7.m29357j(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = -766312602(0xffffffffd252ff66, float:-2.26557002E11)
            r7.m29338Z(r1)
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L4c
            com.adapty.ui.internal.script.StateAccessor r3 = com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt.resolveState(r7, r2)
            r4 = 64
            java.lang.Object r8 = com.adapty.p007ui.internal.script.StateHandlerKt.get(r3, r8, r7, r4)
            boolean r3 = r8 instanceof java.lang.Boolean
            if (r3 == 0) goto L44
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            goto L45
        L44:
            r8 = 0
        L45:
            if (r8 == 0) goto L4c
            boolean r8 = r8.booleanValue()
            goto L4d
        L4c:
            r8 = r1
        L4d:
            r7.m29367p(r2)
            r3 = -766312437(0xffffffffd253000b, float:-2.26559705E11)
            r7.m29338Z(r3)
            com.adapty.ui.internal.ui.element.BaseProps r3 = r6.$baseProps
            boolean r3 = com.adapty.p007ui.internal.p008ui.element.ElementBaseKt.hasOpacityAnimation(r3)
            if (r3 == 0) goto L91
            com.adapty.ui.internal.ui.element.BaseProps r3 = r6.$baseProps
            r4 = 8
            com.adapty.ui.internal.ui.element.OpacityProvider r3 = com.adapty.p007ui.internal.p008ui.PropProvidersKt.rememberOpacityProvider(r3, r7, r4)
            d02 r3 = r3.getAlpha()
            boolean r4 = r7.m29349f(r3)
            java.lang.Object r5 = r7.m29325L()
            if (r4 != 0) goto L78
            Z81 r4 = p000.C1472WB.f16785a
            if (r5 != r4) goto L84
        L78:
            com.adapty.ui.internal.ui.element.ElementBaseKt$withActiveAnimations$2$visible$1$1 r4 = new com.adapty.ui.internal.ui.element.ElementBaseKt$withActiveAnimations$2$visible$1$1
            r4.<init>(r3)
            rR r5 = p000.AbstractC11621je0.m31691t(r4)
            r7.m29358j0(r5)
        L84:
            d02 r5 = (p000.InterfaceC10548d02) r5
            java.lang.Object r3 = r5.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            goto L9f
        L91:
            com.adapty.ui.internal.ui.element.BaseProps r3 = r6.$baseProps
            float r3 = r3.getOpacity$adapty_ui_release()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L9e
            r3 = r1
            goto L9f
        L9e:
            r3 = r2
        L9f:
            r7.m29367p(r2)
            if (r0 == 0) goto La9
            if (r8 == 0) goto La9
            if (r3 == 0) goto La9
            goto Laa
        La9:
            r1 = r2
        Laa:
            if (r1 == r0) goto Ld7
            r8 = -766312093(0xffffffffd2530163, float:-2.26565341E11)
            r7.m29338Z(r8)
            dv1 r8 = com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt.getLocalUiEnabled()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            fv1 r8 = r8.mo1432a(r0)
            com.adapty.ui.internal.ui.element.ElementBaseKt$withActiveAnimations$2$1 r0 = new com.adapty.ui.internal.ui.element.ElementBaseKt$withActiveAnimations$2$1
            kotlin.jvm.functions.Function2 r1 = r6.$content
            int r3 = r6.$$dirty
            r0.<init>(r1, r3)
            r1 = 1361366958(0x5124cfae, float:4.4241183E10)
            wB r0 = p000.FB1.m2147S(r7, r1, r0)
            r1 = 56
            p000.AbstractC9028Gz0.m2871b(r8, r0, r7, r1)
            r7.m29367p(r2)
            return
        Ld7:
            r8 = -766311906(0xffffffffd253021e, float:-2.26568405E11)
            r7.m29338Z(r8)
            kotlin.jvm.functions.Function2 r8 = r6.$content
            int r0 = r6.$$dirty
            int r0 = r0 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r7, r0)
            r7.m29367p(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ElementBaseKt$withActiveAnimations$2.invoke(XB, int):void");
    }
}
