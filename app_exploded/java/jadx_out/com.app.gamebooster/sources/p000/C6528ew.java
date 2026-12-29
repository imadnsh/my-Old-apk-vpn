package p000;

import com.ironsource.C3597R5;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* renamed from: ew */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6528ew {

    /* renamed from: a */
    public final InputStream f44480a;

    /* renamed from: b */
    public final CharsetDecoder f44481b;

    /* renamed from: c */
    public final ByteBuffer f44482c;

    /* renamed from: d */
    public boolean f44483d;

    /* renamed from: e */
    public char f44484e;

    public C6528ew(InputStream inputStream, Charset charset) {
        byte[] bArr;
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        this.f44480a = inputStream;
        CharsetDecoder newDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f44481b = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        C1515Wr c1515Wr = C1515Wr.f17214c;
        synchronized (c1515Wr) {
            C1181Rh c1181Rh = c1515Wr.f18019a;
            bArr = null;
            byte[] bArr2 = (byte[]) (c1181Rh.isEmpty() ? null : c1181Rh.removeLast());
            if (bArr2 != null) {
                c1515Wr.f18020b -= bArr2.length / 2;
                bArr = bArr2;
            }
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        this.f44482c = wrap;
        wrap.flip();
    }

    /* renamed from: a */
    public final int m29219a(char[] cArr, int i, int i2) {
        int i3;
        CharsetDecoder charsetDecoder;
        char c;
        if (i2 == 0) {
            return 0;
        }
        if (i < 0 || i >= cArr.length || i2 < 0 || i + i2 > cArr.length) {
            StringBuilder m2533o = GD0.m2533o(i, "Unexpected arguments: ", i2, ", ", ", ");
            m2533o.append(cArr.length);
            throw new IllegalArgumentException(m2533o.toString().toString());
        }
        boolean z = true;
        if (this.f44483d) {
            cArr[i] = this.f44484e;
            i++;
            i2--;
            this.f44483d = false;
            if (i2 == 0) {
                return 1;
            }
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i2 == 1) {
            if (this.f44483d) {
                this.f44483d = false;
                c = this.f44484e;
            } else {
                char[] cArr2 = new char[2];
                int m29219a = m29219a(cArr2, 0, 2);
                if (m29219a == -1) {
                    c = 65535;
                } else if (m29219a == 1) {
                    c = cArr2[0];
                } else {
                    if (m29219a != 2) {
                        throw new IllegalStateException(("Unreachable state: " + m29219a).toString());
                    }
                    this.f44484e = cArr2[1];
                    this.f44483d = true;
                    c = cArr2[0];
                }
            }
            if (c != 65535) {
                cArr[i] = c;
                return i3 + 1;
            }
            if (i3 == 0) {
                return -1;
            }
            return i3;
        }
        CharBuffer wrap = CharBuffer.wrap(cArr, i, i2);
        if (wrap.position() != 0) {
            wrap = wrap.slice();
        }
        CharBuffer charBuffer = wrap;
        boolean z2 = false;
        while (true) {
            charsetDecoder = this.f44481b;
            ByteBuffer byteBuffer = this.f44482c;
            CoderResult decode = charsetDecoder.decode(byteBuffer, charBuffer, z2);
            if (decode.isUnderflow()) {
                if (z2 || !charBuffer.hasRemaining()) {
                    break;
                }
                byteBuffer.compact();
                try {
                    int limit = byteBuffer.limit();
                    int position = byteBuffer.position();
                    int read = this.f44480a.read(byteBuffer.array(), byteBuffer.arrayOffset() + position, position <= limit ? limit - position : 0);
                    if (read >= 0) {
                        byteBuffer.position(position + read);
                        byteBuffer.flip();
                        read = byteBuffer.remaining();
                    }
                    if (read < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z2 = true;
                    } else {
                        continue;
                    }
                } finally {
                    byteBuffer.flip();
                }
            } else {
                if (decode.isOverflow()) {
                    charBuffer.position();
                    break;
                }
                decode.throwException();
            }
        }
        z = z2;
        if (z) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i3;
    }
}
