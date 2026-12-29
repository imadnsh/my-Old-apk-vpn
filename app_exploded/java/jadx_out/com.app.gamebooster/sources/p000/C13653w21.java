package p000;

import androidx.media3.common.MimeTypes;

/* renamed from: w21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13653w21 {

    /* renamed from: a */
    public final Pc2 f59479a;

    /* renamed from: b */
    public final C10152ad2 f59480b;

    /* renamed from: c */
    public final Yc2 f59481c;

    /* renamed from: d */
    public final We2 f59482d;

    /* renamed from: e */
    public int f59483e;

    public C13653w21(Pc2 pc2, C10152ad2 c10152ad2, Yc2 yc2) {
        this.f59479a = pc2;
        this.f59480b = c10152ad2;
        this.f59481c = yc2;
        this.f59482d = MimeTypes.AUDIO_TRUEHD.equals(pc2.f11704f.sampleMimeType) ? new We2() : null;
    }
}
