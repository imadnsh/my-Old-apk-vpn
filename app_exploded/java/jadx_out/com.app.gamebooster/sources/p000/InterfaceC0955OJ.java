package p000;

import android.net.Uri;
import androidx.media3.common.DataReader;
import java.util.Collections;
import java.util.Map;

/* renamed from: OJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public interface InterfaceC0955OJ extends DataReader {
    void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2);

    void close();

    default Map getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    long open(C1221SJ c1221sj);
}
