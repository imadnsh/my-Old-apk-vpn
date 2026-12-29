package p000;

import androidx.media3.common.Metadata;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: wq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13779wq0 extends EU1 {

    /* renamed from: c */
    public static final Pattern f59983c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: a */
    public final CharsetDecoder f59984a = AbstractC6661gw.f45932c.newDecoder();

    /* renamed from: b */
    public final CharsetDecoder f59985b = AbstractC6661gw.f45931b.newDecoder();

    @Override // p000.EU1
    /* renamed from: b */
    public final Metadata mo878b(C11199h01 c11199h01, ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder = this.f59985b;
        CharsetDecoder charsetDecoder2 = this.f59984a;
        String str2 = null;
        try {
            str = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = charBuffer;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new Metadata(new C14104yq0(bArr, null, null));
        }
        Matcher matcher = f59983c.matcher(str);
        String str3 = null;
        for (int i = 0; matcher.find(i); i = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String m34111n0 = AbstractC13019s81.m34111n0(group);
                m34111n0.getClass();
                if (m34111n0.equals("streamurl")) {
                    str3 = group2;
                } else if (m34111n0.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new Metadata(new C14104yq0(bArr, str2, str3));
    }
}
