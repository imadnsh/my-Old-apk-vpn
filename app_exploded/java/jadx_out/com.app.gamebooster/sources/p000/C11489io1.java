package p000;

import android.net.Uri;
import java.io.IOException;

/* renamed from: io1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11489io1 implements InterfaceC0955OJ {

    /* renamed from: a */
    public static final C11489io1 f49540a = new C11489io1();

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return null;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        throw new IOException("PlaceholderDataSource cannot be opened");
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
