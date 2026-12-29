package androidx.media3.exoplayer.audio;

import androidx.media3.common.Format;
import androidx.media3.common.audio.AudioProcessor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AudioSink$ConfigurationException extends Exception {

    /* renamed from: a */
    public final Format f21199a;

    public AudioSink$ConfigurationException(AudioProcessor.UnhandledAudioFormatException unhandledAudioFormatException, Format format) {
        super(unhandledAudioFormatException);
        this.f21199a = format;
    }

    public AudioSink$ConfigurationException(String str, Format format) {
        super(str);
        this.f21199a = format;
    }
}
