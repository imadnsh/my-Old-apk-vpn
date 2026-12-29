package p000;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface JX0 {
    /* renamed from: a */
    void mo3805a(int i, C0611JH c0611jh, long j, int i2);

    /* renamed from: b */
    void mo3806b(Bundle bundle);

    /* renamed from: c */
    void mo3807c(int i, int i2, int i3, long j);

    /* renamed from: d */
    default boolean mo3808d(SX0 sx0) {
        return false;
    }

    /* renamed from: e */
    MediaFormat mo3809e();

    /* renamed from: f */
    void mo3810f(C10627dY0 c10627dY0, Handler handler);

    void flush();

    /* renamed from: g */
    ByteBuffer mo3811g(int i);

    /* renamed from: h */
    void mo3812h(Surface surface);

    /* renamed from: i */
    void mo3813i(int i, long j);

    /* renamed from: j */
    int mo3814j();

    /* renamed from: k */
    int mo3815k(MediaCodec.BufferInfo bufferInfo);

    /* renamed from: l */
    void mo3816l(int i, boolean z);

    /* renamed from: m */
    ByteBuffer mo3817m(int i);

    void release();

    void setVideoScalingMode(int i);
}
