package com.adapty.internal.utils;

import android.content.Context;
import android.content.res.AssetManager;
import com.adapty.utils.FileLocation;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Ljava/io/InputStream;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FallbackPaywallRetriever$getUiSchema$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ FileLocation $source;
    final /* synthetic */ FallbackPaywallRetriever this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FallbackPaywallRetriever$getUiSchema$2(FallbackPaywallRetriever fallbackPaywallRetriever, FileLocation fileLocation) {
        super(0);
        this.this$0 = fallbackPaywallRetriever;
        this.$source = fileLocation;
    }

    @Override // p000.InterfaceC13254te0
    public final InputStream invoke() {
        Context context;
        context = this.this$0.appContext;
        AssetManager assets = context.getAssets();
        if (assets != null) {
            return assets.open(((FileLocation.Asset) this.$source).getRelativePath());
        }
        return null;
    }
}
