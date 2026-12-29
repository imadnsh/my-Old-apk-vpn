package p000;

import android.content.ClipData;
import android.media.MediaDrm;
import android.media.metrics.MediaMetricsManager;
import android.view.ContentInfo;

/* renamed from: RE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC1151RE {
    /* renamed from: n */
    public static /* bridge */ /* synthetic */ MediaDrm.PlaybackComponent m6298n(Object obj) {
        return (MediaDrm.PlaybackComponent) obj;
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ MediaMetricsManager m6300p(Object obj) {
        return (MediaMetricsManager) obj;
    }

    /* renamed from: q */
    public static /* synthetic */ ContentInfo.Builder m6301q(ClipData clipData, int i) {
        return new ContentInfo.Builder(clipData, i);
    }

    /* renamed from: r */
    public static /* bridge */ /* synthetic */ ContentInfo m6302r(Object obj) {
        return (ContentInfo) obj;
    }
}
