package p000;

import com.marsounjan.icmp4a.IcmpMessageSerializer$InvalidMessageContentException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;

/* renamed from: pq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12638pq0 extends AbstractC12776qh2 {

    /* renamed from: d */
    public final LinkedHashMap f55121d;

    /* renamed from: e */
    public final LinkedHashMap f55122e;

    /* renamed from: f */
    public final LinkedHashMap f55123f;

    public C12638pq0() {
        C13486v10 c13486v10 = EnumC11005fq0.f45226d;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c13486v10, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (Object obj : c13486v10) {
            linkedHashMap.put(new C13591vh2(((EnumC11005fq0) obj).f45227a), obj);
        }
        this.f55121d = linkedHashMap;
        C13486v10 c13486v102 = EnumC11983lq0.f51866d;
        int m29786e02 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c13486v102, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(m29786e02 < 16 ? 16 : m29786e02);
        for (Object obj2 : c13486v102) {
            linkedHashMap2.put(new C13591vh2(((EnumC11983lq0) obj2).f51867a), obj2);
        }
        this.f55122e = linkedHashMap2;
        C13486v10 c13486v103 = EnumC11657jq0.f50389d;
        int m29786e03 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(c13486v103, 10));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m29786e03 >= 16 ? m29786e03 : 16);
        for (Object obj3 : c13486v103) {
            linkedHashMap3.put(new C13591vh2(((EnumC11657jq0) obj3).f50390a), obj3);
        }
        this.f55123f = linkedHashMap3;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: E */
    public final Object mo28920E(C9332Mp0 c9332Mp0, ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = c9332Mp0.f9654d;
        byte b = c9332Mp0.f9652b;
        byte b2 = c9332Mp0.f9651a;
        EnumC12475oq0 enumC12475oq0 = EnumC12475oq0.f54307b;
        if (b2 == -127) {
            if (b == 0) {
                byteBuffer2.reset();
                return new C11331hq0(byteBuffer2.getShort(), byteBuffer2.getShort());
            }
            throw new IcmpMessageSerializer$InvalidMessageContentException("Echo message must always have code 0 but was " + ((Object) C13591vh2.m35185a(b)));
        }
        if (b2 == 1) {
            return new C11168gq0((EnumC11005fq0) this.f55121d.get(new C13591vh2(b)));
        }
        if (b2 == 2) {
            if (b == 0) {
                return new C11494iq0(byteBuffer2.getInt());
            }
            throw new IcmpMessageSerializer$InvalidMessageContentException("Echo message must always have code 0 but was " + ((Object) C13591vh2.m35185a(b)));
        }
        if (b2 == 3) {
            return new C12146mq0((EnumC11983lq0) this.f55122e.get(new C13591vh2(b)));
        }
        if (b2 == 4) {
            return new C11820kq0((EnumC11657jq0) this.f55123f.get(new C13591vh2(b)), byteBuffer2.getInt());
        }
        throw new IcmpMessageSerializer$InvalidMessageContentException("Unknown response type received: " + ((Object) C13591vh2.m35185a(b2)));
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: n0 */
    public final ByteBuffer mo28921n0(Object obj, byte[] bArr, byte[] bArr2) {
        C10842eq0 c10842eq0 = (C10842eq0) obj;
        AbstractC10379bz0.m10865q(c10842eq0, "request");
        AbstractC10379bz0.m10865q(bArr, "buffer");
        AbstractC10379bz0.m10865q(bArr2, "datagram");
        return AbstractC12776qh2.m33650m0(bArr, c10842eq0.f44423i.f54309a, c10842eq0.f44422h, c10842eq0.f44421g, bArr2);
    }
}
