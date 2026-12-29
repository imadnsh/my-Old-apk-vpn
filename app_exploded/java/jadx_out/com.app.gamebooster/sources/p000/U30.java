package p000;

import androidx.media3.common.util.Clock;
import androidx.media3.exoplayer.ExoPlayer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class U30 implements InterfaceC8824De0 {

    /* renamed from: a */
    public final /* synthetic */ int f15156a;

    /* renamed from: b */
    public final /* synthetic */ Object f15157b;

    public /* synthetic */ U30(Object obj, int i) {
        this.f15156a = i;
        this.f15157b = obj;
    }

    @Override // p000.InterfaceC8824De0
    public final Object apply(Object obj) {
        InterfaceC0601J7 lambda$setAnalyticsCollector$21;
        InterfaceC0601J7 lambda$new$13;
        switch (this.f15156a) {
            case 0:
                lambda$setAnalyticsCollector$21 = ExoPlayer.Builder.lambda$setAnalyticsCollector$21((InterfaceC0601J7) this.f15157b, (Clock) obj);
                return lambda$setAnalyticsCollector$21;
            case 1:
                lambda$new$13 = ExoPlayer.Builder.lambda$new$13((InterfaceC0601J7) this.f15157b, (Clock) obj);
                return lambda$new$13;
            default:
                Pc2 pc2 = (Pc2) obj;
                ((C9362Nd0) this.f15157b).getClass();
                return pc2;
        }
    }
}
