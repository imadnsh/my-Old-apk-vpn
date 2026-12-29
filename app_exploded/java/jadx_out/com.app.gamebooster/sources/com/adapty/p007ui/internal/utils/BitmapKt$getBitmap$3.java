package com.adapty.p007ui.internal.utils;

import android.content.ContentResolver;
import android.content.Context;
import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.io.InputStream;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "Ljava/io/InputStream;", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BitmapKt$getBitmap$3 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ Context $context;
    final /* synthetic */ AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri $source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BitmapKt$getBitmap$3(Context context, AdaptyUI.FlowConfiguration.Asset.Image.Source.Uri uri) {
        super(0);
        this.$context = context;
        this.$source = uri;
    }

    @Override // p000.InterfaceC13254te0
    public final InputStream invoke() {
        ContentResolver contentResolver = this.$context.getContentResolver();
        if (contentResolver != null) {
            return contentResolver.openInputStream(this.$source.getUri());
        }
        return null;
    }
}
