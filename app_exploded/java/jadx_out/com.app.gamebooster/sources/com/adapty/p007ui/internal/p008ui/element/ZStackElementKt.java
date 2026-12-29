package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.p008ui.attributes.DimSpec;
import com.adapty.p007ui.internal.p008ui.attributes.MainAxisBehaviour;
import com.adapty.p007ui.internal.p008ui.attributes.PageSize;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, m32050d2 = {"isHeightGreedy", "", "Lcom/adapty/ui/internal/ui/element/UIElement;", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZStackElementKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isHeightGreedy(UIElement uIElement) {
        DimSpec heightSpec$adapty_ui_release = uIElement.getBaseProps().getHeightSpec$adapty_ui_release();
        if (heightSpec$adapty_ui_release instanceof DimSpec.Specified ? true : heightSpec$adapty_ui_release instanceof DimSpec.Shrink) {
            return false;
        }
        if (heightSpec$adapty_ui_release instanceof DimSpec.FillMax) {
            return true;
        }
        if (heightSpec$adapty_ui_release instanceof DimSpec.Min) {
            return ((DimSpec.Min) heightSpec$adapty_ui_release).getMaxValue() == null;
        }
        if (uIElement instanceof PagerElement) {
            return ((PagerElement) uIElement).getPageHeight() instanceof PageSize.PageFraction;
        }
        if (uIElement instanceof ColumnElement) {
            MainAxisBehaviour height = ((ColumnElement) uIElement).getHeight();
            if (height == null) {
                height = MainAxisBehaviour.FILL;
            }
            return height == MainAxisBehaviour.FILL;
        }
        if (uIElement instanceof RowElement) {
            return false;
        }
        if (uIElement instanceof ImageElement) {
            return ((ImageElement) uIElement).getAspectRatio() != AspectRatio.FIT;
        }
        if (uIElement instanceof SingleContainer) {
            return isHeightGreedy(((SingleContainer) uIElement).getContent());
        }
        if (uIElement instanceof MultiContainer) {
            List<? extends UIElement> content = ((MultiContainer) uIElement).getContent();
            if ((content instanceof Collection) && content.isEmpty()) {
                return false;
            }
            Iterator<T> it = content.iterator();
            while (it.hasNext()) {
                if (isHeightGreedy((UIElement) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
