package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A21 implements X22 {

    /* renamed from: a */
    public final ParsableByteArray f23a = new ParsableByteArray();

    @Override // p000.X22
    /* renamed from: I */
    public final int mo66I() {
        return 2;
    }

    @Override // p000.X22
    /* renamed from: r */
    public final void mo67r(byte[] bArr, int i, int i2, W22 w22, Consumer consumer) {
        Cue build;
        ParsableByteArray parsableByteArray = this.f23a;
        parsableByteArray.reset(bArr, i2 + i);
        parsableByteArray.setPosition(i);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.bytesLeft() > 0) {
            Assertions.checkArgument(parsableByteArray.bytesLeft() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int readInt = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1987343459) {
                int i3 = readInt - 8;
                CharSequence charSequence = null;
                Cue.Builder builder = null;
                while (i3 > 0) {
                    Assertions.checkArgument(i3 >= 8, "Incomplete vtt cue box header found.");
                    int readInt2 = parsableByteArray.readInt();
                    int readInt3 = parsableByteArray.readInt();
                    int i4 = readInt2 - 8;
                    String fromUtf8Bytes = Util.fromUtf8Bytes(parsableByteArray.getData(), parsableByteArray.getPosition(), i4);
                    parsableByteArray.skipBytes(i4);
                    i3 = (i3 - 8) - i4;
                    if (readInt3 == 1937011815) {
                        C14112ys2 c14112ys2 = new C14112ys2();
                        AbstractC14274zs2.m36364e(fromUtf8Bytes, c14112ys2);
                        builder = c14112ys2.m36224a();
                    } else if (readInt3 == 1885436268) {
                        charSequence = AbstractC14274zs2.m36365f(null, fromUtf8Bytes.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (builder != null) {
                    build = builder.setText(charSequence).build();
                } else {
                    Pattern pattern = AbstractC14274zs2.f62091a;
                    C14112ys2 c14112ys22 = new C14112ys2();
                    c14112ys22.f61464c = charSequence;
                    build = c14112ys22.m36224a().build();
                }
                arrayList.add(build);
            } else {
                parsableByteArray.skipBytes(readInt - 8);
            }
        }
        consumer.accept(new C1346UH(arrayList, C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }
}
