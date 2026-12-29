package p000;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import androidx.media3.common.Format;
import androidx.media3.common.audio.AudioProcessingPipeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.AudioSink$InitializationException;

/* renamed from: fN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6559fN {

    /* renamed from: a */
    public final Format f44919a;

    /* renamed from: b */
    public final int f44920b;

    /* renamed from: c */
    public final int f44921c;

    /* renamed from: d */
    public final int f44922d;

    /* renamed from: e */
    public final int f44923e;

    /* renamed from: f */
    public final int f44924f;

    /* renamed from: g */
    public final int f44925g;

    /* renamed from: h */
    public final int f44926h;

    /* renamed from: i */
    public final AudioProcessingPipeline f44927i;

    /* renamed from: j */
    public final boolean f44928j;

    /* renamed from: k */
    public final boolean f44929k;

    /* renamed from: l */
    public final boolean f44930l;

    public C6559fN(Format format, int i, int i2, int i3, int i4, int i5, int i6, int i7, AudioProcessingPipeline audioProcessingPipeline, boolean z, boolean z2, boolean z3) {
        this.f44919a = format;
        this.f44920b = i;
        this.f44921c = i2;
        this.f44922d = i3;
        this.f44923e = i4;
        this.f44924f = i5;
        this.f44925g = i6;
        this.f44926h = i7;
        this.f44927i = audioProcessingPipeline;
        this.f44928j = z;
        this.f44929k = z2;
        this.f44930l = z3;
    }

    /* renamed from: c */
    public static AudioAttributes m29421c(androidx.media3.common.AudioAttributes audioAttributes, boolean z) {
        return z ? new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build() : audioAttributes.getAudioAttributesV21().audioAttributes;
    }

    /* renamed from: a */
    public final AudioTrack m29422a(androidx.media3.common.AudioAttributes audioAttributes, int i) {
        int i2 = this.f44921c;
        try {
            AudioTrack m29423b = m29423b(audioAttributes, i);
            int state = m29423b.getState();
            if (state == 1) {
                return m29423b;
            }
            try {
                m29423b.release();
            } catch (Exception unused) {
            }
            throw new AudioSink$InitializationException(state, this.f44923e, this.f44924f, this.f44926h, this.f44919a, i2 == 1, null);
        } catch (IllegalArgumentException | UnsupportedOperationException e) {
            throw new AudioSink$InitializationException(0, this.f44923e, this.f44924f, this.f44926h, this.f44919a, i2 == 1, e);
        }
    }

    /* renamed from: b */
    public final AudioTrack m29423b(androidx.media3.common.AudioAttributes audioAttributes, int i) {
        AudioTrack.Builder offloadedPlayback;
        int i2 = Util.SDK_INT;
        boolean z = this.f44930l;
        int i3 = this.f44925g;
        int i4 = this.f44924f;
        int i5 = this.f44923e;
        if (i2 >= 29) {
            offloadedPlayback = new AudioTrack.Builder().setAudioAttributes(m29421c(audioAttributes, z)).setAudioFormat(Util.getAudioFormat(i5, i4, i3)).setTransferMode(1).setBufferSizeInBytes(this.f44926h).setSessionId(i).setOffloadedPlayback(this.f44921c == 1);
            return offloadedPlayback.build();
        }
        if (i2 >= 21) {
            return new AudioTrack(m29421c(audioAttributes, z), Util.getAudioFormat(i5, i4, i3), this.f44926h, 1, i);
        }
        int streamTypeForAudioUsage = Util.getStreamTypeForAudioUsage(audioAttributes.usage);
        if (i == 0) {
            return new AudioTrack(streamTypeForAudioUsage, this.f44923e, this.f44924f, this.f44925g, this.f44926h, 1);
        }
        return new AudioTrack(streamTypeForAudioUsage, this.f44923e, this.f44924f, this.f44925g, this.f44926h, 1, i);
    }
}
