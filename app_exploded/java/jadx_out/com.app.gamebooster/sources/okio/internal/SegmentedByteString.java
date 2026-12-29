package okio.internal;

import com.ironsource.C3629T1;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import okio.Buffer;
import okio.ByteString;
import okio.C12459SegmentedByteString;
import okio.Segment;
import p000.AbstractC10379bz0;
import p000.AbstractC7626li;
import p000.AbstractC9327Mm1;
import p000.GD0;
import p000.InterfaceC9040He0;

@Metadata(m32049d1 = {"\u0000L\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000f\u001a\u00020\r*\u00020\u00072\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aD\u0010\u000f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\r0\u000bH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0013\u001a$\u0010\u0015\u001a\u00020\u0014*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0018\u001a\u00020\u0017*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001c\u001a\u00020\f*\u00020\u0007H\u0080\b¢\u0006\u0004\b\u001c\u0010\u001d\u001a,\u0010\"\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010(\u001a4\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b'\u0010)\u001a4\u0010,\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u00012\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001e\u0010/\u001a\u00020&*\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010.H\u0080\b¢\u0006\u0004\b/\u00100\u001a\u0014\u00101\u001a\u00020\u0001*\u00020\u0007H\u0080\b¢\u0006\u0004\b1\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"}, m32050d2 = {"", "", "value", "fromIndex", "toIndex", "binarySearch", "([IIII)I", "Lokio/SegmentedByteString;", "pos", C3629T1.f29871i, "(Lokio/SegmentedByteString;I)I", "Lkotlin/Function3;", "", "LTi2;", "action", "forEachSegment", "(Lokio/SegmentedByteString;LHe0;)V", "beginIndex", "endIndex", "(Lokio/SegmentedByteString;IILHe0;)V", "Lokio/ByteString;", "commonSubstring", "(Lokio/SegmentedByteString;II)Lokio/ByteString;", "", "commonInternalGet", "(Lokio/SegmentedByteString;I)B", "commonGetSize", "(Lokio/SegmentedByteString;)I", "commonToByteArray", "(Lokio/SegmentedByteString;)[B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "commonWrite", "(Lokio/SegmentedByteString;Lokio/Buffer;II)V", C5266r2.f37146d, "otherOffset", "", "commonRangeEquals", "(Lokio/SegmentedByteString;ILokio/ByteString;II)Z", "(Lokio/SegmentedByteString;I[BII)Z", "target", "targetOffset", "commonCopyInto", "(Lokio/SegmentedByteString;I[BII)V", "", "commonEquals", "(Lokio/SegmentedByteString;Ljava/lang/Object;)Z", "commonHashCode", "okio"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SegmentedByteString {
    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        AbstractC10379bz0.m10865q(iArr, "<this>");
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i) {
                i2 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return (-i2) - 1;
    }

    public static final void commonCopyInto(C12459SegmentedByteString c12459SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        AbstractC10379bz0.m10865q(bArr, "target");
        long j = i3;
        okio.SegmentedByteString.checkOffsetAndCount(c12459SegmentedByteString.size(), i, j);
        okio.SegmentedByteString.checkOffsetAndCount(bArr.length, i2, j);
        int i4 = i3 + i;
        int segment = segment(c12459SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1];
            int i6 = c12459SegmentedByteString.getDirectory()[segment] - i5;
            int i7 = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            int i8 = (i - i5) + i7;
            AbstractC7626li.m32287f0(i2, i8, i8 + min, c12459SegmentedByteString.getSegments()[segment], bArr);
            i2 += min;
            i += min;
            segment++;
        }
    }

    public static final boolean commonEquals(C12459SegmentedByteString c12459SegmentedByteString, Object obj) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        if (obj == c12459SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c12459SegmentedByteString.size() && c12459SegmentedByteString.rangeEquals(0, byteString, 0, c12459SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(C12459SegmentedByteString c12459SegmentedByteString) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        return c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(C12459SegmentedByteString c12459SegmentedByteString) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        int hashCode = c12459SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c12459SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = c12459SegmentedByteString.getDirectory()[length + i];
            int i5 = c12459SegmentedByteString.getDirectory()[i];
            byte[] bArr = c12459SegmentedByteString.getSegments()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        c12459SegmentedByteString.setHashCode$okio(i2);
        return i2;
    }

    public static final byte commonInternalGet(C12459SegmentedByteString c12459SegmentedByteString, int i) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length - 1], i, 1L);
        int segment = segment(c12459SegmentedByteString, i);
        return c12459SegmentedByteString.getSegments()[segment][(i - (segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1])) + c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment]];
    }

    public static final boolean commonRangeEquals(C12459SegmentedByteString c12459SegmentedByteString, int i, ByteString byteString, int i2, int i3) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        AbstractC10379bz0.m10865q(byteString, C5266r2.f37146d);
        if (i < 0 || i > c12459SegmentedByteString.size() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int segment = segment(c12459SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1];
            int i6 = c12459SegmentedByteString.getDirectory()[segment] - i5;
            int i7 = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            if (!byteString.rangeEquals(i2, c12459SegmentedByteString.getSegments()[segment], (i - i5) + i7, min)) {
                return false;
            }
            i2 += min;
            i += min;
            segment++;
        }
        return true;
    }

    public static final ByteString commonSubstring(C12459SegmentedByteString c12459SegmentedByteString, int i, int i2) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        int resolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c12459SegmentedByteString, i2);
        if (i < 0) {
            throw new IllegalArgumentException(GD0.m2526h(i, "beginIndex=", " < 0").toString());
        }
        if (resolveDefaultParameter > c12459SegmentedByteString.size()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(resolveDefaultParameter, "endIndex=", " > length(");
            m4814u.append(c12459SegmentedByteString.size());
            m4814u.append(')');
            throw new IllegalArgumentException(m4814u.toString().toString());
        }
        int i3 = resolveDefaultParameter - i;
        if (i3 < 0) {
            throw new IllegalArgumentException(GD0.m2524f(resolveDefaultParameter, "endIndex=", i, " < beginIndex=").toString());
        }
        if (i == 0 && resolveDefaultParameter == c12459SegmentedByteString.size()) {
            return c12459SegmentedByteString;
        }
        if (i == resolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int segment = segment(c12459SegmentedByteString, i);
        int segment2 = segment(c12459SegmentedByteString, resolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) AbstractC7626li.m32296o0(c12459SegmentedByteString.getSegments(), segment, segment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (segment <= segment2) {
            int i4 = segment;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(c12459SegmentedByteString.getDirectory()[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr.length] = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + i4];
                if (i4 == segment2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = segment != 0 ? c12459SegmentedByteString.getDirectory()[segment - 1] : 0;
        int length = bArr.length;
        iArr[length] = (i - i7) + iArr[length];
        return new C12459SegmentedByteString(bArr, iArr);
    }

    public static final byte[] commonToByteArray(C12459SegmentedByteString c12459SegmentedByteString) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        byte[] bArr = new byte[c12459SegmentedByteString.size()];
        int length = c12459SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = c12459SegmentedByteString.getDirectory()[length + i];
            int i5 = c12459SegmentedByteString.getDirectory()[i];
            int i6 = i5 - i2;
            AbstractC7626li.m32287f0(i3, i4, i4 + i6, c12459SegmentedByteString.getSegments()[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    public static final void commonWrite(C12459SegmentedByteString c12459SegmentedByteString, Buffer buffer, int i, int i2) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        AbstractC10379bz0.m10865q(buffer, "buffer");
        int i3 = i + i2;
        int segment = segment(c12459SegmentedByteString, i);
        while (i < i3) {
            int i4 = segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1];
            int i5 = c12459SegmentedByteString.getDirectory()[segment] - i4;
            int i6 = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment];
            int min = Math.min(i3, i5 + i4) - i;
            int i7 = (i - i4) + i6;
            Segment segment2 = new Segment(c12459SegmentedByteString.getSegments()[segment], i7, i7 + min, true, false);
            Segment segment3 = buffer.head;
            if (segment3 == null) {
                segment2.prev = segment2;
                segment2.next = segment2;
                buffer.head = segment2;
            } else {
                AbstractC10379bz0.m10862n(segment3);
                Segment segment4 = segment3.prev;
                AbstractC10379bz0.m10862n(segment4);
                segment4.push(segment2);
            }
            i += min;
            segment++;
        }
        buffer.setSize$okio(buffer.size() + i2);
    }

    public static final void forEachSegment(C12459SegmentedByteString c12459SegmentedByteString, InterfaceC9040He0 interfaceC9040He0) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        AbstractC10379bz0.m10865q(interfaceC9040He0, "action");
        int length = c12459SegmentedByteString.getSegments().length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = c12459SegmentedByteString.getDirectory()[length + i];
            int i4 = c12459SegmentedByteString.getDirectory()[i];
            interfaceC9040He0.invoke(c12459SegmentedByteString.getSegments()[i], Integer.valueOf(i3), Integer.valueOf(i4 - i2));
            i++;
            i2 = i4;
        }
    }

    public static final int segment(C12459SegmentedByteString c12459SegmentedByteString, int i) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        int binarySearch = binarySearch(c12459SegmentedByteString.getDirectory(), i + 1, 0, c12459SegmentedByteString.getSegments().length);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    private static final void forEachSegment(C12459SegmentedByteString c12459SegmentedByteString, int i, int i2, InterfaceC9040He0 interfaceC9040He0) {
        int segment = segment(c12459SegmentedByteString, i);
        while (i < i2) {
            int i3 = segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1];
            int i4 = c12459SegmentedByteString.getDirectory()[segment] - i3;
            int i5 = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment];
            int min = Math.min(i2, i4 + i3) - i;
            interfaceC9040He0.invoke(c12459SegmentedByteString.getSegments()[segment], Integer.valueOf((i - i3) + i5), Integer.valueOf(min));
            i += min;
            segment++;
        }
    }

    public static final boolean commonRangeEquals(C12459SegmentedByteString c12459SegmentedByteString, int i, byte[] bArr, int i2, int i3) {
        AbstractC10379bz0.m10865q(c12459SegmentedByteString, "<this>");
        AbstractC10379bz0.m10865q(bArr, C5266r2.f37146d);
        if (i < 0 || i > c12459SegmentedByteString.size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int segment = segment(c12459SegmentedByteString, i);
        while (i < i4) {
            int i5 = segment == 0 ? 0 : c12459SegmentedByteString.getDirectory()[segment - 1];
            int i6 = c12459SegmentedByteString.getDirectory()[segment] - i5;
            int i7 = c12459SegmentedByteString.getDirectory()[c12459SegmentedByteString.getSegments().length + segment];
            int min = Math.min(i4, i6 + i5) - i;
            if (!okio.SegmentedByteString.arrayRangeEquals(c12459SegmentedByteString.getSegments()[segment], (i - i5) + i7, bArr, i2, min)) {
                return false;
            }
            i2 += min;
            i += min;
            segment++;
        }
        return true;
    }
}
