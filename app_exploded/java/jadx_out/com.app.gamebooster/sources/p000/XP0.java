package p000;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XP0 {

    /* renamed from: a */
    public final int f17643a;

    /* renamed from: b */
    public final long f17644b;

    public /* synthetic */ XP0(int i, long j, boolean z) {
        this.f17643a = i;
        this.f17644b = j;
    }

    /* renamed from: a */
    public static XP0 m8210a(InterfaceC12520p50 interfaceC12520p50, ParsableByteArray parsableByteArray) {
        interfaceC12520p50.mo5274d(0, parsableByteArray.getData(), 8);
        parsableByteArray.setPosition(0);
        return new XP0(parsableByteArray.readInt(), parsableByteArray.readLittleEndianUnsignedInt(), false);
    }

    public XP0(int i, long j) {
        Assertions.checkArgument(j >= 0);
        this.f17643a = i;
        this.f17644b = j;
    }
}
