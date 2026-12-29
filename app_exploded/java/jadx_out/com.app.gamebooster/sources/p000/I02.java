package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I02 implements InterfaceC0955OJ {

    /* renamed from: a */
    public final InterfaceC0955OJ f6151a;

    /* renamed from: b */
    public long f6152b;

    /* renamed from: c */
    public Uri f6153c = Uri.EMPTY;

    public I02(InterfaceC0955OJ interfaceC0955OJ) {
        this.f6151a = (InterfaceC0955OJ) Assertions.checkNotNull(interfaceC0955OJ);
        Map map = Collections.EMPTY_MAP;
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f6151a.addTransferListener(interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f6151a.close();
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        return this.f6151a.getResponseHeaders();
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f6151a.getUri();
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        this.f6153c = c1221sj.f13780a;
        Map map = Collections.EMPTY_MAP;
        InterfaceC0955OJ interfaceC0955OJ = this.f6151a;
        long open = interfaceC0955OJ.open(c1221sj);
        this.f6153c = (Uri) Assertions.checkNotNull(interfaceC0955OJ.getUri());
        interfaceC0955OJ.getResponseHeaders();
        return open;
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        int read = this.f6151a.read(bArr, i, i2);
        if (read != -1) {
            this.f6152b += read;
        }
        return read;
    }
}
