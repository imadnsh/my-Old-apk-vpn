package p000;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class EU1 {
    /* renamed from: a */
    public final Metadata m1893a(C11199h01 c11199h01) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(c11199h01.f7065e);
        Assertions.checkArgument(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return mo878b(c11199h01, byteBuffer);
    }

    /* renamed from: b */
    public abstract Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer);
}
