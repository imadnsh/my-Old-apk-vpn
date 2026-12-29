package com.adapty.p007ui.internal.text;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C14284zw0;
import p000.C8380wd;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/text/AnnotatedStr;", "", "Lwd;", "value", "", "", "Lzw0;", "inlineContent", "<init>", "(Lwd;Ljava/util/Map;)V", "Lwd;", "getValue", "()Lwd;", "Ljava/util/Map;", "getInlineContent", "()Ljava/util/Map;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AnnotatedStr {
    private final Map<String, C14284zw0> inlineContent;
    private final C8380wd value;

    public AnnotatedStr(C8380wd c8380wd, Map<String, C14284zw0> map) {
        AbstractC10379bz0.m10865q(c8380wd, "value");
        AbstractC10379bz0.m10865q(map, "inlineContent");
        this.value = c8380wd;
        this.inlineContent = map;
    }

    public final Map<String, C14284zw0> getInlineContent() {
        return this.inlineContent;
    }

    public final C8380wd getValue() {
        return this.value;
    }
}
