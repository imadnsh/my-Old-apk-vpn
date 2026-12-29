package p000;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.Topic;
import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.view.inputmethod.SelectGesture;

/* renamed from: qg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract /* synthetic */ class AbstractC12771qg0 {
    /* renamed from: f */
    public static /* synthetic */ GetTopicsRequest.Builder m33581f() {
        return new GetTopicsRequest.Builder();
    }

    /* renamed from: g */
    public static /* bridge */ /* synthetic */ Topic m33582g(Object obj) {
        return (Topic) obj;
    }

    /* renamed from: p */
    public static /* bridge */ /* synthetic */ boolean m33591p(Object obj) {
        return obj instanceof SelectGesture;
    }

    /* renamed from: t */
    public static /* synthetic */ Gainmap m33595t(Bitmap bitmap) {
        return new Gainmap(bitmap);
    }
}
