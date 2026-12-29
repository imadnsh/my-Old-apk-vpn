package p000;

import android.media.MediaCodec;
import androidx.media3.common.util.Util;

/* renamed from: JH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0611JH {

    /* renamed from: a */
    public byte[] f6999a;

    /* renamed from: b */
    public byte[] f7000b;

    /* renamed from: c */
    public int f7001c;

    /* renamed from: d */
    public int[] f7002d;

    /* renamed from: e */
    public int[] f7003e;

    /* renamed from: f */
    public int f7004f;

    /* renamed from: g */
    public int f7005g;

    /* renamed from: h */
    public int f7006h;

    /* renamed from: i */
    public final MediaCodec.CryptoInfo f7007i;

    /* renamed from: j */
    public final C0547IH f7008j;

    public C0611JH() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f7007i = cryptoInfo;
        this.f7008j = Util.SDK_INT >= 24 ? new C0547IH(cryptoInfo) : null;
    }
}
