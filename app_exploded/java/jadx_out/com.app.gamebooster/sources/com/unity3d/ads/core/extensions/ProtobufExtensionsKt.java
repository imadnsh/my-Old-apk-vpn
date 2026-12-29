package com.unity3d.ads.core.extensions;

import android.util.Base64;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12333ny0;
import p000.AbstractC6595fw;
import p000.AbstractC8264us;
import p000.C8065rs;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\b*\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0011\u0010\u000f\u001a\u00020\b*\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m32050d2 = {"Ljava/util/UUID;", "Lus;", "toByteString", "(Ljava/util/UUID;)Lus;", "toUUID", "(Lus;)Ljava/util/UUID;", "", "urlSafe", "", "toBase64", "(Lus;Z)Ljava/lang/String;", "fromBase64", "(Ljava/lang/String;Z)Lus;", "toISO8859ByteString", "(Ljava/lang/String;)Lus;", "toISO8859String", "(Lus;)Ljava/lang/String;", "", "URL_SAFE_AND_NO_WRAP", "I", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ProtobufExtensionsKt {
    private static final int URL_SAFE_AND_NO_WRAP = 10;

    public static final AbstractC8264us fromBase64(String str, boolean z) {
        AbstractC10379bz0.m10865q(str, "<this>");
        byte[] decode = Base64.decode(str, z ? 10 : 2);
        C8065rs c8065rs = AbstractC8264us.f58684b;
        return AbstractC8264us.m34999f(0, decode, decode.length);
    }

    public static /* synthetic */ AbstractC8264us fromBase64$default(String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fromBase64(str, z);
    }

    public static final String toBase64(AbstractC8264us abstractC8264us, boolean z) {
        AbstractC10379bz0.m10865q(abstractC8264us, "<this>");
        String encodeToString = Base64.encodeToString(abstractC8264us.m35001r(), z ? 10 : 2);
        AbstractC10379bz0.m10864p(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    public static /* synthetic */ String toBase64$default(AbstractC8264us abstractC8264us, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toBase64(abstractC8264us, z);
    }

    public static final AbstractC8264us toByteString(UUID uuid) {
        AbstractC10379bz0.m10865q(uuid, "<this>");
        byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.BIG_ENDIAN).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
        C8065rs c8065rs = AbstractC8264us.f58684b;
        return AbstractC8264us.m34999f(0, array, array.length);
    }

    public static final AbstractC8264us toISO8859ByteString(String str) {
        AbstractC10379bz0.m10865q(str, "<this>");
        byte[] bytes = str.getBytes(AbstractC6595fw.f45311b);
        AbstractC10379bz0.m10864p(bytes, "getBytes(...)");
        return AbstractC8264us.m34999f(0, bytes, bytes.length);
    }

    public static final String toISO8859String(AbstractC8264us abstractC8264us) {
        AbstractC10379bz0.m10865q(abstractC8264us, "<this>");
        return abstractC8264us.m35002s(AbstractC6595fw.f45311b);
    }

    public static final UUID toUUID(AbstractC8264us abstractC8264us) {
        AbstractC10379bz0.m10865q(abstractC8264us, "<this>");
        ByteBuffer mo33968a = abstractC8264us.mo33968a();
        AbstractC10379bz0.m10864p(mo33968a, "asReadOnlyByteBuffer(...)");
        if (mo33968a.remaining() == 36) {
            UUID fromString = UUID.fromString(abstractC8264us.m35002s(AbstractC12333ny0.f53668a));
            AbstractC10379bz0.m10864p(fromString, "fromString(...)");
            return fromString;
        }
        if (mo33968a.remaining() == 16) {
            return new UUID(mo33968a.getLong(), mo33968a.getLong());
        }
        throw new IllegalArgumentException("Expected 16 byte ByteString or UUID string");
    }
}
