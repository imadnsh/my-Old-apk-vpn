package p000;

import android.net.Uri;
import android.util.Base64;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import java.net.URLDecoder;

/* renamed from: LJ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0759LJ extends AbstractC7696mm {

    /* renamed from: e */
    public C1221SJ f8612e;

    /* renamed from: f */
    public byte[] f8613f;

    /* renamed from: g */
    public int f8614g;

    /* renamed from: h */
    public int f8615h;

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        if (this.f8613f != null) {
            this.f8613f = null;
            m32532k();
        }
        this.f8612e = null;
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        C1221SJ c1221sj = this.f8612e;
        if (c1221sj != null) {
            return c1221sj.f13780a;
        }
        return null;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        m32533l();
        this.f8612e = c1221sj;
        Uri uri = c1221sj.f13780a;
        long j = c1221sj.f13786g;
        Uri normalizeScheme = uri.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        Assertions.checkArgument("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] split = Util.split(normalizeScheme.getSchemeSpecificPart(), ",");
        if (split.length != 2) {
            throw ParserException.createForMalformedDataOfUnknownType("Unexpected URI format: " + normalizeScheme, null);
        }
        String str = split[1];
        if (split[0].contains(";base64")) {
            try {
                this.f8613f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw ParserException.createForMalformedDataOfUnknownType("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f8613f = Util.getUtf8Bytes(URLDecoder.decode(str, AbstractC6661gw.f45930a.name()));
        }
        long j2 = c1221sj.f13785f;
        byte[] bArr = this.f8613f;
        if (j2 > bArr.length) {
            this.f8613f = null;
            throw new DataSourceException(2008);
        }
        int i = (int) j2;
        this.f8614g = i;
        int length = bArr.length - i;
        this.f8615h = length;
        if (j != -1) {
            this.f8615h = (int) Math.min(length, j);
        }
        m32534m(c1221sj);
        return j != -1 ? j : this.f8615h;
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f8615h;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        System.arraycopy(Util.castNonNull(this.f8613f), this.f8614g, bArr, i, min);
        this.f8614g += min;
        this.f8615h -= min;
        m32531j(min);
        return min;
    }
}
