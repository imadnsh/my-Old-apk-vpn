package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.text.StringId;
import com.adapty.p007ui.internal.text.StringWrapper;
import com.adapty.p007ui.internal.text.StringWrapperKt;
import com.adapty.p007ui.internal.text.TagValueSource;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.ColorKt;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC14007yB2;
import p000.C1472WB;
import p000.C6548fC;
import p000.C8604zz;
import p000.InterfaceC1537XB;
import p000.InterfaceC9094Ie0;

@Metadata(m32049d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\t\u001a6\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162 \u0010\u001c\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018j\u0002`\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a!\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b#\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerElement;", "element", "Lkotlin/Function1;", "Lcom/adapty/ui/internal/store/Message;", "LTi2;", "dispatch", "Lh11;", "modifier", "WheelPickerContent", "(Lcom/adapty/ui/internal/ui/element/WheelPickerElement;Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V", "Lcom/adapty/ui/internal/utils/VisualValue;", "visualValue", "", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", ViewConfigurationMapper.ASSETS, "Lzz;", "resolveColorValue", "(Lcom/adapty/ui/internal/utils/VisualValue;Ljava/util/Map;LXB;I)Lzz;", "Lcom/adapty/ui/internal/text/StringId;", "stringId", "Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "item", "Lkotlin/Function2;", "Lcom/adapty/ui/internal/ui/element/BaseTextElement$Attributes;", "Lcom/adapty/ui/internal/text/StringWrapper;", "Lcom/adapty/ui/internal/ui/element/ResolveText;", "resolveTextFn", "resolveItemLabel", "(Lcom/adapty/ui/internal/text/StringId;Lcom/adapty/ui/internal/ui/element/WheelPickerItem;LIe0;LXB;I)Ljava/lang/String;", "", "itemValue", "bindingValue", "", "matchesValue", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WheelPickerElementKt {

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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void WheelPickerContent(com.adapty.p007ui.internal.p008ui.element.WheelPickerElement r29, kotlin.jvm.functions.Function1 r30, p000.InterfaceC11202h11 r31, p000.InterfaceC1537XB r32, int r33) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.WheelPickerElementKt.WheelPickerContent(com.adapty.ui.internal.ui.element.WheelPickerElement, kotlin.jvm.functions.Function1, h11, XB, int):void");
    }

    private static final boolean matchesValue(Object obj, Object obj2) {
        if (obj2 == null) {
            return false;
        }
        if (AbstractC10379bz0.m10859k(obj, obj2)) {
            return true;
        }
        return ((obj instanceof Number) && (obj2 instanceof Number)) ? ((Number) obj).doubleValue() == ((Number) obj2).doubleValue() : AbstractC10379bz0.m10859k(obj.toString(), obj2.toString());
    }

    private static final C8604zz resolveColorValue(VisualValue visualValue, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        AdaptyUI.FlowConfiguration.Asset.Color color;
        AdaptyUI.FlowConfiguration.Asset.Color color2;
        AdaptyUI.FlowConfiguration.Asset.Color color3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-1194482672);
        C8604zz c8604zz = null;
        if (visualValue == null) {
            c6548fC.m29367p(false);
            return null;
        }
        String resolve = AssetKt.resolve(visualValue.getSource(), c6548fC, 0);
        if (resolve == null) {
            c6548fC.m29367p(false);
            return null;
        }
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
        if (type == null) {
            c6548fC.m29367p(false);
            return null;
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i2 == 1) {
            c6548fC.m29338Z(-2006766439);
            boolean m29349f = c6548fC.m29349f(resolve);
            Object m29325L = c6548fC.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                C8604zz c8604zz2 = new C8604zz(AbstractC14007yB2.m36028e(ColorKt.parseColorInt(resolve)));
                c6548fC.m29358j0(c8604zz2);
                m29325L = c8604zz2;
            }
            long j = ((C8604zz) m29325L).f62156a;
            c6548fC.m29367p(false);
            c8604zz = new C8604zz(j);
        } else {
            if (i2 != 2) {
                c6548fC.m29338Z(-2006774128);
                c6548fC.m29367p(false);
                throw new NoWhenBranchMatchedException();
            }
            c6548fC.m29338Z(-2006766283);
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
            if (composite != null && (color3 = (AdaptyUI.FlowConfiguration.Asset.Color) composite.getMain()) != null) {
                c8604zz = new C8604zz(AbstractC14007yB2.m36028e(color3.getValue()));
            }
            c6548fC.m29367p(false);
        }
        c6548fC.m29367p(false);
        return c8604zz;
    }

    private static final String resolveItemLabel(StringId stringId, WheelPickerItem wheelPickerItem, InterfaceC9094Ie0 interfaceC9094Ie0, InterfaceC1537XB interfaceC1537XB, int i) {
        String plainString;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-228326204);
        StringId stringId2 = wheelPickerItem.getStringId();
        c6548fC.m29338Z(713412467);
        if (stringId2 instanceof StringId.Str) {
            StringId.Str str = (StringId.Str) stringId2;
            Map<String, TagValueSource> tagValues$adapty_ui_release = str.getTagValues$adapty_ui_release();
            LinkedHashMap m29450w0 = tagValues$adapty_ui_release != null ? AbstractC10949fW0.m29450w0(tagValues$adapty_ui_release) : new LinkedHashMap();
            m29450w0.put("VALUE", new TagValueSource.Literal(wheelPickerItem.getLabel(), null, 2, null));
            StringWrapper stringWrapper = (StringWrapper) interfaceC9094Ie0.invoke(new StringId.Str(str.getSource(), m29450w0), null, c6548fC, Integer.valueOf((i & 896) | 56));
            plainString = stringWrapper != null ? StringWrapperKt.toPlainString(stringWrapper) : null;
            c6548fC.m29367p(false);
            c6548fC.m29367p(false);
            return plainString;
        }
        c6548fC.m29367p(false);
        if (!(stringId instanceof StringId.Str)) {
            c6548fC.m29367p(false);
            return null;
        }
        StringId.Str str2 = (StringId.Str) stringId;
        Map<String, TagValueSource> tagValues$adapty_ui_release2 = str2.getTagValues$adapty_ui_release();
        LinkedHashMap m29450w02 = tagValues$adapty_ui_release2 != null ? AbstractC10949fW0.m29450w0(tagValues$adapty_ui_release2) : new LinkedHashMap();
        m29450w02.put("WHEEL_VALUE", new TagValueSource.Literal(wheelPickerItem.getLabel(), null, 2, null));
        StringWrapper stringWrapper2 = (StringWrapper) interfaceC9094Ie0.invoke(new StringId.Str(str2.getSource(), m29450w02), null, c6548fC, Integer.valueOf((i & 896) | 56));
        plainString = stringWrapper2 != null ? StringWrapperKt.toPlainString(stringWrapper2) : null;
        c6548fC.m29367p(false);
        return plainString;
    }
}
