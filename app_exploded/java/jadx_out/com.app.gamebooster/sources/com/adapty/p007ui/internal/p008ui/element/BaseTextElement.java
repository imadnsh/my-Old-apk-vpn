package com.adapty.p007ui.internal.p008ui.element;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.internal.p008ui.ScaleDownToFitTextAutoSize;
import com.adapty.p007ui.internal.p008ui.ScaleDownToFitTextAutoSizeKt;
import com.adapty.p007ui.internal.p008ui.attributes.TextAlign;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.text.ComposeTextAttrs;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.facebook.react.modules.appstate.AppStateModule;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10837eo1;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC14007yB2;
import p000.C10987fk0;
import p000.C13157t00;
import p000.C13506v72;
import p000.C1472WB;
import p000.C6548fC;
import p000.C7945qE;
import p000.C8604zz;
import p000.InterfaceC11202h11;
import p000.InterfaceC11440iX0;
import p000.InterfaceC11741kK1;
import p000.InterfaceC11901lJ0;
import p000.InterfaceC12420oX0;
import p000.InterfaceC12584pX0;
import p000.InterfaceC1537XB;
import p000.InterfaceC1934bA;
import p000.InterfaceC2015cR;
import p000.InterfaceC9674Sy0;
import p000.InterfaceC9728Ty0;
import p000.M92;
import p000.V31;
import p000.V62;
import p000.W62;

@Metadata(m32049d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b'\u0018\u0000 @2\u00020\u0001:\u0004A@BCB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J4\u0010\u001c\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0018\u00010\u001fH\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010'\u001a\u00020\f*\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\f*\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b*\u0010+Jc\u00105\u001a\u00020!2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010-\u001a\u0004\u0018\u00010\u001d2\u0006\u0010/\u001a\u00020.2\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020!\u0018\u00010\u001f2\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302H\u0005¢\u0006\u0004\b5\u00106R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010=\u001a\u0004\b>\u0010?\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006D"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseTextElement;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "textAlign", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "attributes", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "baseProps", "<init>", "(Lcom/adapty/ui/internal/ui/attributes/TextAlign;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/element/BaseProps;)V", "", "contentKey", "", "maxLines", "", "enabled", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;", "rememberHeightFitController", "(Ljava/lang/Object;Ljava/lang/Integer;ZLXB;I)Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;", "LW62;", "autoSize", "", "fontSize", "Landroid/graphics/Typeface;", "typeface", "LM92;", "defaultLineHeight-fYojcZw", "(LW62;FLandroid/graphics/Typeface;LXB;I)J", "defaultLineHeight", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "onOverflowMode", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/ui/OverflowResult;", "LTi2;", "onOverflowAtMin", "Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;", "createAutoSize", "(FLcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lkotlin/jvm/functions/Function1;)Lcom/adapty/ui/internal/ui/ScaleDownToFitTextAutoSize;", "Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;", InAppPurchaseMetaData.KEY_SIGNATURE, "(Lcom/adapty/ui/internal/text/StringWrapper$ComplexStr;)I", "Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "spanSignature", "(Lcom/adapty/ui/internal/text/ComposeTextAttrs;)I", "textAttrs", "onOverflow", "Lh11;", "modifier", "Lcom/adapty/ui/internal/store/Message;", "dispatch", "Lkotlin/Function0;", "Lcom/adapty/ui/internal/text/StringWrapper;", "resolveText", "renderTextInternal", "(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Lcom/adapty/ui/internal/ui/attributes/TextAlign;Ljava/lang/Integer;Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;Lh11;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;LXB;II)V", "Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "getTextAlign", "()Lcom/adapty/ui/internal/ui/attributes/TextAlign;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "getAttributes", "()Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/ui/element/BaseProps;", "getBaseProps", "()Lcom/adapty/ui/internal/ui/element/BaseProps;", "Companion", "Attributes", "HeightFitController", "OnOverflowMode", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class BaseTextElement implements UIElement {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final float DEFAULT_FONT_SIZE = 15.0f;
    private static final long DEFAULT_TEXT_COLOR;
    public static final float MIN_FONT_SIZE_RATIO = 0.1f;
    private final Attributes attributes;
    private final BaseProps baseProps;
    private final TextAlign textAlign;

    @Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseTextElement$Companion;", "", "<init>", "()V", "Lzz;", "DEFAULT_TEXT_COLOR", "J", "getDEFAULT_TEXT_COLOR-0d7_KjU", "()J", "", "DEFAULT_FONT_SIZE", "F", "MIN_FONT_SIZE_RATIO", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: getDEFAULT_TEXT_COLOR-0d7_KjU, reason: not valid java name */
        public final long m36554getDEFAULT_TEXT_COLOR0d7_KjU() {
            return BaseTextElement.DEFAULT_TEXT_COLOR;
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseTextElement$HeightFitController;", "", "", "cap", "<init>", "(I)V", "I", "getCap", "()I", "LV31;", "maxLines", "LV31;", "getMaxLines", "()LV31;", "", "idealBottoms", "[F", "capturedWidth", "Lkotlin/Function1;", "Le92;", "LTi2;", "onTextLayout", "Lkotlin/jvm/functions/Function1;", "getOnTextLayout", "()Lkotlin/jvm/functions/Function1;", "Lh11;", "modifier", "Lh11;", "getModifier", "()Lh11;", "getModifier$annotations", "()V", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class HeightFitController {
        private final int cap;
        private float[] idealBottoms;
        private final V31 maxLines;
        private int capturedWidth = -1;
        private final Function1 onTextLayout = new BaseTextElement$HeightFitController$onTextLayout$1(this);
        private final InterfaceC11202h11 modifier = new InterfaceC11901lJ0() { // from class: com.adapty.ui.internal.ui.element.BaseTextElement$HeightFitController$modifier$1
            @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
            public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
                return super.all(function1);
            }

            @Override // p000.InterfaceC10876f11
            public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
                return super.any(function1);
            }

            @Override // p000.InterfaceC10876f11, p000.InterfaceC11202h11
            public Object foldIn(Object obj, Function2 function2) {
                return function2.invoke(obj, this);
            }

            public Object foldOut(Object obj, Function2 function2) {
                return function2.invoke(this, obj);
            }

            @Override // p000.InterfaceC11901lJ0
            public int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
                return interfaceC9674Sy0.mo937c(i);
            }

            @Override // p000.InterfaceC11901lJ0
            public int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
                return interfaceC9674Sy0.mo935N(i);
            }

            @Override // p000.InterfaceC11901lJ0
            /* renamed from: measure-3p2s80s */
            public InterfaceC12420oX0 mo36436measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
                float[] fArr;
                int cap;
                AbstractC10379bz0.m10865q(interfaceC12584pX0, "$this$measure");
                AbstractC10379bz0.m10865q(interfaceC11440iX0, "measurable");
                AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(C7945qE.m33506a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
                fArr = BaseTextElement.HeightFitController.this.idealBottoms;
                if (fArr != null) {
                    if (fArr.length == 0) {
                        fArr = null;
                    }
                    if (fArr != null) {
                        BaseTextElement.HeightFitController heightFitController = BaseTextElement.HeightFitController.this;
                        if (C7945qE.m33512g(j) == Integer.MAX_VALUE) {
                            cap = heightFitController.getCap();
                        } else {
                            int length = fArr.length;
                            int i = 0;
                            int i2 = 0;
                            while (i < length && fArr[i] <= C7945qE.m33512g(j) + 0.5f) {
                                i2 = i + 1;
                                i = i2;
                            }
                            if (i2 < 1) {
                                i2 = 1;
                            }
                            cap = heightFitController.getCap();
                            if (i2 <= cap) {
                                cap = i2;
                            }
                        }
                        if (cap != ((Number) heightFitController.getMaxLines().getValue()).intValue()) {
                            heightFitController.getMaxLines().setValue(Integer.valueOf(cap));
                        }
                    }
                }
                return interfaceC12584pX0.mo3059R(C10987fk0.m29587r(mo936P.f44409a, C7945qE.m33515j(j), C7945qE.m33513h(j)), C10987fk0.m29587r(mo936P.f44410b, C7945qE.m33514i(j), C7945qE.m33512g(j)), C13157t00.f57499a, new BaseTextElement$HeightFitController$modifier$1$measure$3(mo936P));
            }

            @Override // p000.InterfaceC11901lJ0
            public int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
                return interfaceC9674Sy0.mo932E(i);
            }

            @Override // p000.InterfaceC11901lJ0
            public int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
                AbstractC10379bz0.m10865q(interfaceC9728Ty0, "<this>");
                AbstractC10379bz0.m10865q(interfaceC9674Sy0, "measurable");
                return interfaceC9674Sy0.mo934L(i);
            }

            @Override // p000.InterfaceC11202h11
            public /* bridge */ /* synthetic */ InterfaceC11202h11 then(InterfaceC11202h11 interfaceC11202h11) {
                return super.then(interfaceC11202h11);
            }
        };

        public HeightFitController(int i) {
            this.cap = i;
            this.maxLines = AbstractC11621je0.m31648I(Integer.valueOf(i));
        }

        public static /* synthetic */ void getModifier$annotations() {
        }

        public final int getCap() {
            return this.cap;
        }

        public final V31 getMaxLines() {
            return this.maxLines;
        }

        public final InterfaceC11202h11 getModifier() {
            return this.modifier;
        }

        public final Function1 getOnTextLayout() {
            return this.onTextLayout;
        }
    }

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseTextElement$OnOverflowMode;", "", "(Ljava/lang/String;I)V", "SCALE", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public enum OnOverflowMode {
        SCALE
    }

    static {
        int i = C8604zz.f62155h;
        DEFAULT_TEXT_COLOR = C8604zz.f62149b;
    }

    public BaseTextElement(TextAlign textAlign, Attributes attributes, BaseProps baseProps) {
        AbstractC10379bz0.m10865q(textAlign, "textAlign");
        AbstractC10379bz0.m10865q(attributes, "attributes");
        AbstractC10379bz0.m10865q(baseProps, "baseProps");
        this.textAlign = textAlign;
        this.attributes = attributes;
        this.baseProps = baseProps;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScaleDownToFitTextAutoSize createAutoSize(float fontSize, OnOverflowMode onOverflowMode, Function1 onOverflowAtMin) {
        ScaleDownToFitTextAutoSize m36523ScaleDownToFithdi97E;
        if (onOverflowMode != OnOverflowMode.SCALE) {
            return null;
        }
        m36523ScaleDownToFithdi97E = ScaleDownToFitTextAutoSizeKt.m36523ScaleDownToFithdi97E(V62.f16043a, AbstractC14007yB2.m36013Q(0.1f * fontSize, 4294967296L), AbstractC14007yB2.m36013Q(fontSize, 4294967296L), (r18 & 4) != 0 ? AbstractC14007yB2.m36000D(0.5d) : 0L, (r18 & 8) != 0 ? null : onOverflowAtMin);
        return m36523ScaleDownToFithdi97E;
    }

    public static /* synthetic */ ScaleDownToFitTextAutoSize createAutoSize$default(BaseTextElement baseTextElement, float f, OnOverflowMode onOverflowMode, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAutoSize");
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        return baseTextElement.createAutoSize(f, onOverflowMode, function1);
    }

    /* renamed from: defaultLineHeight-fYojcZw, reason: not valid java name */
    private final long m36553defaultLineHeightfYojcZw(W62 w62, float f, Typeface typeface, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-915992474);
        if (w62 != null) {
            long m36013Q = AbstractC14007yB2.m36013Q(f, 4294967296L);
            c6548fC.m29367p(false);
            return m36013Q;
        }
        boolean m29349f = c6548fC.m29349f(Float.valueOf(f)) | c6548fC.m29349f(typeface);
        Object m29325L = c6548fC.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            float f2 = Resources.getSystem().getDisplayMetrics().density;
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(f * f2);
            if (typeface != null) {
                textPaint.setTypeface(typeface);
            }
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            m29325L = new M92(AbstractC14007yB2.m36013Q(((fontMetrics.descent - fontMetrics.ascent) + fontMetrics.leading) / f2, 4294967296L));
            c6548fC.m29358j0(m29325L);
        }
        long j = ((M92) m29325L).f9204a;
        c6548fC.m29367p(false);
        return j;
    }

    private final HeightFitController rememberHeightFitController(Object obj, Integer num, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1356478099);
        Object[] objArr = {obj, num, Float.valueOf(((InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h)).mo498d0()), Boolean.valueOf(z)};
        boolean z2 = false;
        for (int i2 = 0; i2 < 4; i2++) {
            z2 |= c6548fC.m29349f(objArr[i2]);
        }
        Object m29325L = c6548fC.m29325L();
        if (z2 || m29325L == C1472WB.f16785a) {
            m29325L = z ? new HeightFitController(num != null ? num.intValue() : Integer.MAX_VALUE) : null;
            c6548fC.m29358j0(m29325L);
        }
        HeightFitController heightFitController = (HeightFitController) m29325L;
        c6548fC.m29367p(false);
        return heightFitController;
    }

    private final int signature(StringWrapper.ComplexStr complexStr) {
        int hashCode;
        int contentSignature;
        int i = 1;
        for (StringWrapper.ComplexStr.ComplexStrPart complexStrPart : complexStr.getParts()) {
            int i2 = i * 31;
            if (complexStrPart instanceof StringWrapper.ComplexStr.ComplexStrPart.Text) {
                StringWrapper.ComplexStr.ComplexStrPart.Text text = (StringWrapper.ComplexStr.ComplexStrPart.Text) complexStrPart;
                hashCode = text.getStr().getValue().hashCode() * 31;
                contentSignature = spanSignature(text.getStr().getAttrs());
            } else {
                if (!(complexStrPart instanceof StringWrapper.ComplexStr.ComplexStrPart.Image)) {
                    throw new NoWhenBranchMatchedException();
                }
                StringWrapper.ComplexStr.ComplexStrPart.Image image = (StringWrapper.ComplexStr.ComplexStrPart.Image) complexStrPart;
                hashCode = image.getId().hashCode() * 31;
                contentSignature = image.getContentSignature();
            }
            i = i2 + hashCode + contentSignature;
        }
        return i;
    }

    private final int spanSignature(ComposeTextAttrs composeTextAttrs) {
        if (composeTextAttrs == null) {
            return 0;
        }
        C8604zz textColor = composeTextAttrs.getTextColor();
        int hashCode = ((textColor != null ? Long.hashCode(textColor.f62156a) : 0) + 31) * 31;
        C8604zz backgroundColor = composeTextAttrs.getBackgroundColor();
        int hashCode2 = (hashCode + (backgroundColor != null ? Long.hashCode(backgroundColor.f62156a) : 0)) * 31;
        Float fontSize = composeTextAttrs.getFontSize();
        int hashCode3 = (hashCode2 + (fontSize != null ? fontSize.hashCode() : 0)) * 31;
        C13506v72 textDecoration = composeTextAttrs.getTextDecoration();
        int identityHashCode = (System.identityHashCode(composeTextAttrs.getTypeface()) + ((hashCode3 + (textDecoration != null ? textDecoration.f58858a : 0)) * 31)) * 31;
        Float letterSpacing = composeTextAttrs.getLetterSpacing();
        return identityHashCode + (letterSpacing != null ? letterSpacing.hashCode() : 0);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public boolean anyLayoutVariant(Function1 function1) {
        return UIElement.DefaultImpls.anyLayoutVariant(this, function1);
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getBaseProps() {
        return this.baseProps;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps getLayoutRelevantProps() {
        return UIElement.DefaultImpls.getLayoutRelevantProps(this);
    }

    public final TextAlign getTextAlign() {
        return this.textAlign;
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public BaseProps layoutRelevantPropsResolved(InterfaceC1537XB interfaceC1537XB, int i) {
        return UIElement.DefaultImpls.layoutRelevantPropsResolved(this, interfaceC1537XB, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderTextInternal(com.adapty.ui.internal.ui.element.BaseTextElement.Attributes r38, com.adapty.p007ui.internal.p008ui.attributes.TextAlign r39, java.lang.Integer r40, com.adapty.ui.internal.ui.element.BaseTextElement.OnOverflowMode r41, p000.InterfaceC11202h11 r42, kotlin.jvm.functions.Function1 r43, kotlin.jvm.functions.Function2 r44, p000.InterfaceC1537XB r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 1369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.BaseTextElement.renderTextInternal(com.adapty.ui.internal.ui.element.BaseTextElement$Attributes, com.adapty.ui.internal.ui.attributes.TextAlign, java.lang.Integer, com.adapty.ui.internal.ui.element.BaseTextElement$OnOverflowMode, h11, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, XB, int, int):void");
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInColumn(InterfaceC1934bA interfaceC1934bA, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInColumn(this, interfaceC1934bA, function1, interfaceC11202h11);
    }

    @Override // com.adapty.p007ui.internal.p008ui.element.UIElement
    public Function2 toComposableInRow(InterfaceC11741kK1 interfaceC11741kK1, Function1 function1, InterfaceC11202h11 interfaceC11202h11) {
        return UIElement.DefaultImpls.toComposableInRow(this, interfaceC11741kK1, function1, interfaceC11202h11);
    }

    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001Ba\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "", "fontId", "Lcom/adapty/ui/internal/utils/VisualValue;", "fontSize", "", "strikethrough", "", "underline", "textColor", AppStateModule.APP_STATE_BACKGROUND, "tint", "letterSpacing", "lineHeight", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;Ljava/lang/Float;)V", "getBackground$adapty_ui_release", "()Lcom/adapty/ui/internal/utils/VisualValue;", "getFontId$adapty_ui_release", "getFontSize$adapty_ui_release", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getLetterSpacing$adapty_ui_release", "getLineHeight$adapty_ui_release", "getStrikethrough$adapty_ui_release", "()Z", "getTextColor$adapty_ui_release", "getTint$adapty_ui_release", "getUnderline$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Attributes {
        public static final int $stable = 8;
        private final VisualValue background;
        private final VisualValue fontId;
        private final Float fontSize;
        private final Float letterSpacing;
        private final Float lineHeight;
        private final boolean strikethrough;
        private final VisualValue textColor;
        private final VisualValue tint;
        private final boolean underline;

        public Attributes(VisualValue visualValue, Float f, boolean z, boolean z2, VisualValue visualValue2, VisualValue visualValue3, VisualValue visualValue4, Float f2, Float f3) {
            this.fontId = visualValue;
            this.fontSize = f;
            this.strikethrough = z;
            this.underline = z2;
            this.textColor = visualValue2;
            this.background = visualValue3;
            this.tint = visualValue4;
            this.letterSpacing = f2;
            this.lineHeight = f3;
        }

        /* renamed from: getBackground$adapty_ui_release, reason: from getter */
        public final VisualValue getBackground() {
            return this.background;
        }

        /* renamed from: getFontId$adapty_ui_release, reason: from getter */
        public final VisualValue getFontId() {
            return this.fontId;
        }

        /* renamed from: getFontSize$adapty_ui_release, reason: from getter */
        public final Float getFontSize() {
            return this.fontSize;
        }

        /* renamed from: getLetterSpacing$adapty_ui_release, reason: from getter */
        public final Float getLetterSpacing() {
            return this.letterSpacing;
        }

        /* renamed from: getLineHeight$adapty_ui_release, reason: from getter */
        public final Float getLineHeight() {
            return this.lineHeight;
        }

        /* renamed from: getStrikethrough$adapty_ui_release, reason: from getter */
        public final boolean getStrikethrough() {
            return this.strikethrough;
        }

        /* renamed from: getTextColor$adapty_ui_release, reason: from getter */
        public final VisualValue getTextColor() {
            return this.textColor;
        }

        /* renamed from: getTint$adapty_ui_release, reason: from getter */
        public final VisualValue getTint() {
            return this.tint;
        }

        /* renamed from: getUnderline$adapty_ui_release, reason: from getter */
        public final boolean getUnderline() {
            return this.underline;
        }

        public /* synthetic */ Attributes(VisualValue visualValue, Float f, boolean z, boolean z2, VisualValue visualValue2, VisualValue visualValue3, VisualValue visualValue4, Float f2, Float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(visualValue, f, z, z2, visualValue2, visualValue3, visualValue4, (i & 128) != 0 ? null : f2, (i & 256) != 0 ? null : f3);
        }
    }
}
