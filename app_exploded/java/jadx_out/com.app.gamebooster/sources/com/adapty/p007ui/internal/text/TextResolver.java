package com.adapty.p007ui.internal.text;

import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyProductDiscountPhase;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.element.BaseTextElement;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.C6548fC;
import p000.InterfaceC1537XB;

@Metadata(m32049d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J{\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tj\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u007f\u0010\u0017\u001a\u00020\u0016*\u00020\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tj\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\tH\u0003¢\u0006\u0004\b\u0017\u0010\u001cJ9\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\fH\u0003¢\u0006\u0004\b \u0010!J\u0083\u0001\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\"2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tj\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\tH\u0003¢\u0006\u0004\b$\u0010%Js\u0010*\u001a\u0004\u0018\u00010\u00162\u0006\u0010'\u001a\u00020&2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tj\u0002`(2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tj\u0002`\u000f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tj\u0002`\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b*\u0010+J\u0015\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101¨\u00062"}, m32050d2 = {"Lcom/adapty/ui/internal/text/TextResolver;", "", "Lcom/adapty/ui/internal/text/TagResolver;", "tagResolver", "<init>", "(Lcom/adapty/ui/internal/text/TagResolver;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "textElementAttrs", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "Lcom/adapty/models/AdaptyPaywallProduct;", "Lcom/adapty/ui/internal/mapping/element/Products;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Ljava/util/Locale;", "locale", InAppPurchaseMetaData.KEY_PRODUCT_ID, "Lcom/adapty/ui/internal/text/TagValueSource;", "tagValues", "Lcom/adapty/ui/internal/text/StringWrapper;", "toComposeString", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;Ljava/lang/String;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;", "", "ignoreMissingCustomTag", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;ZLjava/lang/String;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;", "item", "Lcom/adapty/ui/internal/text/StringWrapper$Str;", "processRichTextItemText", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper$Str;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;", "Lcom/adapty/ui/internal/text/StringWrapper$Single;", "processRichTextItemTag", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Tag;Ljava/lang/String;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;ZLjava/util/Map;Ljava/util/Map;Ljava/util/Locale;Ljava/util/Map;LXB;II)Lcom/adapty/ui/internal/text/StringWrapper$Single;", "Lcom/adapty/ui/internal/text/StringId;", "stringId", "Lcom/adapty/ui/internal/mapping/element/Texts;", "texts", "resolve", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Locale;LXB;I)Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "customTagResolver", "LTi2;", "setCustomTagResolver", "(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V", "Lcom/adapty/ui/internal/text/TagResolver;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TextResolver {
    private final TagResolver tagResolver;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdaptyProductDiscountPhase.PaymentMode.values().length];
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.FREE_TRIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_AS_YOU_GO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdaptyProductDiscountPhase.PaymentMode.PAY_UPFRONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TextResolver(TagResolver tagResolver) {
        AbstractC10379bz0.m10865q(tagResolver, "tagResolver");
        this.tagResolver = tagResolver;
    }

    private final StringWrapper.Single processRichTextItemTag(AdaptyUI.FlowConfiguration.RichText.Item.Tag tag, String str, BaseTextElement.Attributes attributes, boolean z, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, Map<String, AdaptyPaywallProduct> map2, Locale locale, Map<String, ? extends TagValueSource> map3, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-500663335);
        Map<String, ? extends TagValueSource> map4 = (i2 & 128) != 0 ? null : map3;
        StringWrapper.Str tryResolveInlineTag = this.tagResolver.tryResolveInlineTag(tag, map4, attributes, map, locale, true, c6548fC, 2331208);
        Map<String, ? extends TagValueSource> map5 = map4;
        C6548fC c6548fC2 = c6548fC;
        c6548fC2.m29338Z(1725463903);
        if (tryResolveInlineTag == null) {
            tryResolveInlineTag = this.tagResolver.tryResolveCustomTagOrNull(tag, attributes, map, c6548fC2, 4680);
        }
        c6548fC2.m29367p(false);
        c6548fC2.m29338Z(1725463903);
        if (tryResolveInlineTag == null) {
            tryResolveInlineTag = this.tagResolver.tryResolveInlineTag(tag, map5, attributes, map, locale, false, c6548fC2, 2331208);
            c6548fC2 = c6548fC2;
        }
        c6548fC2.m29367p(false);
        c6548fC2.m29338Z(1725463903);
        if (tryResolveInlineTag == null) {
            C6548fC c6548fC3 = c6548fC2;
            tryResolveInlineTag = this.tagResolver.tryResolveProductTag(tag, str, attributes, map, map2, c6548fC3, (i & 112) | 299528);
            c6548fC2 = c6548fC3;
        }
        c6548fC2.m29367p(false);
        if (tryResolveInlineTag == null) {
            tryResolveInlineTag = this.tagResolver.tryResolveMissingTag(tag, attributes, map, z, c6548fC2, (i & 7168) | 33352);
        }
        c6548fC2.m29367p(false);
        return tryResolveInlineTag;
    }

    private final StringWrapper.Str processRichTextItemText(AdaptyUI.FlowConfiguration.RichText.Item.Text text, BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-2050365155);
        String text2 = text.getText();
        AdaptyUI.FlowConfiguration.RichText.Attributes attrs = text.getAttrs();
        StringWrapper.Str str = new StringWrapper.Str(text2, attrs == null ? null : ComposeTextAttrs.INSTANCE.from(attrs, attributes, map, c6548fC, 3656), text.getActions$adapty_ui_release());
        c6548fC.m29367p(false);
        return str;
    }

    private final StringWrapper toComposeString(AdaptyUI.FlowConfiguration.TextItem textItem, BaseTextElement.Attributes attributes, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, Map<String, AdaptyPaywallProduct> map2, Locale locale, String str, Map<String, ? extends TagValueSource> map3, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-723995708);
        StringWrapper stringWrapper = null;
        String str2 = (i2 & 16) != 0 ? null : str;
        Map<String, ? extends TagValueSource> map4 = (i2 & 32) != 0 ? null : map3;
        int i3 = (i << 3) & 3670016;
        StringWrapper composeString = toComposeString(textItem.getValue(), attributes, map, map2, locale, textItem.getFallback() == null, str2, map4, c6548fC, i3 | 151032392, 0);
        if (composeString == StringWrapper.INSTANCE.getCUSTOM_TAG_NOT_FOUND()) {
            AdaptyUI.FlowConfiguration.RichText fallback = textItem.getFallback();
            if (fallback != null) {
                stringWrapper = toComposeString(fallback, attributes, map, map2, locale, true, str2, map4, c6548fC, i3 | 151229000, 0);
            }
        } else {
            stringWrapper = composeString;
        }
        c6548fC.m29367p(false);
        return stringWrapper;
    }

    public final StringWrapper resolve(StringId stringId, BaseTextElement.Attributes attributes, Map<String, AdaptyUI.FlowConfiguration.TextItem> map, Map<String, AdaptyPaywallProduct> map2, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map3, Locale locale, InterfaceC1537XB interfaceC1537XB, int i) {
        AdaptyUI.FlowConfiguration.TextItem textItem;
        StringWrapper composeString;
        AdaptyProductDiscountPhase firstDiscountOfferOrNull;
        AbstractC10379bz0.m10865q(stringId, "stringId");
        AbstractC10379bz0.m10865q(map, "texts");
        AbstractC10379bz0.m10865q(map2, AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS);
        AbstractC10379bz0.m10865q(map3, ViewConfigurationMapper.ASSETS);
        AbstractC10379bz0.m10865q(locale, "locale");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1357644785);
        if (stringId instanceof StringId.Str) {
            c6548fC.m29338Z(628783877);
            StringId.Str str = (StringId.Str) stringId;
            AdaptyUI.FlowConfiguration.TextItem textItem2 = map.get(AssetKt.resolve(str.getSource(), c6548fC, 0));
            composeString = textItem2 != null ? toComposeString(textItem2, attributes, map3, map2, locale, null, str.getTagValues$adapty_ui_release(), c6548fC, 18911816, 16) : null;
            if (composeString == null) {
                composeString = StringWrapper.INSTANCE.getEMPTY();
            }
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
            return composeString;
        }
        if (!(stringId instanceof StringId.Product)) {
            c6548fC.m29338Z(628781742);
            c6548fC.m29367p(false);
            throw new NoWhenBranchMatchedException();
        }
        c6548fC.m29338Z(628784077);
        StringId.Product product = (StringId.Product) stringId;
        String resolve = AssetKt.resolve(product.getProductIdSource(), c6548fC, 0);
        if (resolve == null || resolve.length() == 0) {
            textItem = map.get(AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{"PRODUCT_not_selected", product.getSuffix()}), "_", null, null, null, 62));
        } else {
            AdaptyPaywallProduct adaptyPaywallProduct = map2.get(resolve);
            AdaptyProductDiscountPhase.PaymentMode paymentMode = (adaptyPaywallProduct == null || (firstDiscountOfferOrNull = UtilsKt.firstDiscountOfferOrNull(adaptyPaywallProduct)) == null) ? null : firstDiscountOfferOrNull.getPaymentMode();
            int i2 = paymentMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[paymentMode.ordinal()];
            String str2 = i2 != 1 ? i2 != 2 ? i2 != 3 ? BuildConfig.FLAVOR : "pay_up_front" : "pay_as_you_go" : FirebaseAnalytics.Param.FREE_TRIAL;
            textItem = map.get(AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{"PRODUCT", resolve, str2, product.getSuffix()}), "_", null, null, null, 62));
            if (textItem == null && (textItem = map.get(AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{"PRODUCT", resolve, BuildConfig.FLAVOR, product.getSuffix()}), "_", null, null, null, 62))) == null && (textItem = map.get(AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{"PRODUCT", str2, product.getSuffix()}), "_", null, null, null, 62))) == null) {
                textItem = map.get(AbstractC8207tz.m34802X0(AbstractC7626li.m32302u0(new String[]{"PRODUCT", BuildConfig.FLAVOR, product.getSuffix()}), "_", null, null, null, 62));
            }
        }
        AdaptyUI.FlowConfiguration.TextItem textItem3 = textItem;
        composeString = textItem3 != null ? toComposeString(textItem3, attributes, map3, map2, locale, resolve, null, c6548fC, 16814664, 32) : null;
        if (composeString == null) {
            composeString = StringWrapper.INSTANCE.getEMPTY();
        }
        c6548fC.m29367p(false);
        c6548fC.m29367p(false);
        return composeString;
    }

    public final void setCustomTagResolver(AdaptyUiTagResolver customTagResolver) {
        AbstractC10379bz0.m10865q(customTagResolver, "customTagResolver");
        this.tagResolver.setCustomTagResolver(customTagResolver);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a3  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [com.adapty.ui.AdaptyUI$FlowConfiguration$Asset, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.adapty.ui.internal.text.TextResolver] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.adapty.p007ui.internal.text.StringWrapper toComposeString(com.adapty.ui.AdaptyUI.FlowConfiguration.RichText r25, com.adapty.ui.internal.ui.element.BaseTextElement.Attributes r26, java.util.Map<java.lang.String, ? extends com.adapty.ui.AdaptyUI.FlowConfiguration.Asset> r27, java.util.Map<java.lang.String, com.adapty.models.AdaptyPaywallProduct> r28, java.util.Locale r29, boolean r30, java.lang.String r31, java.util.Map<java.lang.String, ? extends com.adapty.p007ui.internal.text.TagValueSource> r32, p000.InterfaceC1537XB r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.text.TextResolver.toComposeString(com.adapty.ui.AdaptyUI$FlowConfiguration$RichText, com.adapty.ui.internal.ui.element.BaseTextElement$Attributes, java.util.Map, java.util.Map, java.util.Locale, boolean, java.lang.String, java.util.Map, XB, int, int):com.adapty.ui.internal.text.StringWrapper");
    }
}
