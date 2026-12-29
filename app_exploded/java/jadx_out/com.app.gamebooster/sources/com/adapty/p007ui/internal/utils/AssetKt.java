package com.adapty.p007ui.internal.utils;

import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.adapty.p007ui.internal.p008ui.attributes.ShapeKt;
import com.adapty.p007ui.internal.script.StateHandlerKt;
import com.adapty.p007ui.internal.utils.StringSource;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import p000.AbstractC0262Dz;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC14007yB2;
import p000.C1054Po;
import p000.C1472WB;
import p000.C6548fC;
import p000.InterfaceC1537XB;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a(\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u0002H\u0081\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0002H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\n*\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Filling;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/adapty/ui/internal/utils/VisualValue;", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "resolveAsset", "(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;", "LDz;", "resolveColorFilter", "(Lcom/adapty/ui/internal/utils/VisualValue;LXB;I)LDz;", "Lcom/adapty/ui/internal/utils/StringSource;", "", "resolve", "(Lcom/adapty/ui/internal/utils/StringSource;LXB;I)Ljava/lang/String;", "", "toBindingString", "(Ljava/lang/Object;)Ljava/lang/String;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AssetKt {

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = 176)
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

    /* JADX WARN: Multi-variable type inference failed */
    @InternalAdaptyApi
    public static final String resolve(StringSource stringSource, InterfaceC1537XB interfaceC1537XB, int i) {
        String bindingString;
        AbstractC10379bz0.m10865q(stringSource, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(-939307969);
        if (stringSource instanceof StringSource.Value) {
            bindingString = ((StringSource.Value) stringSource).getValue();
        } else {
            if (!(stringSource instanceof StringSource.Binding)) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj = StateHandlerKt.get(CompositionLocalUtilsKt.resolveState(c6548fC, 0), (Binding) stringSource, c6548fC, 0);
            bindingString = obj != null ? toBindingString(obj) : null;
        }
        c6548fC.m29367p(false);
        return bindingString;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.adapty.ui.AdaptyUI$FlowConfiguration$Asset, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    @InternalAdaptyApi
    public static final <T extends AdaptyUI.FlowConfiguration.Asset.Filling> AdaptyUI.FlowConfiguration.Asset.Composite<T> resolveAsset(VisualValue visualValue, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        AbstractC10379bz0.m10865q(visualValue, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        String m4591h = AbstractC0804Lz.m4591h(c6548fC, 903680242, visualValue, c6548fC, 0);
        ?? r1 = (AdaptyUI.FlowConfiguration.Asset.Composite<T>) null;
        AdaptyUI.FlowConfiguration.Asset.Composite<T> composite = r1;
        if (m4591h != null) {
            Iterator<T> it = visualValue.getOrderedTypes().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Boolean) ((VisualValue.Type) obj).getCondition().invoke(m4591h)).booleanValue()) {
                    break;
                }
            }
            VisualValue.Type type = (VisualValue.Type) obj;
            int i2 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            int i3 = 2;
            if (i2 == 1) {
                c6548fC.m29338Z(778861027);
                boolean m29349f = c6548fC.m29349f(m4591h);
                Object m29325L = c6548fC.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    new AdaptyUI.FlowConfiguration.Asset.Composite(new AdaptyUI.FlowConfiguration.Asset.Color(ColorKt.parseColorInt(m4591h), r1, i3, r1), r1, i3, r1).getMain();
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
                c6548fC.m29367p(false);
                composite = (AdaptyUI.FlowConfiguration.Asset.Composite) m29325L;
            } else if (i2 != 2) {
                c6548fC.m29338Z(-1625105397);
                c6548fC.m29367p(false);
                composite = r1;
            } else {
                Map m4598o = AbstractC0804Lz.m4598o(c6548fC, 778861199, c6548fC, 0, -1200797525);
                if (UtilsKt.getAsset(m4598o, m4591h, true, c6548fC, 392) != null) {
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
                if (UtilsKt.getAsset(m4598o, m4591h, false, c6548fC, 392) != null) {
                    AbstractC10379bz0.m10849c0();
                    throw null;
                }
                c6548fC.m29367p(false);
                c6548fC.m29367p(false);
                composite = r1;
            }
        }
        c6548fC.m29367p(false);
        return composite;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.adapty.ui.AdaptyUI$FlowConfiguration$Asset, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Dz] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    public static final AbstractC0262Dz resolveColorFilter(VisualValue visualValue, InterfaceC1537XB interfaceC1537XB, int i) {
        Object obj;
        Object obj2;
        AdaptyUI.FlowConfiguration.Asset.Composite composite;
        AdaptyUI.FlowConfiguration.Asset.Color color;
        AdaptyUI.FlowConfiguration.Asset.Color color2;
        boolean m29349f;
        Object m29325L;
        ComposeFill.Color composeFill;
        AbstractC10379bz0.m10865q(visualValue, "<this>");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        String m4591h = AbstractC0804Lz.m4591h(c6548fC, -115412919, visualValue, c6548fC, 0);
        ?? r1 = 0;
        r1 = 0;
        r1 = null;
        C1054Po c1054Po = null;
        if (m4591h != null) {
            Iterator it = visualValue.getOrderedTypes().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((Boolean) ((VisualValue.Type) obj).getCondition().invoke(m4591h)).booleanValue()) {
                    break;
                }
            }
            VisualValue.Type type = (VisualValue.Type) obj;
            int i2 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            Z81 z81 = C1472WB.f16785a;
            if (i2 != 1) {
                int i3 = 2;
                if (i2 != 2) {
                    c6548fC.m29338Z(-1213052828);
                    c6548fC.m29367p(false);
                } else {
                    c6548fC.m29338Z(1484889551);
                    boolean m10829L = AbstractC10379bz0.m10829L(c6548fC);
                    c6548fC.m29338Z(903680242);
                    String resolve = resolve(visualValue.getSource(), c6548fC, 0);
                    if (resolve != null) {
                        Iterator it2 = visualValue.getOrderedTypes().iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            if (((Boolean) ((VisualValue.Type) obj2).getCondition().invoke(resolve)).booleanValue()) {
                                break;
                            }
                        }
                        VisualValue.Type type2 = (VisualValue.Type) obj2;
                        int i4 = type2 != null ? WhenMappings.$EnumSwitchMapping$0[type2.ordinal()] : -1;
                        if (i4 == 1) {
                            c6548fC.m29338Z(778861027);
                            boolean m29349f2 = c6548fC.m29349f(resolve);
                            Object m29325L2 = c6548fC.m29325L();
                            if (m29349f2 || m29325L2 == z81) {
                                AdaptyUI.FlowConfiguration.Asset.Composite composite2 = new AdaptyUI.FlowConfiguration.Asset.Composite(new AdaptyUI.FlowConfiguration.Asset.Color(ColorKt.parseColorInt(resolve), r1, i3, r1), r1, i3, r1);
                                m29325L2 = composite2.getMain() instanceof AdaptyUI.FlowConfiguration.Asset.Color ? composite2 : null;
                                c6548fC.m29358j0(m29325L2);
                            }
                            composite = (AdaptyUI.FlowConfiguration.Asset.Composite) m29325L2;
                            c6548fC.m29367p(false);
                        } else if (i4 != 2) {
                            c6548fC.m29338Z(-1625105397);
                            c6548fC.m29367p(false);
                        } else {
                            Map m4598o = AbstractC0804Lz.m4598o(c6548fC, 778861199, c6548fC, 0, -1200797525);
                            AdaptyUI.FlowConfiguration.Asset asset = UtilsKt.getAsset(m4598o, resolve, true, c6548fC, 392);
                            if (asset != null) {
                                if (!(asset instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                    asset = null;
                                }
                                color = (AdaptyUI.FlowConfiguration.Asset.Color) asset;
                            } else {
                                color = null;
                            }
                            AdaptyUI.FlowConfiguration.Asset asset2 = UtilsKt.getAsset(m4598o, resolve, false, c6548fC, 392);
                            if (asset2 != null) {
                                if (!(asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Color)) {
                                    asset2 = null;
                                }
                                color2 = (AdaptyUI.FlowConfiguration.Asset.Color) asset2;
                            } else {
                                color2 = null;
                            }
                            composite = (color == null || color2 == null) ? color2 != null ? new AdaptyUI.FlowConfiguration.Asset.Composite(color2, r1, i3, r1) : null : new AdaptyUI.FlowConfiguration.Asset.Composite(color, color2);
                            c6548fC.m29367p(false);
                            c6548fC.m29367p(false);
                        }
                        c6548fC.m29367p(false);
                        m29349f = c6548fC.m29349f(Boolean.valueOf(m10829L));
                        m29325L = c6548fC.m29325L();
                        if (!m29349f || m29325L == z81) {
                            if (composite != null && (composeFill = ShapeKt.toComposeFill((AdaptyUI.FlowConfiguration.Asset.Composite<AdaptyUI.FlowConfiguration.Asset.Color>) composite)) != null) {
                                c1054Po = new C1054Po(composeFill.getColor(), 5);
                            }
                            c6548fC.m29358j0(c1054Po);
                            m29325L = c1054Po;
                        }
                        c6548fC.m29367p(false);
                        r1 = (AbstractC0262Dz) m29325L;
                    }
                    composite = null;
                    c6548fC.m29367p(false);
                    m29349f = c6548fC.m29349f(Boolean.valueOf(m10829L));
                    m29325L = c6548fC.m29325L();
                    if (!m29349f) {
                    }
                    if (composite != null) {
                        c1054Po = new C1054Po(composeFill.getColor(), 5);
                    }
                    c6548fC.m29358j0(c1054Po);
                    m29325L = c1054Po;
                    c6548fC.m29367p(false);
                    r1 = (AbstractC0262Dz) m29325L;
                }
            } else {
                c6548fC.m29338Z(1484889416);
                boolean m29349f3 = c6548fC.m29349f(m4591h);
                Object m29325L3 = c6548fC.m29325L();
                if (m29349f3 || m29325L3 == z81) {
                    C1054Po c1054Po2 = new C1054Po(AbstractC14007yB2.m36028e(ColorKt.parseColorInt(m4591h)), 5);
                    c6548fC.m29358j0(c1054Po2);
                    m29325L3 = c1054Po2;
                }
                c6548fC.m29367p(false);
                r1 = (AbstractC0262Dz) m29325L3;
            }
        }
        c6548fC.m29367p(false);
        return r1;
    }

    private static final String toBindingString(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            double doubleValue = ((Number) obj).doubleValue();
            long j = (long) doubleValue;
            return doubleValue == ((double) j) ? String.valueOf(j) : String.valueOf(doubleValue);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        return null;
    }
}
