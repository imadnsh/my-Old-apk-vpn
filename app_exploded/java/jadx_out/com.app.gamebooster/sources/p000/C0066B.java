package p000;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.LongSupplier;

/* renamed from: B */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C0066B implements LongSupplier {
    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        return ThreadLocalRandom.current().nextLong();
    }
}
