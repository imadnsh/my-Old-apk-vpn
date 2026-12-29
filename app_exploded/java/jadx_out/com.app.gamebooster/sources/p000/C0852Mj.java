package p000;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: Mj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0852Mj {

    /* renamed from: a */
    public final AudioManager f9573a;

    /* renamed from: b */
    public final C0721Kj f9574b;

    /* renamed from: c */
    public InterfaceC0787Lj f9575c;

    /* renamed from: d */
    public AudioAttributes f9576d;

    /* renamed from: f */
    public int f9578f;

    /* renamed from: h */
    public AudioFocusRequest f9580h;

    /* renamed from: g */
    public float f9579g = 1.0f;

    /* renamed from: e */
    public int f9577e = 0;

    public C0852Mj(Context context, Handler handler, InterfaceC0787Lj interfaceC0787Lj) {
        this.f9573a = (AudioManager) Assertions.checkNotNull((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f9575c = interfaceC0787Lj;
        this.f9574b = new C0721Kj(this, handler);
    }

    /* renamed from: a */
    public final void m4768a() {
        int i = this.f9577e;
        if (i == 1 || i == 0) {
            return;
        }
        int i2 = Util.SDK_INT;
        AudioManager audioManager = this.f9573a;
        if (i2 < 26) {
            audioManager.abandonAudioFocus(this.f9574b);
            return;
        }
        AudioFocusRequest audioFocusRequest = this.f9580h;
        if (audioFocusRequest != null) {
            audioManager.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        if (r7.contentType == 1) goto L13;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m4769b(androidx.media3.common.AudioAttributes r7) {
        /*
            r6 = this;
            androidx.media3.common.AudioAttributes r0 = r6.f9576d
            boolean r0 = androidx.media3.common.util.Util.areEqual(r0, r7)
            if (r0 != 0) goto L49
            r6.f9576d = r7
            r0 = 0
            r1 = 1
            if (r7 != 0) goto L10
        Le:
            r3 = r0
            goto L3d
        L10:
            int r2 = r7.usage
            r3 = 3
            r4 = 2
            java.lang.String r5 = "AudioFocusManager"
            switch(r2) {
                case 0: goto L37;
                case 1: goto L35;
                case 2: goto L33;
                case 3: goto Le;
                case 4: goto L33;
                case 5: goto L3d;
                case 6: goto L3d;
                case 7: goto L3d;
                case 8: goto L3d;
                case 9: goto L3d;
                case 10: goto L3d;
                case 11: goto L2f;
                case 12: goto L3d;
                case 13: goto L3d;
                case 14: goto L35;
                case 15: goto L19;
                case 16: goto L2d;
                default: goto L19;
            }
        L19:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unidentified audio usage: "
            r2.<init>(r3)
            int r7 = r7.usage
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            androidx.media3.common.util.Log.m10132w(r5, r7)
            goto Le
        L2d:
            r3 = 4
            goto L3d
        L2f:
            int r7 = r7.contentType
            if (r7 != r1) goto L3d
        L33:
            r3 = r4
            goto L3d
        L35:
            r3 = r1
            goto L3d
        L37:
            java.lang.String r7 = "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default."
            androidx.media3.common.util.Log.m10132w(r5, r7)
            goto L35
        L3d:
            r6.f9578f = r3
            if (r3 == r1) goto L43
            if (r3 != 0) goto L44
        L43:
            r0 = r1
        L44:
            java.lang.String r7 = "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME."
            androidx.media3.common.util.Assertions.checkArgument(r0, r7)
        L49:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0852Mj.m4769b(androidx.media3.common.AudioAttributes):void");
    }

    /* renamed from: c */
    public final void m4770c(int i) {
        if (this.f9577e == i) {
            return;
        }
        this.f9577e = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.f9579g == f) {
            return;
        }
        this.f9579g = f;
        InterfaceC0787Lj interfaceC0787Lj = this.f9575c;
        if (interfaceC0787Lj != null) {
            interfaceC0787Lj.setVolumeMultiplier(f);
        }
    }

    /* renamed from: d */
    public final int m4771d(int i, boolean z) {
        int requestAudioFocus;
        boolean z2 = false;
        if (i == 1 || this.f9578f != 1) {
            m4768a();
            m4770c(0);
            return 1;
        }
        if (!z) {
            int i2 = this.f9577e;
            if (i2 == 1) {
                return -1;
            }
            if (i2 == 3) {
                return 0;
            }
        } else if (this.f9577e != 2) {
            int i3 = Util.SDK_INT;
            AudioManager audioManager = this.f9573a;
            C0721Kj c0721Kj = this.f9574b;
            if (i3 >= 26) {
                AudioFocusRequest audioFocusRequest = this.f9580h;
                if (audioFocusRequest == null) {
                    AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f9578f) : new AudioFocusRequest.Builder(this.f9580h);
                    AudioAttributes audioAttributes = this.f9576d;
                    if (audioAttributes != null && audioAttributes.contentType == 1) {
                        z2 = true;
                    }
                    this.f9580h = builder.setAudioAttributes(((AudioAttributes) Assertions.checkNotNull(audioAttributes)).getAudioAttributesV21().audioAttributes).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(c0721Kj).build();
                }
                requestAudioFocus = audioManager.requestAudioFocus(this.f9580h);
            } else {
                requestAudioFocus = audioManager.requestAudioFocus(c0721Kj, Util.getStreamTypeForAudioUsage(((AudioAttributes) Assertions.checkNotNull(this.f9576d)).usage), this.f9578f);
            }
            if (requestAudioFocus == 1) {
                m4770c(2);
                return 1;
            }
            m4770c(1);
            return -1;
        }
        return 1;
    }
}
