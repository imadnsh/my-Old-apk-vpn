package p000;

import android.content.Context;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoGraph;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: AC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0014AC implements PreviewingVideoGraph.Factory {

    /* renamed from: a */
    public final VideoFrameProcessor.Factory f106a;

    public C0014AC(VideoFrameProcessor.Factory factory) {
        this.f106a = factory;
    }

    @Override // androidx.media3.common.PreviewingVideoGraph.Factory
    public final PreviewingVideoGraph create(Context context, ColorInfo colorInfo, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List list, long j) {
        try {
            return ((PreviewingVideoGraph.Factory) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor.Factory.class).newInstance(this.f106a)).create(context, colorInfo, debugViewProvider, listener, executor, list, j);
        } catch (Exception e) {
            throw VideoFrameProcessingException.from(e);
        }
    }
}
