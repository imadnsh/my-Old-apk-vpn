package p000;

import java.nio.ByteBuffer;

/* renamed from: Mp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9332Mp0 {

    /* renamed from: a */
    public final byte f9651a;

    /* renamed from: b */
    public final byte f9652b;

    /* renamed from: c */
    public final short f9653c;

    /* renamed from: d */
    public final ByteBuffer f9654d;

    public C9332Mp0(byte b, byte b2, short s, ByteBuffer byteBuffer) {
        this.f9651a = b;
        this.f9652b = b2;
        this.f9653c = s;
        this.f9654d = byteBuffer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9332Mp0)) {
            return false;
        }
        C9332Mp0 c9332Mp0 = (C9332Mp0) obj;
        return this.f9651a == c9332Mp0.f9651a && this.f9652b == c9332Mp0.f9652b && this.f9653c == c9332Mp0.f9653c && AbstractC10379bz0.m10859k(this.f9654d, c9332Mp0.f9654d);
    }

    public final int hashCode() {
        return this.f9654d.hashCode() + ((Short.hashCode(this.f9653c) + ((Byte.hashCode(this.f9652b) + (Byte.hashCode(this.f9651a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MessageHeader(type=" + ((Object) C13591vh2.m35185a(this.f9651a)) + ", code=" + ((Object) C13591vh2.m35185a(this.f9652b)) + ", checksum=" + ((int) this.f9653c) + ", typeSpecificHeaderPart=" + this.f9654d + ')';
    }
}
