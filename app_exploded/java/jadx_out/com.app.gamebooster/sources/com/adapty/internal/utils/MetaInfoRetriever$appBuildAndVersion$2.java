package com.adapty.internal.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, m32050d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class MetaInfoRetriever$appBuildAndVersion$2 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ MetaInfoRetriever this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaInfoRetriever$appBuildAndVersion$2(MetaInfoRetriever metaInfoRetriever) {
        super(0);
        this.this$0 = metaInfoRetriever;
    }

    @Override // p000.InterfaceC13254te0
    public final Pair<String, String> invoke() {
        Context context;
        String valueOf;
        long longVersionCode;
        context = this.this$0.appContext;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(this.this$0.getApplicationId(), 0);
        if (Build.VERSION.SDK_INT >= 28) {
            longVersionCode = packageInfo.getLongVersionCode();
            valueOf = String.valueOf(longVersionCode);
        } else {
            valueOf = String.valueOf(packageInfo.versionCode);
        }
        return new Pair<>(valueOf, packageInfo.versionName);
    }
}
