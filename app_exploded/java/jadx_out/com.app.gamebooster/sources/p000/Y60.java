package p000;

import android.util.Base64;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.io.FileInputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y60 {

    /* renamed from: a */
    public final FileInputStream f18259a;

    /* renamed from: b */
    public long f18260b = System.currentTimeMillis() + DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;

    public Y60(String str) {
        this.f18259a = new FileInputStream(str);
    }

    /* renamed from: a */
    public final String m8443a(int i) {
        this.f18260b = System.currentTimeMillis() + DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;
        byte[] bArr = new byte[i];
        String encodeToString = Base64.encodeToString(bArr, 0, this.f18259a.read(bArr), 0);
        AbstractC10379bz0.m10864p(encodeToString, "encodeToString(...)");
        return encodeToString;
    }
}
