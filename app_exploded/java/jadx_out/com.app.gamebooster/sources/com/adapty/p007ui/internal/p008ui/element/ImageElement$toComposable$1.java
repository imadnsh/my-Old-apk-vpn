package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatioKt;
import com.adapty.p007ui.internal.utils.BitmapKt;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0262Dz;
import p000.AbstractC10379bz0;
import p000.AbstractC9028Gz0;
import p000.C0402G9;
import p000.C10713e11;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C7560kq;
import p000.C7945qE;
import p000.C90;
import p000.EI0;
import p000.InterfaceC11202h11;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.InterfaceC2003cF;
import p000.InterfaceC7495jq;
import p000.InterfaceC7869p7;
import p000.InterfaceC9040He0;
import p000.InterfaceC9928Xq0;
import p000.Ti2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ImageElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ ImageElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.ImageElement$toComposable$1$2 */
    public static final class C22862 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ AbstractC0262Dz $colorFilter;
        final /* synthetic */ Context $context;
        final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> $image;
        final /* synthetic */ boolean $isSystemInDarkTheme;
        final /* synthetic */ InterfaceC11202h11 $modifier;
        final /* synthetic */ V31 $naturalSize$delegate;
        final /* synthetic */ ImageElement this$0;

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.ui.internal.ui.element.ImageElement$toComposable$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends EI0 implements InterfaceC13254te0 {
            final /* synthetic */ InterfaceC9928Xq0 $imageBitmap;
            final /* synthetic */ V31 $naturalSize$delegate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InterfaceC9928Xq0 interfaceC9928Xq0, V31 v31) {
                super(0);
                this.$imageBitmap = interfaceC9928Xq0;
                this.$naturalSize$delegate = v31;
            }

            @Override // p000.InterfaceC13254te0
            public /* bridge */ /* synthetic */ Object invoke() {
                m36580invoke();
                return Ti2.f14964a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m36580invoke() {
                if (ImageElement$toComposable$1.invoke$lambda$2(this.$naturalSize$delegate) == null) {
                    ImageElement$toComposable$1.invoke$lambda$3(this.$naturalSize$delegate, new Pair(Integer.valueOf(((C0402G9) this.$imageBitmap).f4794a.getWidth()), Integer.valueOf(((C0402G9) this.$imageBitmap).f4794a.getHeight())));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22862(AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite, ImageElement imageElement, boolean z, InterfaceC11202h11 interfaceC11202h11, AbstractC0262Dz abstractC0262Dz, Context context, V31 v31) {
            super(3);
            this.$image = composite;
            this.this$0 = imageElement;
            this.$isSystemInDarkTheme = z;
            this.$modifier = interfaceC11202h11;
            this.$colorFilter = abstractC0262Dz;
            this.$context = context;
            this.$naturalSize$delegate = v31;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
            AdaptyUI.FlowConfiguration.Asset.Image main;
            AdaptyUI.FlowConfiguration.Asset.Image.Source source;
            AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
            if ((((i & 14) == 0 ? i | (((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2) : i) & 91) == 18) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            long j = ((C7560kq) interfaceC7495jq).f51178b;
            Integer valueOf = Integer.valueOf(C7945qE.m33513h(j));
            Integer valueOf2 = Integer.valueOf(C7945qE.m33512g(j));
            AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite = this.$image;
            C0402G9 c0402g9 = null;
            Object[] objArr = {valueOf, valueOf2, (composite == null || (main = composite.getMain()) == null || (source = main.getSource()) == null) ? null : this.this$0.getKey(source), Boolean.valueOf(this.$isSystemInDarkTheme)};
            AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Image> composite2 = this.$image;
            Context context = this.$context;
            ImageElement imageElement = this.this$0;
            boolean z = false;
            for (int i2 = 0; i2 < 4; i2++) {
                z |= ((C6548fC) interfaceC1537XB).m29349f(objArr[i2]);
            }
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            Object m29325L = c6548fC2.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                if (composite2 != null) {
                    Bitmap bitmap = BitmapKt.getBitmap(context, composite2, C7945qE.m33513h(j), C7945qE.m33512g(j), imageElement.getAspectRatio() == AspectRatio.FIT ? AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.FIT_MIN : AdaptyUI.FlowConfiguration.Asset.Image.ScaleType.FIT_MAX);
                    if (bitmap != null) {
                        c0402g9 = new C0402G9(bitmap);
                    }
                }
                c6548fC2.m29358j0(c0402g9);
                m29325L = c0402g9;
            }
            InterfaceC9928Xq0 interfaceC9928Xq0 = (InterfaceC9928Xq0) m29325L;
            if (interfaceC9928Xq0 == null) {
                return;
            }
            AbstractC9028Gz0.m2891p(new AnonymousClass1(interfaceC9928Xq0, this.$naturalSize$delegate), c6548fC2);
            Bitmap bitmap2 = ((C0402G9) interfaceC9928Xq0).f4794a;
            float width = bitmap2.getWidth() / bitmap2.getHeight();
            InterfaceC7869p7 evaluateComposeImageAlignment = AspectRatioKt.evaluateComposeImageAlignment(this.this$0.getAspectRatio(), (InterfaceC7869p7) c6548fC2.m29357j(AlignKt.getLocalContentAlignment()));
            InterfaceC2003cF composeContentScale = AspectRatioKt.toComposeContentScale(this.this$0.getAspectRatio());
            InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
            AspectRatio aspectRatio = this.this$0.getAspectRatio();
            AspectRatio aspectRatio2 = AspectRatio.FIT;
            C10713e11 c10713e11 = C10713e11.f43760a;
            C90.m1083e(interfaceC9928Xq0, interfaceC11202h11.then((aspectRatio != aspectRatio2 || width <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? (this.this$0.getAspectRatio() != AspectRatio.FILL || width <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) ? AbstractC1783b.m9424c(AbstractC1783b.m9425d(c10713e11, 1.0f), 1.0f) : (!C7945qE.m33508c(j) || ((float) C7945qE.m33513h(j)) / width >= ((float) C7945qE.m33512g(j))) ? AbstractC10379bz0.m10860l(AbstractC1783b.m9425d(AbstractC1783b.m9439r(c10713e11, C14046yV0.f61200k, true), 1.0f), width) : AbstractC10379bz0.m10860l(AbstractC1783b.m9424c(AbstractC1783b.m9442u(c10713e11, C14046yV0.f61204o, true), 1.0f), width) : ModifierKt.m36503fitImageWithinBounds3p2s80s(c10713e11, width, j)), evaluateComposeImageAlignment, composeContentScale, this.$colorFilter, c6548fC2, 56, 160);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageElement$toComposable$1(ImageElement imageElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        super(2);
        this.this$0 = imageElement;
        this.$dispatch = function1;
        this.$modifier = interfaceC11202h11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Integer, Integer> invoke$lambda$2(V31 v31) {
        return (Pair) v31.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3(V31 v31, Pair<Integer, Integer> pair) {
        v31.setValue(pair);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r21, int r22) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.ImageElement$toComposable$1.invoke(XB, int):void");
    }
}
