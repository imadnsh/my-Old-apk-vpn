package p000;

import android.content.Context;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.VideoFrameProcessor;
import java.util.concurrent.Executor;

/* renamed from: zC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8554zC implements VideoFrameProcessor.Factory {

    /* renamed from: a */
    public static final InterfaceC11861l32 f61715a = AbstractC1676ZI.m8910J(new C8486yC(0));

    @Override // androidx.media3.common.VideoFrameProcessor.Factory
    public final VideoFrameProcessor create(Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, boolean z, Executor executor, VideoFrameProcessor.Listener listener) {
        return ((VideoFrameProcessor.Factory) f61715a.get()).create(context, debugViewProvider, colorInfo, z, executor, listener);
    }
}
