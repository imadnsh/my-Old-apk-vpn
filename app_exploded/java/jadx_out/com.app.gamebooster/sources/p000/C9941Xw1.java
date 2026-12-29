package p000;

import com.facebook.react.bridge.Promise;
import com.onesignal.rnonesignalandroid.RNOneSignal;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.C7023t0;
import java.io.File;
import java.util.function.Consumer;

/* renamed from: Xw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C9941Xw1 implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ int f18134a;

    /* renamed from: b */
    public final /* synthetic */ Object f18135b;

    public /* synthetic */ C9941Xw1(Object obj, int i) {
        this.f18134a = i;
        this.f18135b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18134a) {
            case 0:
                RNOneSignal.lambda$requestNotificationPermission$0((Promise) this.f18135b, (C0408GF) obj);
                break;
            default:
                C7023t0 c7023t0 = (C7023t0) this.f18135b;
                File file = (File) obj;
                c7023t0.getClass();
                if (file != null && !file.delete()) {
                    c7023t0.f48226a.mo30505i(EnumC7361t2.WARNING, "Failed to delete late Perfetto trace file %s", file.getPath());
                    break;
                }
                break;
        }
    }
}
