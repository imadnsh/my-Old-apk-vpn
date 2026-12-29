package p000;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.Assertions;

/* renamed from: iN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6755iN {

    /* renamed from: a */
    public final AudioTrack f47083a;

    /* renamed from: b */
    public final C0575Ij f47084b;

    /* renamed from: c */
    public C6690hN f47085c = new AudioRouting.OnRoutingChangedListener() { // from class: hN
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            C6755iN.this.m30283b(audioRouting);
        }
    };

    /* JADX WARN: Type inference failed for: r3v1, types: [hN] */
    public C6755iN(AudioTrack audioTrack, C0575Ij c0575Ij) {
        this.f47083a = audioTrack;
        this.f47084b = c0575Ij;
        audioTrack.addOnRoutingChangedListener(this.f47085c, new Handler(Looper.myLooper()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30283b(AudioRouting audioRouting) {
        if (this.f47085c == null || audioRouting.getRoutedDevice() == null) {
            return;
        }
        this.f47084b.m3657b(audioRouting.getRoutedDevice());
    }

    /* renamed from: c */
    public void m30284c() {
        this.f47083a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) Assertions.checkNotNull(this.f47085c));
        this.f47085c = null;
    }
}
