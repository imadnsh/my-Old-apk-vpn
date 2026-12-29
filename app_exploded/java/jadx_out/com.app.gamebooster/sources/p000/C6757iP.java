package p000;

import com.adapty.internal.utils.HashingHelper;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Enumeration;
import org.apache.commons.p027io.FileUtils;

/* renamed from: iP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6757iP implements InterfaceC11878l91 {

    /* renamed from: a */
    public final /* synthetic */ int f47098a;

    /* renamed from: b */
    public final long f47099b;

    public C6757iP(int i) {
        String str;
        SecureRandom secureRandom;
        long nextLong;
        long j;
        NetworkInterface m34082Y;
        SecureRandom secureRandom2;
        SecureRandom secureRandom3;
        this.f47098a = i;
        switch (i) {
            case 1:
                if (Cg2.f2139e == null) {
                    if (Cg2.f2140f == null) {
                        synchronized (AbstractC13019s81.class) {
                            NetworkInterface m34082Y2 = AbstractC13019s81.m34082Y();
                            String m34076S = AbstractC13019s81.m34076S();
                            String m34080W = AbstractC13019s81.m34080W(m34082Y2);
                            synchronized (AbstractC13019s81.class) {
                                try {
                                    str = AbstractC13019s81.f56721c;
                                    if (str == null) {
                                        if (m34082Y2 != null) {
                                            Enumeration<InetAddress> inetAddresses = m34082Y2.getInetAddresses();
                                            if (inetAddresses.hasMoreElements()) {
                                                str = inetAddresses.nextElement().getHostAddress();
                                                AbstractC13019s81.f56721c = str;
                                            }
                                        }
                                        str = null;
                                    }
                                } finally {
                                }
                            }
                            Cg2.f2140f = String.join(" ", m34076S, m34080W, str);
                        }
                        Cg2.f2140f = String.join(" ", m34076S, m34080W, str);
                    }
                    try {
                        Cg2.f2139e = MessageDigest.getInstance(HashingHelper.SHA_256).digest(Cg2.f2140f.getBytes(StandardCharsets.UTF_8));
                    } catch (NoSuchAlgorithmException e) {
                        throw new InternalError("Message digest algorithm not supported.", e);
                    }
                }
                byte[] bArr = Cg2.f2139e;
                this.f47099b = FileUtils.ONE_TB | (281474976710655L & IK1.m3500y0(0, Arrays.copyOf(bArr, bArr.length), 6));
                return;
            case 2:
                try {
                    m34082Y = AbstractC13019s81.m34082Y();
                } catch (SocketException unused) {
                    String m6206D = R81.m6206D("securerandom");
                    if (m6206D != null) {
                        try {
                            secureRandom = SecureRandom.getInstance(m6206D);
                        } catch (NoSuchAlgorithmException unused2) {
                            secureRandom = new SecureRandom();
                        }
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    nextLong = secureRandom.nextLong();
                }
                if (m34082Y != null) {
                    byte[] hardwareAddress = m34082Y.getHardwareAddress();
                    j = IK1.m3500y0(0, hardwareAddress, hardwareAddress.length);
                    this.f47099b = j;
                    return;
                }
                String m6206D2 = R81.m6206D("securerandom");
                if (m6206D2 != null) {
                    try {
                        secureRandom2 = SecureRandom.getInstance(m6206D2);
                    } catch (NoSuchAlgorithmException unused3) {
                        secureRandom2 = new SecureRandom();
                    }
                } else {
                    secureRandom2 = new SecureRandom();
                }
                nextLong = secureRandom2.nextLong();
                j = FileUtils.ONE_TB | (281474976710655L & nextLong);
                this.f47099b = j;
                return;
            default:
                String m6206D3 = R81.m6206D("securerandom");
                if (m6206D3 != null) {
                    try {
                        secureRandom3 = SecureRandom.getInstance(m6206D3);
                    } catch (NoSuchAlgorithmException unused4) {
                        secureRandom3 = new SecureRandom();
                    }
                } else {
                    secureRandom3 = new SecureRandom();
                }
                this.f47099b = FileUtils.ONE_TB | (281474976710655L & secureRandom3.nextLong());
                return;
        }
    }

    @Override // java.util.function.LongSupplier
    public final long getAsLong() {
        switch (this.f47098a) {
        }
        return this.f47099b;
    }
}
