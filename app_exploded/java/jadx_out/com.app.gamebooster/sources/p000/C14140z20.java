package p000;

import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: z20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14140z20 extends EU1 {
    /* renamed from: c */
    public static C13978y20 m36269c(ParsableByteArray parsableByteArray) {
        return new C13978y20((String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString()), (String) Assertions.checkNotNull(parsableByteArray.readNullTerminatedString()), parsableByteArray.readLong(), parsableByteArray.readLong(), Arrays.copyOfRange(parsableByteArray.getData(), parsableByteArray.getPosition(), parsableByteArray.limit()));
    }

    @Override // p000.EU1
    /* renamed from: b */
    public final Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer) {
        return new Metadata(m36269c(new ParsableByteArray(byteBuffer.array(), byteBuffer.limit())));
    }
}
