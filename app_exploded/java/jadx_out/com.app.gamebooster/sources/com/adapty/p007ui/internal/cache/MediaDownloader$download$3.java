package com.adapty.p007ui.internal.cache;

import com.vungle.ads.internal.protos.Sdk;
import java.net.HttpURLConnection;
import kotlin.Metadata;
import p000.AbstractC13814x12;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32049d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m32050d2 = {"<anonymous>", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MediaDownloader$download$3 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ HttpURLConnection $connection;
    final /* synthetic */ String $url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDownloader$download$3(String str, HttpURLConnection httpURLConnection) {
        super(0);
        this.$url = str;
        this.$connection = httpURLConnection;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return "UI v4.0.2: #AdaptyMediaCache# downloading media \"..." + AbstractC13814x12.m35626l1(10, this.$url) + "\" failed: code " + this.$connection.getResponseCode();
    }
}
