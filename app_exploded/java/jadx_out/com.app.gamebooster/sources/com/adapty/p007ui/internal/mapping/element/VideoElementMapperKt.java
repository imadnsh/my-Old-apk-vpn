package com.adapty.p007ui.internal.mapping.element;

import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.mapping.attributes.CommonAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.attributes.InteractiveAttributeMappingKt;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.element.Action;
import com.adapty.p007ui.internal.p008ui.element.BaseProps;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.adapty.p007ui.internal.p008ui.element.VideoElement;
import com.adapty.p007ui.internal.utils.VisualValue;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12994s00;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006H\u0007¨\u0006\u0007"}, m32050d2 = {"toVideoElement", "Lcom/adapty/ui/internal/ui/element/UIElement;", "", ViewConfigurationMapper.ASSETS, "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "adapty-ui-video_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VideoElementMapperKt {
    @InternalAdaptyApi
    public static final UIElement toVideoElement(Map<?, ?> map, Map<String, ? extends AdaptyUI.FlowConfiguration.Asset> map2) {
        VisualValue assetVisualValue;
        List m7483R;
        Action action;
        AbstractC10379bz0.m10865q(map, "<this>");
        AbstractC10379bz0.m10865q(map2, ViewConfigurationMapper.ASSETS);
        Object obj = map.get("asset_id");
        if (obj == null || (assetVisualValue = CommonAttributeMappingKt.toAssetVisualValue(obj)) == null) {
            throw LibraryGroupInternalsKt.adaptyError$default(null, "asset_id in Video must not be empty", AdaptyErrorCode.DECODING_FAILED, 1, null);
        }
        AspectRatio aspectRatio = CommonAttributeMappingKt.toAspectRatio(map.get("aspect"));
        Object obj2 = map.get("action");
        Iterable iterable = obj2 instanceof Iterable ? (Iterable) obj2 : null;
        if (iterable != null) {
            m7483R = new ArrayList();
            for (Object obj3 : iterable) {
                Map map3 = obj3 instanceof Map ? (Map) obj3 : null;
                Action action2 = map3 != null ? InteractiveAttributeMappingKt.toAction(map3) : null;
                if (action2 != null) {
                    m7483R.add(action2);
                }
            }
        } else {
            Object obj4 = map.get("action");
            Map map4 = obj4 instanceof Map ? (Map) obj4 : null;
            m7483R = (map4 == null || (action = InteractiveAttributeMappingKt.toAction(map4)) == null) ? null : Uv2.m7483R(action);
            if (m7483R == null) {
                m7483R = C12994s00.f56619a;
            }
        }
        List list = m7483R;
        BaseProps extractBaseProps = BaseUIElementMappingKt.extractBaseProps(map);
        Object obj5 = map.get("loop");
        Boolean bool = obj5 instanceof Boolean ? (Boolean) obj5 : null;
        return new VideoElement(assetVisualValue, aspectRatio, bool != null ? bool.booleanValue() : true, list, extractBaseProps);
    }
}
