package p000;

import com.marsounjan.icmp4a.IcmpMessageSerializer$InvalidMessageContentException;
import java.nio.ByteBuffer;

/* renamed from: cq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10516cq0 {

    /* renamed from: a */
    public final byte[] f42832a;

    /* renamed from: b */
    public final C13497v42 f42833b;

    /* renamed from: c */
    public short f42834c;

    /* renamed from: d */
    public final short f42835d;

    public AbstractC10516cq0() {
        byte[] bytes = "abcdefghijklmnopqrstuvwxyz".getBytes(AbstractC6595fw.f45310a);
        AbstractC10379bz0.m10864p(bytes, "this as java.lang.String).getBytes(charset)");
        this.f42832a = bytes;
        this.f42833b = AbstractC13019s81.m34078U(new C7684ma(this, 13));
        this.f42835d = (short) AbstractC10541cy1.f42956a.mo4227b();
    }

    /* renamed from: a */
    public abstract byte[] mo24973a();

    /* renamed from: b */
    public abstract int mo24974b();

    /* renamed from: c */
    public abstract Object mo24975c(short s, short s2);

    /* renamed from: d */
    public abstract AbstractC12776qh2 mo24976d();

    /* renamed from: e */
    public abstract boolean mo24977e(Object obj);

    /* renamed from: f */
    public final ByteBuffer m28609f() {
        AbstractC12776qh2 mo24976d = mo24976d();
        short s = (short) (this.f42834c + 1);
        this.f42834c = s;
        return mo24976d.mo28921n0(mo24975c(s, this.f42835d), mo24973a(), (byte[]) this.f42833b.getValue());
    }

    /* renamed from: g */
    public abstract Cg2 mo24978g(int i, long j, Object obj);

    /* renamed from: h */
    public final Cg2 m28610h(ByteBuffer byteBuffer, int i, long j) {
        AbstractC12776qh2 mo24976d = mo24976d();
        mo24976d.getClass();
        byteBuffer.rewind();
        if (byteBuffer.remaining() < 8) {
            throw new IcmpMessageSerializer$InvalidMessageContentException("Incoming message doesn't match minimal length requirements. Length: " + byteBuffer.remaining() + '}');
        }
        byte b = byteBuffer.get();
        byte b2 = byteBuffer.get();
        short s = byteBuffer.getShort();
        ByteBuffer wrap = ByteBuffer.wrap(byteBuffer.array(), 4, 4);
        wrap.mark();
        C9332Mp0 c9332Mp0 = new C9332Mp0(b, b2, s, wrap);
        ByteBuffer wrap2 = ByteBuffer.wrap(byteBuffer.array(), 8, byteBuffer.limit() - 8);
        wrap2.mark();
        Object mo28920E = mo24976d.mo28920E(c9332Mp0, wrap2);
        if (!mo24977e(mo28920E)) {
            mo28920E = null;
        }
        if (mo28920E != null) {
            return mo24978g(i, j, mo28920E);
        }
        return null;
    }
}
