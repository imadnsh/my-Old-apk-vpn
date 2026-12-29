package com.facebook.react.common.mapbuffer;

import com.facebook.jni.HybridClassBase;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import kotlin.Metadata;
import p000.AV0;
import p000.AbstractC10379bz0;
import p000.AbstractC1676ZI;
import p000.AbstractC6595fw;
import p000.AbstractC8207tz;
import p000.AbstractC9327Mm1;
import p000.C11890lD1;
import p000.C14208zV0;
import p000.C8754Bx0;
import p000.CV0;
import p000.InterfaceC7539kV;
import p000.JA1;
import p000.SB0;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tB\u0019\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m32050d2 = {"Lcom/facebook/react/common/mapbuffer/ReadableMapBuffer;", "Lcom/facebook/jni/HybridClassBase;", "LCV0;", "Ljava/nio/ByteBuffer;", "buffer", "", "offsetToMapBuffer", "<init>", "(Ljava/nio/ByteBuffer;I)V", "kD1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ReadableMapBuffer extends HybridClassBase implements CV0 {

    /* renamed from: d */
    public static final AV0[] f26760d = AV0.values();

    /* renamed from: a */
    public final ByteBuffer f26761a;

    /* renamed from: b */
    public final int f26762b;

    /* renamed from: c */
    public final int f26763c;

    @InterfaceC7539kV
    private ReadableMapBuffer(ByteBuffer byteBuffer, int i) {
        this.f26761a = byteBuffer;
        this.f26762b = i;
        if (byteBuffer.getShort() != 254) {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.f26763c = byteBuffer.getShort(byteBuffer.position()) & 65535;
    }

    @Override // p000.CV0
    /* renamed from: A */
    public final CV0 mo1214A(int i) {
        return m16168f(m16167d(i, AV0.f243e));
    }

    /* renamed from: a */
    public final int m16165a(int i) {
        CV0.f1949g9.getClass();
        C8754Bx0 c8754Bx0 = C14208zV0.f61853b;
        int i2 = c8754Bx0.f62137a;
        if (i <= c8754Bx0.f62138b && i2 <= i) {
            short s = (short) i;
            int i3 = this.f26763c - 1;
            int i4 = 0;
            while (i4 <= i3) {
                int i5 = (i4 + i3) >>> 1;
                int i6 = this.f26761a.getShort(m16166b(i5)) & 65535;
                int i7 = 65535 & s;
                if (AbstractC10379bz0.m10869u(i6, i7) < 0) {
                    i4 = i5 + 1;
                } else {
                    if (AbstractC10379bz0.m10869u(i6, i7) <= 0) {
                        return i5;
                    }
                    i3 = i5 - 1;
                }
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final int m16166b(int i) {
        return (i * 12) + this.f26762b + 8;
    }

    /* renamed from: d */
    public final int m16167d(int i, AV0 av0) {
        int m16165a = m16165a(i);
        if (m16165a == -1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Key not found: ").toString());
        }
        int i2 = this.f26761a.getShort(m16166b(m16165a) + 2) & 65535;
        AV0 av02 = ((JA1) AbstractC1676ZI.f19141f).enableAndroidTextMeasurementOptimizations() ? f26760d[i2] : AV0.values()[i2];
        if (av02 == av0) {
            return m16166b(m16165a) + 4;
        }
        throw new IllegalStateException(("Expected " + av0 + " for key: " + i + ", found " + av02 + " instead.").toString());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = ((ReadableMapBuffer) obj).f26761a;
        ByteBuffer byteBuffer2 = this.f26761a;
        if (byteBuffer2 == byteBuffer) {
            return true;
        }
        byteBuffer2.rewind();
        byteBuffer.rewind();
        return byteBuffer2.equals(byteBuffer);
    }

    /* renamed from: f */
    public final ReadableMapBuffer m16168f(int i) {
        int m16166b = m16166b(this.f26763c);
        ByteBuffer byteBuffer = this.f26761a;
        int i2 = byteBuffer.getInt(i) + m16166b + 4;
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(i2);
        return new ReadableMapBuffer(duplicate, i2);
    }

    @Override // p000.CV0
    public final boolean getBoolean(int i) {
        return this.f26761a.getInt(m16167d(i, AV0.f239a)) == 1;
    }

    @Override // p000.CV0
    /* renamed from: getCount, reason: from getter */
    public final int getF26763c() {
        return this.f26763c;
    }

    @Override // p000.CV0
    public final double getDouble(int i) {
        return this.f26761a.getDouble(m16167d(i, AV0.f241c));
    }

    @Override // p000.CV0
    public final int getInt(int i) {
        return this.f26761a.getInt(m16167d(i, AV0.f240b));
    }

    @Override // p000.CV0
    public final String getString(int i) {
        return m16169j(m16167d(i, AV0.f242d));
    }

    @Override // p000.CV0
    /* renamed from: h */
    public final boolean mo1215h(int i) {
        return m16165a(i) != -1;
    }

    public final int hashCode() {
        ByteBuffer byteBuffer = this.f26761a;
        byteBuffer.rewind();
        return byteBuffer.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C11890lD1(this);
    }

    /* renamed from: j */
    public final String m16169j(int i) {
        int m16166b = m16166b(this.f26763c);
        ByteBuffer byteBuffer = this.f26761a;
        int i2 = byteBuffer.getInt(i) + m16166b;
        int i3 = byteBuffer.getInt(i2);
        byte[] bArr = new byte[i3];
        byteBuffer.position(i2 + 4);
        byteBuffer.get(bArr, 0, i3);
        return new String(bArr, AbstractC6595fw.f45310a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        AbstractC8207tz.m34801W0(this, sb, null, null, null, new SB0(29), 62);
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }
}
