package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.O21;
import p000.P21;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: a */
    public int f21490a;

    /* renamed from: b */
    public final LinkedHashMap f21491b = new LinkedHashMap();

    /* renamed from: c */
    public final P21 f21492c = new P21(this);

    /* renamed from: d */
    public final O21 f21493d = new O21(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC10379bz0.m10865q(intent, "intent");
        return this.f21493d;
    }
}
