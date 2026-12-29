package com.adapty.internal.utils;

import com.ironsource.C3597R5;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC6595fw;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\"\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006J\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0010¨\u0006\u0012"}, m32050d2 = {"Lcom/adapty/internal/utils/HashingHelper;", "", "()V", "hashBytes", "", "input", "", "algorithm", C3597R5.f29670N, "Ljava/nio/charset/Charset;", "hashBytes$adapty_release", "hashString", "md5", "sha256", "toHexString", "byteArray", "toHexString$adapty_release", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class HashingHelper {
    public static final String MD5 = "MD5";
    public static final String SHA_256 = "SHA-256";

    public static /* synthetic */ byte[] hashBytes$adapty_release$default(HashingHelper hashingHelper, String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = AbstractC6595fw.f45310a;
        }
        return hashingHelper.hashBytes$adapty_release(str, str2, charset);
    }

    private final String hashString(String input, String algorithm, Charset charset) {
        return toHexString$adapty_release(hashBytes$adapty_release(input, algorithm, charset));
    }

    public static /* synthetic */ String hashString$default(HashingHelper hashingHelper, String str, String str2, Charset charset, int i, Object obj) {
        if ((i & 4) != 0) {
            charset = AbstractC6595fw.f45310a;
        }
        return hashingHelper.hashString(str, str2, charset);
    }

    public final byte[] hashBytes$adapty_release(String input, String algorithm, Charset charset) {
        AbstractC10379bz0.m10865q(input, "input");
        AbstractC10379bz0.m10865q(algorithm, "algorithm");
        AbstractC10379bz0.m10865q(charset, C3597R5.f29670N);
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        byte[] bytes = input.getBytes(charset);
        AbstractC10379bz0.m10864p(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC10379bz0.m10864p(digest, "getInstance(algorithm)\n …put.toByteArray(charset))");
        return digest;
    }

    public final String md5(String input) {
        AbstractC10379bz0.m10865q(input, "input");
        return hashString$default(this, input, MD5, null, 4, null);
    }

    public final String sha256(String input) {
        AbstractC10379bz0.m10865q(input, "input");
        return hashString$default(this, input, SHA_256, null, 4, null);
    }

    public final String toHexString$adapty_release(byte[] byteArray) {
        AbstractC10379bz0.m10865q(byteArray, "byteArray");
        StringBuilder sb = new StringBuilder();
        for (byte b : byteArray) {
            sb.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "byteArray.fold(StringBui….format(it)) }.toString()");
        return sb2;
    }
}
