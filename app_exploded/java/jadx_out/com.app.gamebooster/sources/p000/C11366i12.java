package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;

/* renamed from: i12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11366i12 {

    /* renamed from: a */
    public final Context f46773a;

    /* renamed from: b */
    public final Handler f46774b;

    /* renamed from: c */
    public final InterfaceC11203h12 f46775c;

    /* renamed from: d */
    public final AudioManager f46776d;

    /* renamed from: e */
    public C7623lf f46777e;

    /* renamed from: f */
    public int f46778f;

    /* renamed from: g */
    public int f46779g;

    /* renamed from: h */
    public boolean f46780h;

    public C11366i12(Context context, Handler handler, InterfaceC11203h12 interfaceC11203h12) {
        Context applicationContext = context.getApplicationContext();
        this.f46773a = applicationContext;
        this.f46774b = handler;
        this.f46775c = interfaceC11203h12;
        AudioManager audioManager = (AudioManager) Assertions.checkStateNotNull((AudioManager) applicationContext.getSystemService("audio"));
        this.f46776d = audioManager;
        this.f46778f = 3;
        this.f46779g = m30162a(audioManager, 3);
        int i = this.f46778f;
        this.f46780h = Util.SDK_INT >= 23 ? audioManager.isStreamMute(i) : m30162a(audioManager, i) == 0;
        C7623lf c7623lf = new C7623lf(this, 6);
        try {
            applicationContext.registerReceiver(c7623lf, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f46777e = c7623lf;
        } catch (RuntimeException e) {
            Log.m10133w("StreamVolumeManager", "Error registering stream volume receiver", e);
        }
    }

    /* renamed from: a */
    public static int m30162a(AudioManager audioManager, int i) {
        try {
            return audioManager.getStreamVolume(i);
        } catch (RuntimeException e) {
            Log.m10133w("StreamVolumeManager", "Could not retrieve stream volume for stream type " + i, e);
            return audioManager.getStreamMaxVolume(i);
        }
    }

    /* renamed from: b */
    public final void m30163b(int i, boolean z) {
        int i2 = Util.SDK_INT;
        AudioManager audioManager = this.f46776d;
        if (i2 >= 23) {
            audioManager.adjustStreamVolume(this.f46778f, z ? -100 : 100, i);
        } else {
            audioManager.setStreamMute(this.f46778f, z);
        }
        m30164c();
    }

    /* renamed from: c */
    public final void m30164c() {
        int i = this.f46778f;
        AudioManager audioManager = this.f46776d;
        int m30162a = m30162a(audioManager, i);
        int i2 = this.f46778f;
        boolean isStreamMute = Util.SDK_INT >= 23 ? audioManager.isStreamMute(i2) : m30162a(audioManager, i2) == 0;
        if (this.f46779g == m30162a && this.f46780h == isStreamMute) {
            return;
        }
        this.f46779g = m30162a;
        this.f46780h = isStreamMute;
        this.f46775c.onStreamVolumeChanged(m30162a, isStreamMute);
    }
}
