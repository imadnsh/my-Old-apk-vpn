package p000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.util.Range;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.android.replay.C7115y;
import io.sentry.android.replay.ViewTreeObserverOnDrawListenerC7114x;
import io.sentry.android.replay.screenshot.C7083c;
import io.sentry.android.replay.util.C7096d;
import io.sentry.android.replay.video.C7103a;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Hu2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ int f6080i;

    /* renamed from: j */
    public final /* synthetic */ Object f6081j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Hu2(Object obj, int i) {
        super(0);
        this.f6080i = i;
        this.f6081j = obj;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f6080i) {
            case 0:
                return new AbstractC8355wE[((InterfaceC13999y90[]) this.f6081j).length];
            case 1:
                ((ViewTreeObserverOnDrawListenerC7114x) this.f6081j).f48565d.set(true);
                return Ti2.f14964a;
            case 2:
                Matrix matrix = new Matrix();
                C7115y c7115y = ((C7083c) this.f6081j).f48467d;
                matrix.preScale(c7115y.f48569c, c7115y.f48570d);
                return matrix;
            case 3:
                return new Canvas((Bitmap) ((C7096d) this.f6081j).f48520a.getValue());
            default:
                C6773ig c6773ig = (C6773ig) this.f6081j;
                C7103a c7103a = (C7103a) c6773ig.f47236b;
                C6864U2 c6864u2 = (C6864U2) c6773ig.f47235a;
                String str = c7103a.f48537f;
                int i = c7103a.f48536e;
                try {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodec) c6773ig.f47238d).getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
                    if (videoCapabilities != null && !videoCapabilities.getBitrateRange().contains((Range<Integer>) Integer.valueOf(i))) {
                        c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "Encoder doesn't support the provided bitRate: " + i + ", the value will be clamped to the closest one", new Object[0]);
                        Integer clamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i));
                        AbstractC10379bz0.m10864p(clamp, "clamp(...)");
                        i = clamp.intValue();
                    }
                } catch (Throwable th) {
                    c6864u2.getLogger().mo30504f(EnumC7361t2.DEBUG, "Could not retrieve MediaCodec info", th);
                }
                MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str, c7103a.f48533b, c7103a.f48534c);
                AbstractC10379bz0.m10864p(createVideoFormat, "createVideoFormat(...)");
                createVideoFormat.setInteger("color-format", 2130708361);
                createVideoFormat.setInteger("bitrate", i);
                createVideoFormat.setFloat("frame-rate", c7103a.f48535d);
                createVideoFormat.setInteger("i-frame-interval", 6);
                return createVideoFormat;
        }
    }
}
