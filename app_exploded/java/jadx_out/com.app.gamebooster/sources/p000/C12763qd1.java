package p000;

import android.graphics.Bitmap;
import androidx.media3.p004ui.PlayerView;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: qd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C12763qd1 implements InvocationHandler {

    /* renamed from: a */
    public final /* synthetic */ int f55694a;

    /* renamed from: b */
    public final /* synthetic */ Object f55695b;

    public /* synthetic */ C12763qd1(Object obj, int i) {
        this.f55694a = i;
        this.f55695b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object tapjoyPlacementListener$lambda$5;
        int i = this.f55694a;
        Object obj2 = this.f55695b;
        switch (i) {
            case 0:
                tapjoyPlacementListener$lambda$5 = OfferwallAdapterBridge.tapjoyPlacementListener$lambda$5((OfferwallAdapterBridge) obj2, obj, method, objArr);
                return tapjoyPlacementListener$lambda$5;
            default:
                PlayerView playerView = (PlayerView) obj2;
                int i2 = PlayerView.f21267H;
                if (!method.getName().equals("onImageAvailable")) {
                    return null;
                }
                playerView.f21289o.post(new RunnableC10383c01(14, playerView, (Bitmap) objArr[1]));
                return null;
        }
    }
}
