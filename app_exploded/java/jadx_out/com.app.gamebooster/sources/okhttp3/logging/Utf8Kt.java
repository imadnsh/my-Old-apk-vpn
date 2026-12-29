package okhttp3.logging;

import java.io.EOFException;
import kotlin.Metadata;
import okio.Buffer;
import p000.AbstractC10379bz0;

@Metadata(m32048bv = {1, 0, 3}, m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, m32050d2 = {"isProbablyUtf8", "", "Lokio/Buffer;", "okhttp-logging-interceptor"}, m32051k = 2, m32052mv = {1, 4, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Utf8Kt {
    public static final boolean isProbablyUtf8(Buffer buffer) {
        AbstractC10379bz0.m10865q(buffer, "$this$isProbablyUtf8");
        try {
            Buffer buffer2 = new Buffer();
            long size = buffer.size();
            long j = 64;
            if (size <= 64) {
                j = size;
            }
            buffer.copyTo(buffer2, 0L, j);
            for (int i = 0; i < 16; i++) {
                if (buffer2.exhausted()) {
                    return true;
                }
                int readUtf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(readUtf8CodePoint) && !Character.isWhitespace(readUtf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
