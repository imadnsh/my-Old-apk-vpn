package com.adapty.p007ui.internal.text;

import android.content.Context;
import android.graphics.Typeface;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.google.firebase.messaging.Constants;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC14007yB2;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.AbstractC9087Ib0;
import p000.C10284bQ0;
import p000.C13506v72;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8604zz;
import p000.InterfaceC1537XB;
import p000.K71;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#BZ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b!\u0010\u0017R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\"\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, m32050d2 = {"Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "", "Lzz;", "textColor", "backgroundColor", "", "fontSize", "Lv72;", "textDecoration", "LIb0;", "fontFamily", "Landroid/graphics/Typeface;", "typeface", "letterSpacing", "lineHeight", "<init>", "(Lzz;Lzz;Ljava/lang/Float;Lv72;LIb0;Landroid/graphics/Typeface;Ljava/lang/Float;Ljava/lang/Float;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lzz;", "getTextColor-QN2ZGVo", "()Lzz;", "getBackgroundColor-QN2ZGVo", "Ljava/lang/Float;", "getFontSize", "()Ljava/lang/Float;", "Lv72;", "getTextDecoration", "()Lv72;", "LIb0;", "getFontFamily", "()LIb0;", "Landroid/graphics/Typeface;", "getTypeface", "()Landroid/graphics/Typeface;", "getLetterSpacing", "getLineHeight", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ComposeTextAttrs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final C8604zz backgroundColor;
    private final AbstractC9087Ib0 fontFamily;
    private final Float fontSize;
    private final Float letterSpacing;
    private final Float lineHeight;
    private final C8604zz textColor;
    private final C13506v72 textDecoration;
    private final Typeface typeface;

    @Metadata(m32049d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J<\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001b\u001a\u0004\u0018\u00010\u00182\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J3\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0003¢\u0006\u0004\b$\u0010%J#\u0010*\u001a\u0004\u0018\u00010)2\b\u0010&\u001a\u0004\u0018\u00010#2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J9\u0010\u0015\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0007¢\u0006\u0004\b\u0015\u00100J/\u0010\u0015\u001a\u00020\u00142\u0006\u00101\u001a\u00020.2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fj\u0002`\u0012H\u0007¢\u0006\u0004\b\u0015\u00102\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00063"}, m32050d2 = {"Lcom/adapty/ui/internal/text/ComposeTextAttrs$Companion;", "", "<init>", "()V", "Lcom/adapty/ui/internal/utils/VisualValue;", "textColor", "backgroundColor", "fontAssetId", "", "fontSize", "", "underline", "strikethrough", "letterSpacing", "lineHeight", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/ui/internal/text/ComposeTextAttrs;", Constants.MessagePayloadKeys.FROM, "(Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Lcom/adapty/ui/internal/utils/VisualValue;Ljava/lang/Float;ZZLjava/lang/Float;Ljava/lang/Float;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "visualValue", "Lzz;", "resolveColor-0byipLI", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;", "resolveColor", "", C5126m4.i.f35949V, "resolveColor-ijrfgN4", "(Ljava/lang/Integer;)Lzz;", "Lv72;", "resolveTextDecoration", "(ZZ)Lv72;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "resolveFontAsset", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;", "font", "Landroid/content/Context;", "context", "Landroid/graphics/Typeface;", "resolveTypeface", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;Landroid/content/Context;)Landroid/graphics/Typeface;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;", "richTextAttrs", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "textElementAttrs", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Attributes;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "elementAttrs", "(Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/ComposeTextAttrs;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {

        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VisualValue.Type.values().length];
                try {
                    iArr[VisualValue.Type.ColorLiteral.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VisualValue.Type.AssetId.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: resolveColor-0byipLI, reason: not valid java name */
        private final C8604zz m36469resolveColor0byipLI(VisualValue visualValue, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
            Object obj;
            AdaptyUI.FlowConfiguration.Asset.Color color;
            AdaptyUI.FlowConfiguration.Asset.Color color2;
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(533494573);
            if (visualValue == null) {
                c6548fC.m29367p(false);
                return null;
            }
            String resolve = AssetKt.resolve(visualValue.getSource(), c6548fC, 0);
            if (resolve != null) {
                Iterator<T> it = visualValue.getOrderedTypes().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((Boolean) ((VisualValue.Type) obj).getCondition().invoke(resolve)).booleanValue()) {
                        break;
                    }
                }
                VisualValue.Type type = (VisualValue.Type) obj;
                if (type != null) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i2 == 1) {
                        c6548fC.m29338Z(-1974096072);
                        boolean m29349f = c6548fC.m29349f(resolve);
                        Object m29325L = c6548fC.m29325L();
                        if (m29349f || m29325L == C1472WB.f16785a) {
                            C8604zz c8604zz = new C8604zz(AbstractC14007yB2.m36028e(ColorKt.parseColorInt(resolve)));
                            c6548fC.m29358j0(c8604zz);
                            m29325L = c8604zz;
                        }
                        long j = ((C8604zz) m29325L).f62156a;
                        c6548fC.m29367p(false);
                        r0 = new C8604zz(j);
                    } else {
                        if (i2 != 2) {
                            c6548fC.m29338Z(-1974100355);
                            c6548fC.m29367p(false);
                            throw new NoWhenBranchMatchedException();
                        }
                        c6548fC.m29338Z(-1974095895);
                        c6548fC.m29338Z(-1200797525);
                        AdaptyUI.FlowConfiguration.Asset asset = UtilsKt.getAsset(map, resolve, true, c6548fC, 392);
                        if (asset != null) {
                            if (!(asset instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                asset = null;
                            }
                            color = (AdaptyUI.FlowConfiguration.Asset.Color) asset;
                        } else {
                            color = null;
                        }
                        AdaptyUI.FlowConfiguration.Asset asset2 = UtilsKt.getAsset(map, resolve, false, c6548fC, 392);
                        if (asset2 != null) {
                            if (!(asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                asset2 = null;
                            }
                            color2 = (AdaptyUI.FlowConfiguration.Asset.Color) asset2;
                        } else {
                            color2 = null;
                        }
                        AdaptyUI.FlowConfiguration.Asset.Composite composite = (color == null || color2 == null) ? color2 != null ? new AdaptyUI.FlowConfiguration.Asset.Composite(color2, null, 2, null) : null : new AdaptyUI.FlowConfiguration.Asset.Composite(color, color2);
                        c6548fC.m29367p(false);
                        r0 = composite != null ? ComposeTextAttrs.INSTANCE.m36470resolveColorijrfgN4(Integer.valueOf(((AdaptyUI.FlowConfiguration.Asset.Color) composite.getMain()).getValue())) : null;
                        c6548fC.m29367p(false);
                    }
                }
            }
            c6548fC.m29367p(false);
            return r0;
        }

        /* renamed from: resolveColor-ijrfgN4, reason: not valid java name */
        private final C8604zz m36470resolveColorijrfgN4(Integer color) {
            if (color != null) {
                return new C8604zz(AbstractC14007yB2.m36028e(color.intValue()));
            }
            return null;
        }

        private final AdaptyUI.FlowConfiguration.Asset.Font resolveFontAsset(VisualValue visualValue, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(1454875281);
            AdaptyUI.FlowConfiguration.Asset.Font font = null;
            if (visualValue == null) {
                c6548fC.m29367p(false);
                return null;
            }
            String resolve = AssetKt.resolve(visualValue.getSource(), c6548fC, 0);
            if (resolve != null) {
                AdaptyUI.FlowConfiguration.Asset asset = map.get(resolve);
                if (asset instanceof AdaptyUI.FlowConfiguration.Asset.Font) {
                    font = (AdaptyUI.FlowConfiguration.Asset.Font) asset;
                }
            }
            c6548fC.m29367p(false);
            return font;
        }

        private final C13506v72 resolveTextDecoration(boolean underline, boolean strikethrough) {
            Boolean valueOf = Boolean.valueOf(underline);
            if (!underline) {
                valueOf = null;
            }
            C13506v72 c13506v72 = valueOf != null ? C13506v72.f58856c : null;
            Boolean valueOf2 = Boolean.valueOf(strikethrough);
            if (!strikethrough) {
                valueOf2 = null;
            }
            List m32302u0 = AbstractC7626li.m32302u0(new C13506v72[]{c13506v72, valueOf2 != null ? C13506v72.f58857d : null});
            ArrayList arrayList = (ArrayList) m32302u0;
            int size = arrayList.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return (C13506v72) AbstractC8207tz.m34795Q0(m32302u0);
            }
            Integer num = 0;
            int size2 = m32302u0.size();
            for (int i = 0; i < size2; i++) {
                num = Integer.valueOf(num.intValue() | ((C13506v72) arrayList.get(i)).f58858a);
            }
            return new C13506v72(num.intValue());
        }

        private final Typeface resolveTypeface(AdaptyUI.FlowConfiguration.Asset.Font font, Context context) {
            if (font != null) {
                return TypefaceHolder.INSTANCE.getOrPut(context, font);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.adapty.p007ui.internal.text.ComposeTextAttrs from(com.adapty.ui.AdaptyUI.FlowConfiguration.RichText.Attributes r15, com.adapty.ui.internal.ui.element.BaseTextElement.Attributes r16, java.util.Map<java.lang.String, ? extends com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> r17, p000.InterfaceC1537XB r18, int r19) {
            /*
                r14 = this;
                java.lang.String r0 = "richTextAttrs"
                p000.AbstractC10379bz0.m10865q(r15, r0)
                java.lang.String r0 = "assets"
                r10 = r17
                p000.AbstractC10379bz0.m10865q(r10, r0)
                r11 = r18
                fC r11 = (p000.C6548fC) r11
                r0 = -562934251(0xffffffffde724e15, float:-4.36497897E18)
                r11.m29338Z(r0)
                com.adapty.ui.internal.utils.VisualValue r0 = r15.getTextColor()
                r1 = 0
                if (r0 != 0) goto L23
                if (r16 == 0) goto L25
                com.adapty.ui.internal.utils.VisualValue r0 = r16.getTextColor()
            L23:
                r2 = r0
                goto L26
            L25:
                r2 = r1
            L26:
                com.adapty.ui.internal.utils.VisualValue r3 = r15.getBackground()
                com.adapty.ui.internal.utils.VisualValue r4 = r15.getFontAssetId()
                java.lang.Float r0 = r15.getSize()
                if (r0 == 0) goto L39
                float r0 = r0.floatValue()
                goto L3b
            L39:
                r0 = 2143289344(0x7fc00000, float:NaN)
            L3b:
                java.lang.Float r5 = java.lang.Float.valueOf(r0)
                boolean r6 = r15.getUnderline()
                boolean r7 = r15.getStrikethrough()
                java.lang.Float r15 = r15.getLetterSpacing()
                if (r15 != 0) goto L53
                if (r16 == 0) goto L55
                java.lang.Float r15 = r16.getLetterSpacing()
            L53:
                r8 = r15
                goto L56
            L55:
                r8 = r1
            L56:
                if (r16 == 0) goto L5c
                java.lang.Float r1 = r16.getLineHeight()
            L5c:
                r9 = r1
                int r15 = r19 << 18
                r0 = 1879048192(0x70000000, float:1.58456325E29)
                r15 = r15 & r0
                r0 = 134218312(0x8000248, float:3.852128E-34)
                r12 = r15 | r0
                r13 = 0
                r1 = r14
                com.adapty.ui.internal.text.ComposeTextAttrs r15 = r1.from(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r0 = 0
                r11.m29367p(r0)
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.ComposeTextAttrs.Companion.from(com.adapty.ui.AdaptyUI$FlowConfiguration$RichText$Attributes, com.adapty.ui.internal.ui.element.BaseTextElement$Attributes, java.util.Map, XB, int):com.adapty.ui.internal.text.ComposeTextAttrs");
        }

        private Companion() {
        }

        private final ComposeTextAttrs from(VisualValue visualValue, VisualValue visualValue2, VisualValue visualValue3, Float f, boolean z, boolean z2, Float f2, Float f3, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
            Float f4;
            boolean z3;
            boolean z4;
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(-1260144482);
            Float f5 = null;
            Float f6 = (i2 & 64) != 0 ? null : f2;
            Float f7 = (i2 & 128) != 0 ? null : f3;
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            int i3 = ((i >> 21) & 896) | 72;
            AdaptyUI.FlowConfiguration.Asset.Font resolveFontAsset = resolveFontAsset(visualValue3, map, c6548fC, i3);
            Typeface resolveTypeface = resolveTypeface(resolveFontAsset, context);
            C8604zz m36469resolveColor0byipLI = m36469resolveColor0byipLI(visualValue, map, c6548fC, i3);
            if (m36469resolveColor0byipLI == null) {
                m36469resolveColor0byipLI = m36470resolveColorijrfgN4(resolveFontAsset != null ? resolveFontAsset.getColor() : null);
            }
            C8604zz m36469resolveColor0byipLI2 = m36469resolveColor0byipLI(visualValue2, map, c6548fC, i3);
            if (f == null) {
                f4 = resolveFontAsset != null ? Float.valueOf(resolveFontAsset.getSize()) : null;
            } else {
                f4 = f;
            }
            if (f4 == null || Float.isNaN(f4.floatValue())) {
                z3 = z;
                z4 = z2;
                f4 = null;
            } else {
                z3 = z;
                z4 = z2;
            }
            C13506v72 resolveTextDecoration = resolveTextDecoration(z3, z4);
            C10284bQ0 c10284bQ0 = resolveTypeface != null ? new C10284bQ0(new K71(resolveTypeface, 4)) : null;
            if (f6 == null) {
                f6 = resolveFontAsset != null ? resolveFontAsset.getLetterSpacing() : null;
            }
            if (f7 != null) {
                f5 = f7;
            } else if (resolveFontAsset != null) {
                f5 = resolveFontAsset.getLineHeight();
            }
            ComposeTextAttrs composeTextAttrs = new ComposeTextAttrs(m36469resolveColor0byipLI, m36469resolveColor0byipLI2, f4, resolveTextDecoration, c10284bQ0, resolveTypeface, f6, f5, null);
            c6548fC.m29367p(false);
            return composeTextAttrs;
        }

        public final ComposeTextAttrs from(BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(attributes, "elementAttrs");
            AbstractC10379bz0.m10865q(map, ViewConfigurationMapper.ASSETS);
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29338Z(1383781482);
            ComposeTextAttrs from = from(attributes.getTextColor(), attributes.getBackground(), attributes.getFontId(), attributes.getFontSize(), attributes.getUnderline(), attributes.getStrikethrough(), attributes.getLetterSpacing(), attributes.getLineHeight(), map, c6548fC, ((i << 21) & 1879048192) | 134218312, 0);
            c6548fC.m29367p(false);
            return from;
        }
    }

    public /* synthetic */ ComposeTextAttrs(C8604zz c8604zz, C8604zz c8604zz2, Float f, C13506v72 c13506v72, AbstractC9087Ib0 abstractC9087Ib0, Typeface typeface, Float f2, Float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(c8604zz, c8604zz2, f, c13506v72, abstractC9087Ib0, typeface, f2, f3);
    }

    /* renamed from: getBackgroundColor-QN2ZGVo, reason: not valid java name and from getter */
    public final C8604zz getBackgroundColor() {
        return this.backgroundColor;
    }

    public final AbstractC9087Ib0 getFontFamily() {
        return this.fontFamily;
    }

    public final Float getFontSize() {
        return this.fontSize;
    }

    public final Float getLetterSpacing() {
        return this.letterSpacing;
    }

    public final Float getLineHeight() {
        return this.lineHeight;
    }

    /* renamed from: getTextColor-QN2ZGVo, reason: not valid java name and from getter */
    public final C8604zz getTextColor() {
        return this.textColor;
    }

    public final C13506v72 getTextDecoration() {
        return this.textDecoration;
    }

    public final Typeface getTypeface() {
        return this.typeface;
    }

    private ComposeTextAttrs(C8604zz c8604zz, C8604zz c8604zz2, Float f, C13506v72 c13506v72, AbstractC9087Ib0 abstractC9087Ib0, Typeface typeface, Float f2, Float f3) {
        this.textColor = c8604zz;
        this.backgroundColor = c8604zz2;
        this.fontSize = f;
        this.textDecoration = c13506v72;
        this.fontFamily = abstractC9087Ib0;
        this.typeface = typeface;
        this.letterSpacing = f2;
        this.lineHeight = f3;
    }
}
