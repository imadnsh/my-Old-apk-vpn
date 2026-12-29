package p000;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import java.util.List;

/* renamed from: eP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10773eP1 {

    /* renamed from: a */
    public final List f44085a;

    /* renamed from: b */
    public final Yc2[] f44086b;

    public C10773eP1(List list) {
        this.f44085a = list;
        this.f44086b = new Yc2[list.size()];
    }

    /* renamed from: a */
    public final void m29110a(InterfaceC12846r50 interfaceC12846r50, C1350UL c1350ul) {
        int i = 0;
        while (true) {
            Yc2[] yc2Arr = this.f44086b;
            if (i >= yc2Arr.length) {
                return;
            }
            c1350ul.m7301b();
            c1350ul.m7302c();
            Yc2 mo4490n = interfaceC12846r50.mo4490n(c1350ul.f15341c, 3);
            Format format = (Format) this.f44085a.get(i);
            String str = format.sampleMimeType;
            Assertions.checkArgument(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption MIME type provided: " + str);
            String str2 = format.f21171id;
            if (str2 == null) {
                c1350ul.m7302c();
                str2 = (String) c1350ul.f15343e;
            }
            mo4490n.mo3880c(new Format.Builder().setId(str2).setSampleMimeType(str).setSelectionFlags(format.selectionFlags).setLanguage(format.language).setAccessibilityChannel(format.accessibilityChannel).setInitializationData(format.initializationData).build());
            yc2Arr[i] = mo4490n;
            i++;
        }
    }
}
