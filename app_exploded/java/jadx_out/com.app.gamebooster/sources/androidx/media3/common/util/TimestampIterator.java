package androidx.media3.common.util;

import androidx.media3.common.C1848C;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface TimestampIterator {
    TimestampIterator copyOf();

    default long getLastTimestampUs() {
        return C1848C.TIME_UNSET;
    }

    boolean hasNext();

    long next();
}
