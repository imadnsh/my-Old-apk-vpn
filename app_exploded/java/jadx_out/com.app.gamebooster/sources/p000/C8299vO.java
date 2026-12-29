package p000;

import android.net.Uri;
import android.os.SystemClock;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* renamed from: vO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8299vO implements InterfaceC8998Gk0 {

    /* renamed from: a */
    public final /* synthetic */ C8434xO f59030a;

    public C8299vO(C8434xO c8434xO) {
        this.f59030a = c8434xO;
    }

    @Override // p000.InterfaceC8998Gk0
    /* renamed from: a */
    public final void mo2785a() {
        this.f59030a.f60340e.remove(this);
    }

    @Override // p000.InterfaceC8998Gk0
    /* renamed from: e */
    public final boolean mo2786e(Uri uri, C6454dm c6454dm, boolean z) {
        C8365wO c8365wO;
        int i;
        C8434xO c8434xO = this.f59030a;
        HashMap hashMap = c8434xO.f60339d;
        if (c8434xO.f60347l == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            List list = ((C8782Ck0) Util.castNonNull(c8434xO.f60345j)).f2181e;
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                C8365wO c8365wO2 = (C8365wO) hashMap.get(((C8728Bk0) list.get(i3)).f1260a);
                if (c8365wO2 != null && elapsedRealtime < c8365wO2.f59703h) {
                    i2++;
                }
            }
            int size = c8434xO.f60345j.f2181e.size();
            c8434xO.f60338c.getClass();
            IOException iOException = (IOException) c6454dm.f43602c;
            XP0 xp0 = ((iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i = ((HttpDataSource$InvalidResponseCodeException) iOException).f21181d) == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) && size - i2 > 1) ? new XP0(2, 60000L) : null;
            if (xp0 != null && xp0.f17643a == 2 && (c8365wO = (C8365wO) hashMap.get(uri)) != null) {
                C8365wO.m35385b(c8365wO, xp0.f17644b);
            }
        }
        return false;
    }
}
