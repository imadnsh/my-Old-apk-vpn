package p000;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: C6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0139C6 implements InterfaceC0955OJ {

    /* renamed from: a */
    public final InterfaceC0955OJ f1589a;

    /* renamed from: b */
    public final byte[] f1590b;

    /* renamed from: c */
    public final byte[] f1591c;

    /* renamed from: d */
    public CipherInputStream f1592d;

    public C0139C6(InterfaceC0955OJ interfaceC0955OJ, byte[] bArr, byte[] bArr2) {
        this.f1589a = interfaceC0955OJ;
        this.f1590b = bArr;
        this.f1591c = bArr2;
    }

    @Override // p000.InterfaceC0955OJ
    public final void addTransferListener(InterfaceC13416ud2 interfaceC13416ud2) {
        Assertions.checkNotNull(interfaceC13416ud2);
        this.f1589a.addTransferListener(interfaceC13416ud2);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        if (this.f1592d != null) {
            this.f1592d = null;
            this.f1589a.close();
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Map getResponseHeaders() {
        return this.f1589a.getResponseHeaders();
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f1589a.getUri();
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.f1590b, "AES"), new IvParameterSpec(this.f1591c));
                C1021PJ c1021pj = new C1021PJ(this.f1589a, c1221sj);
                this.f1592d = new CipherInputStream(c1021pj, cipher);
                c1021pj.m5591c();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        Assertions.checkNotNull(this.f1592d);
        int read = this.f1592d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
