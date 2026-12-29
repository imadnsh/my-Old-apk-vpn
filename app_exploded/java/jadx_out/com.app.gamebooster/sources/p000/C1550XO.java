package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.ParserException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: XO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1550XO {
    /* renamed from: a */
    public static XP0 m8199a(C8189ti c8189ti, C6454dm c6454dm) {
        IOException iOException = (IOException) c6454dm.f43602c;
        if (!(iOException instanceof HttpDataSource$InvalidResponseCodeException)) {
            return null;
        }
        int i = ((HttpDataSource$InvalidResponseCodeException) iOException).f21181d;
        if ((i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503) && c8189ti.f57946a - c8189ti.f57947b > 1) {
            return new XP0(2, 60000L);
        }
        return null;
    }

    /* renamed from: c */
    public static long m8200c(C6454dm c6454dm) {
        Throwable th = (IOException) c6454dm.f43602c;
        if ((th instanceof ParserException) || (th instanceof FileNotFoundException) || (th instanceof HttpDataSource$CleartextNotPermittedException) || (th instanceof Loader$UnexpectedLoaderException)) {
            return C1848C.TIME_UNSET;
        }
        int i = DataSourceException.f21178b;
        while (th != null) {
            if ((th instanceof DataSourceException) && ((DataSourceException) th).f21179a == 2008) {
                return C1848C.TIME_UNSET;
            }
            th = th.getCause();
        }
        return Math.min((c6454dm.f43601b - 1) * 1000, 5000);
    }

    /* renamed from: b */
    public final int m8201b(int i) {
        return i == 7 ? 6 : 3;
    }
}
