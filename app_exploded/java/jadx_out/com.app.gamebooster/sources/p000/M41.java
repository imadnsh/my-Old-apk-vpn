package p000;

import android.app.DownloadManager;
import com.app.gamebooster.turbomodule.apkupdater.NativeApkUpdaterModule;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.capture.AbstractC7052c;
import io.sentry.android.replay.capture.C7054e;
import io.sentry.protocol.C7307w;
import java.io.Serializable;
import java.util.Date;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class M41 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f9153a = 1;

    /* renamed from: b */
    public final /* synthetic */ long f9154b;

    /* renamed from: c */
    public final /* synthetic */ Object f9155c;

    /* renamed from: d */
    public final /* synthetic */ Serializable f9156d;

    /* renamed from: e */
    public final /* synthetic */ Object f9157e;

    /* renamed from: f */
    public final /* synthetic */ Object f9158f;

    /* renamed from: g */
    public final /* synthetic */ Object f9159g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ M41(C7054e c7054e, long j, Date date, C7307w c7307w, C7115y c7115y, Function1 function1) {
        this.f9155c = c7054e;
        this.f9154b = j;
        this.f9156d = date;
        this.f9157e = c7307w;
        this.f9158f = c7115y;
        this.f9159g = (EI0) function1;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [EI0, kotlin.jvm.functions.Function1] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9153a) {
            case 0:
                NativeApkUpdaterModule.schedulePoll$lambda$22((AtomicBoolean) this.f9155c, (AtomicReference) this.f9156d, (DownloadManager) this.f9157e, this.f9154b, (C6748iG) this.f9158f, (NativeApkUpdaterModule) this.f9159g);
                break;
            default:
                C7054e c7054e = (C7054e) this.f9155c;
                Date date = (Date) this.f9156d;
                C7307w c7307w = (C7307w) this.f9157e;
                C7115y c7115y = (C7115y) this.f9158f;
                ((EI0) this.f9159g).invoke(AbstractC7052c.m30914g(c7054e, this.f9154b, date, c7307w, c7054e.m30918i(), c7115y.f48568b, c7115y.f48567a, c7115y.f48571e, c7115y.f48572f));
                break;
        }
    }

    public /* synthetic */ M41(AtomicBoolean atomicBoolean, AtomicReference atomicReference, DownloadManager downloadManager, long j, C6748iG c6748iG, NativeApkUpdaterModule nativeApkUpdaterModule) {
        this.f9155c = atomicBoolean;
        this.f9156d = atomicReference;
        this.f9157e = downloadManager;
        this.f9154b = j;
        this.f9158f = c6748iG;
        this.f9159g = nativeApkUpdaterModule;
    }
}
