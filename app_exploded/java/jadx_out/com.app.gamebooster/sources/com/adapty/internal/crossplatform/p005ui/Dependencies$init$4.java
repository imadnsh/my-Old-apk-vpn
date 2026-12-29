package com.adapty.internal.crossplatform.p005ui;

import com.adapty.internal.crossplatform.FileLocationTransformer;
import com.adapty.internal.crossplatform.SerializationHelper;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies$init$4 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FileLocationTransformer $transformFileLocation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Dependencies$init$4(FileLocationTransformer fileLocationTransformer) {
        super(0);
        this.$transformFileLocation = fileLocationTransformer;
    }

    @Override // p000.InterfaceC13254te0
    public final SerializationHelper invoke() {
        return new SerializationHelper(this.$transformFileLocation);
    }
}
