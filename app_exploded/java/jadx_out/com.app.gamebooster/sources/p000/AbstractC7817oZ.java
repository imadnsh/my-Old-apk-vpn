package p000;

import com.unity3d.services.UnityAdsConstants;
import org.apache.commons.net.ftp.FTPReply;

/* renamed from: oZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7817oZ {

    /* renamed from: a */
    public static final C11952lf2 f54052a;

    /* renamed from: b */
    public static final C11952lf2 f54053b;

    /* renamed from: c */
    public static final C11952lf2 f54054c;

    static {
        C1154RH c1154rh = new C1154RH(0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.6f, 1.0f);
        f54052a = new C11952lf2(120, AbstractC1037PY.f11647a, 2);
        f54053b = new C11952lf2(FTPReply.FILE_STATUS_OK, c1154rh, 2);
        f54054c = new C11952lf2(120, c1154rh, 2);
    }
}
