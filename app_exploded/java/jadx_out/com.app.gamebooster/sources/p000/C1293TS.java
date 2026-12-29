package p000;

import com.unity3d.ads.adplayer.DisplayRecoverer;
import kotlin.jvm.functions.Function1;

/* renamed from: TS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1293TS extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ long f14717i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1293TS(long j) {
        super(1);
        this.f14717i = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.f14717i - ((Number) obj).longValue() > DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS);
    }
}
