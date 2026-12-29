package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Lk2 {

    /* renamed from: a */
    public final List f8919a;

    /* renamed from: b */
    public final Yc2[] f8920b;

    public Lk2(List list) {
        this.f8919a = list;
        this.f8920b = new Yc2[list.size()];
    }

    /* renamed from: a */
    public final void m4500a(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.bytesLeft() < 9) {
            return;
        }
        int readInt = parsableByteArray.readInt();
        int readInt2 = parsableByteArray.readInt();
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        if (readInt == 434 && readInt2 == 1195456820 && readUnsignedByte == 3) {
            AbstractC12602pe0.m33367i(j, parsableByteArray, this.f8920b);
        }
    }

    /* renamed from: b */
    public final void m4501b(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        int i = 0;
        while (true) {
            Yc2[] yc2Arr = this.f8920b;
            if (i >= yc2Arr.length) {
                return;
            }
            c1350ul.m7301b();
            c1350ul.m7302c();
            Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 3);
            Format format = (Format) this.f8919a.get(i);
            String str = format.sampleMimeType;
            Assertions.checkArgument(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            Format.Builder builder = new Format.Builder();
            c1350ul.m7302c();
            mo4490n.mo3880c(builder.setId((String) c1350ul.f15343e).setSampleMimeType(str).setSelectionFlags(format.selectionFlags).setLanguage(format.language).setAccessibilityChannel(format.accessibilityChannel).setInitializationData(format.initializationData).build());
            yc2Arr[i] = mo4490n;
            i++;
        }
    }
}
