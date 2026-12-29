package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.text.StringId;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/element/WheelPickerItem;", "", "value", "label", "", "stringId", "Lcom/adapty/ui/internal/text/StringId;", "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/ui/internal/text/StringId;)V", "getLabel", "()Ljava/lang/String;", "getStringId", "()Lcom/adapty/ui/internal/text/StringId;", "getValue", "()Ljava/lang/Object;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class WheelPickerItem {
    private final String label;
    private final StringId stringId;
    private final Object value;

    public WheelPickerItem(Object obj, String str, StringId stringId) {
        AbstractC10379bz0.m10865q(obj, "value");
        AbstractC10379bz0.m10865q(str, "label");
        this.value = obj;
        this.label = str;
        this.stringId = stringId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final StringId getStringId() {
        return this.stringId;
    }

    public final Object getValue() {
        return this.value;
    }

    public /* synthetic */ WheelPickerItem(Object obj, String str, StringId stringId, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, str, (i & 4) != 0 ? null : stringId);
    }
}
