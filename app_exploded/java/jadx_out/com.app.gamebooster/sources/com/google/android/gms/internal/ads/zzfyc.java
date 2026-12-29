package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Objects;
import p000.AbstractC14002yA0;
import p000.C12969rr2;
import p000.Lr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfyc implements Lr2 {
    final /* synthetic */ zzfyd zza;

    public zzfyc(zzfyd zzfydVar) {
        Objects.requireNonNull(zzfydVar);
        this.zza = zzfydVar;
    }

    @Override // p000.Lr2
    public final void onPostMessage(WebView webView, C12969rr2 c12969rr2, Uri uri, boolean z, AbstractC14002yA0 abstractC14002yA0) {
        this.zza.zzc(c12969rr2.m33967a());
    }
}
