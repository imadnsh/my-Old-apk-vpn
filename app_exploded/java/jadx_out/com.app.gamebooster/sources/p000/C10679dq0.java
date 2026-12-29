package p000;

import com.marsounjan.icmp4a.IcmpMessageSerializer$InvalidMessageContentException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;

/* renamed from: dq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10679dq0 extends AbstractC12776qh2 {

    /* renamed from: d */
    public final LinkedHashMap f43658d;

    public C10679dq0() {
        C13486v10 c13486v10 = EnumC9710Tp0.f15000d;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c13486v10, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (Object obj : c13486v10) {
            linkedHashMap.put(new C13591vh2(((EnumC9710Tp0) obj).f15001a), obj);
        }
        this.f43658d = linkedHashMap;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: E */
    public final Object mo28920E(C9332Mp0 c9332Mp0, ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = c9332Mp0.f9654d;
        byte b = c9332Mp0.f9652b;
        byte b2 = c9332Mp0.f9651a;
        EnumC10352bq0 enumC10352bq0 = EnumC10352bq0.f22046b;
        if (b2 == 0) {
            if (b == 0) {
                byteBuffer2.reset();
                return new C9818Vp0(byteBuffer2.getShort(), byteBuffer2.getShort());
            }
            throw new IcmpMessageSerializer$InvalidMessageContentException("Echo message must always have code 0 but was " + ((Object) C13591vh2.m35185a(b)));
        }
        if (b2 == 3) {
            return new C9764Up0((EnumC9710Tp0) this.f43658d.get(new C13591vh2(b)));
        }
        if (b2 == 4) {
            return C9980Yp0.f18847k;
        }
        if (b2 == 5) {
            byte[] bArr = new byte[4];
            byteBuffer2.get(bArr);
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            AbstractC10379bz0.m10863o(byAddress, "null cannot be cast to non-null type java.net.Inet4Address");
            return new C9926Xp0((Inet4Address) byAddress);
        }
        if (b2 == 11) {
            return C10034Zp0.f19603k;
        }
        if (b2 == 12) {
            return new C9872Wp0(byteBuffer2.get());
        }
        throw new IcmpMessageSerializer$InvalidMessageContentException("Unknown response type received: " + ((Object) C13591vh2.m35185a(b2)));
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: n0 */
    public final ByteBuffer mo28921n0(Object obj, byte[] bArr, byte[] bArr2) {
        C9656Sp0 c9656Sp0 = (C9656Sp0) obj;
        AbstractC10379bz0.m10865q(c9656Sp0, "request");
        AbstractC10379bz0.m10865q(bArr, "buffer");
        AbstractC10379bz0.m10865q(bArr2, "datagram");
        return AbstractC12776qh2.m33650m0(bArr, c9656Sp0.f14147m.f22048a, c9656Sp0.f14146l, c9656Sp0.f14145k, bArr2);
    }
}
