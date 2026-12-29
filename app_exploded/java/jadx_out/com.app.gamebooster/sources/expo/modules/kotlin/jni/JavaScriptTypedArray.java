package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.jni.JavaScriptTypedArray;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.C13497v42;
import p000.InterfaceC13254te0;
import p000.Yg2;
import p000.Zg2;

@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096 ¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u0014\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b$\u0010%J \u0010'\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0015H\u0096 ¢\u0006\u0004\b'\u0010(J \u0010)\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0018H\u0096 ¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u0007H\u0096 ¢\u0006\u0004\b+\u0010,J \u0010-\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u001dH\u0096 ¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020 H\u0096 ¢\u0006\u0004\b/\u00100J \u00101\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020#H\u0096 ¢\u0006\u0004\b1\u00102¨\u00063"}, m32050d2 = {"Lexpo/modules/kotlin/jni/JavaScriptTypedArray;", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "LYg2;", "Lcom/facebook/jni/HybridData;", "hybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "getRawKind", "()I", "Ljava/nio/ByteBuffer;", "toDirectBuffer", "()Ljava/nio/ByteBuffer;", "", "buffer", C5126m4.i.f35940O, "size", "LTi2;", "read", "([BII)V", "write", "", "readByte", "(I)B", "", "read2Byte", "(I)S", "read4Byte", "(I)I", "", "read8Byte", "(I)J", "", "readFloat", "(I)F", "", "readDouble", "(I)D", "value", "writeByte", "(IB)V", "write2Byte", "(IS)V", "write4Byte", "(II)V", "write8Byte", "(IJ)V", "writeFloat", "(IF)V", "writeDouble", "(ID)V", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class JavaScriptTypedArray extends JavaScriptObject implements Yg2 {

    /* renamed from: a */
    public final C13497v42 f44520a;

    /* renamed from: b */
    public final C13497v42 f44521b;

    /* renamed from: c */
    public final C13497v42 f44522c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaScriptTypedArray(HybridData hybridData) {
        super(hybridData);
        AbstractC10379bz0.m10865q(hybridData, "hybridData");
        final int i = 0;
        AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: EA0

            /* renamed from: b */
            public final /* synthetic */ JavaScriptTypedArray f3172b;

            {
                this.f3172b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return JavaScriptTypedArray.m29251g(this.f3172b);
                    case 1:
                        return Integer.valueOf((int) this.f3172b.getProperty("length").getDouble());
                    case 2:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteLength").getDouble());
                    default:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteOffset").getDouble());
                }
            }
        });
        final int i2 = 1;
        this.f44520a = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: EA0

            /* renamed from: b */
            public final /* synthetic */ JavaScriptTypedArray f3172b;

            {
                this.f3172b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return JavaScriptTypedArray.m29251g(this.f3172b);
                    case 1:
                        return Integer.valueOf((int) this.f3172b.getProperty("length").getDouble());
                    case 2:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteLength").getDouble());
                    default:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteOffset").getDouble());
                }
            }
        });
        final int i3 = 2;
        this.f44521b = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: EA0

            /* renamed from: b */
            public final /* synthetic */ JavaScriptTypedArray f3172b;

            {
                this.f3172b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return JavaScriptTypedArray.m29251g(this.f3172b);
                    case 1:
                        return Integer.valueOf((int) this.f3172b.getProperty("length").getDouble());
                    case 2:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteLength").getDouble());
                    default:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteOffset").getDouble());
                }
            }
        });
        final int i4 = 3;
        this.f44522c = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: EA0

            /* renamed from: b */
            public final /* synthetic */ JavaScriptTypedArray f3172b;

            {
                this.f3172b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return JavaScriptTypedArray.m29251g(this.f3172b);
                    case 1:
                        return Integer.valueOf((int) this.f3172b.getProperty("length").getDouble());
                    case 2:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteLength").getDouble());
                    default:
                        return Integer.valueOf((int) this.f3172b.getProperty("byteOffset").getDouble());
                }
            }
        });
    }

    /* renamed from: g */
    public static Zg2 m29251g(JavaScriptTypedArray javaScriptTypedArray) {
        int rawKind = javaScriptTypedArray.getRawKind();
        for (Zg2 zg2 : Zg2.f19500c) {
            if (zg2.f19501a == rawKind) {
                return zg2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final native int getRawKind();

    @Override // p000.Yg2
    /* renamed from: a */
    public final int mo270a() {
        return ((Number) this.f44522c.getValue()).intValue();
    }

    @Override // p000.Yg2
    /* renamed from: d */
    public final int mo272d() {
        return ((Number) this.f44521b.getValue()).intValue();
    }

    @Override // p000.Yg2
    public final int getLength() {
        return ((Number) this.f44520a.getValue()).intValue();
    }

    public native void read(byte[] buffer, int position, int size);

    public native short read2Byte(int position);

    public native int read4Byte(int position);

    public native long read8Byte(int position);

    public native byte readByte(int position);

    public native double readDouble(int position);

    public native float readFloat(int position);

    @Override // p000.Yg2
    public native ByteBuffer toDirectBuffer();

    @Override // p000.Yg2
    public native void write(byte[] buffer, int position, int size);

    public native void write2Byte(int position, short value);

    public native void write4Byte(int position, int value);

    public native void write8Byte(int position, long value);

    public native void writeByte(int position, byte value);

    public native void writeDouble(int position, double value);

    public native void writeFloat(int position, float value);
}
