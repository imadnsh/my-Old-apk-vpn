package com.margelo.nitro.core;

import android.hardware.HardwareBuffer;
import androidx.annotation.Keep;
import com.facebook.jni.HybridData;
import com.margelo.nitro.utils.HardwareBufferUtils;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C0980Oh;
import p000.InterfaceC7539kV;
import p000.O50;

@InterfaceC7539kV
@Keep
@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000e\b\u0007\u0018\u0000 /2\u00020\u0001:\u00010B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0011\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0013\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0011\u001a\u00020\t2\n\u0010\u0010\u001a\u00060\u0001j\u0002`\u000fH\u0083 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0082 ¢\u0006\u0004\b\u0015\u0010\u0016J\u0014\u0010\u0017\u001a\u00060\u0001j\u0002`\u000fH\u0082 ¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0013H\u0083 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0013H\u0083 ¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0013H\u0083 ¢\u0006\u0004\b\u001c\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u001dH\u0083 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"J\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b*\u0010\u001aR\u0011\u0010+\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u0011\u0010,\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b,\u0010\u001aR\u0011\u0010.\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001f¨\u00061"}, m32050d2 = {"Lcom/margelo/nitro/core/ArrayBuffer;", "", "Ljava/nio/ByteBuffer;", "byteBuffer", "<init>", "(Ljava/nio/ByteBuffer;)V", "Landroid/hardware/HardwareBuffer;", "hardwareBuffer", "(Landroid/hardware/HardwareBuffer;)V", "Lcom/facebook/jni/HybridData;", "hybridData", "(Lcom/facebook/jni/HybridData;)V", "buffer", "initHybrid", "(Ljava/nio/ByteBuffer;)Lcom/facebook/jni/HybridData;", "Lcom/margelo/nitro/core/BoxedHardwareBuffer;", "hardwareBufferBoxed", "initHybridBoxedHardwareBuffer", "(Ljava/lang/Object;)Lcom/facebook/jni/HybridData;", "", "copyIfNeeded", "getByteBuffer", "(Z)Ljava/nio/ByteBuffer;", "getHardwareBufferBoxed", "()Ljava/lang/Object;", "getIsOwner", "()Z", "getIsByteBuffer", "getIsHardwareBuffer", "", "getBufferSize", "()I", "getBuffer", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "", "toByteArray", "()[B", "asOwning", "()Lcom/margelo/nitro/core/ArrayBuffer;", "mHybridData", "Lcom/facebook/jni/HybridData;", "isOwner", "isByteBuffer", "isHardwareBuffer", "getSize", "size", "Companion", "Oh", "react-native-nitro-modules_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ArrayBuffer {
    public static final C0980Oh Companion = new C0980Oh();
    private final HybridData mHybridData;

    public ArrayBuffer(ByteBuffer byteBuffer) {
        AbstractC10379bz0.m10865q(byteBuffer, "byteBuffer");
        if (!byteBuffer.isDirect()) {
            throw new Error("ArrayBuffers can only be created from direct ByteBuffers, and the given ByteBuffer is not direct!");
        }
        this.mHybridData = initHybrid(byteBuffer);
    }

    @O50
    private final native int getBufferSize();

    private final native ByteBuffer getByteBuffer(boolean copyIfNeeded);

    private final native Object getHardwareBufferBoxed();

    @O50
    private final native boolean getIsByteBuffer();

    @O50
    private final native boolean getIsHardwareBuffer();

    @O50
    private final native boolean getIsOwner();

    private final native HybridData initHybrid(ByteBuffer buffer);

    private final native HybridData initHybridBoxedHardwareBuffer(Object hardwareBufferBoxed);

    public final ArrayBuffer asOwning() {
        Object copyHardwareBuffer;
        if (isOwner()) {
            return this;
        }
        Companion.getClass();
        if (isHardwareBuffer()) {
            try {
                HardwareBuffer hardwareBuffer = getHardwareBuffer();
                AbstractC10379bz0.m10865q(hardwareBuffer, "hardwareBuffer");
                HardwareBufferUtils.Companion.getClass();
                copyHardwareBuffer = HardwareBufferUtils.copyHardwareBuffer(hardwareBuffer);
                AbstractC10379bz0.m10863o(copyHardwareBuffer, "null cannot be cast to non-null type android.hardware.HardwareBuffer");
                return new ArrayBuffer((HardwareBuffer) copyHardwareBuffer);
            } catch (Throwable th) {
                AbstractC6925S.m30742A("ArrayBuffer", "Failed to copy HardwareBuffer, falling back to ByteBuffer copy...", th);
            }
        }
        ByteBuffer buffer = getBuffer(false);
        AbstractC10379bz0.m10865q(buffer, "byteBuffer");
        ByteBuffer duplicate = buffer.duplicate();
        duplicate.rewind();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(duplicate.remaining());
        allocateDirect.put(duplicate);
        allocateDirect.flip();
        return new ArrayBuffer(allocateDirect);
    }

    public final ByteBuffer getBuffer(boolean copyIfNeeded) {
        ByteBuffer duplicate = getByteBuffer(copyIfNeeded).duplicate();
        duplicate.order(ByteOrder.nativeOrder());
        duplicate.clear();
        return duplicate;
    }

    public final HardwareBuffer getHardwareBuffer() {
        Object hardwareBufferBoxed = getHardwareBufferBoxed();
        AbstractC10379bz0.m10863o(hardwareBufferBoxed, "null cannot be cast to non-null type android.hardware.HardwareBuffer");
        return (HardwareBuffer) hardwareBufferBoxed;
    }

    public final int getSize() {
        return getBufferSize();
    }

    public final boolean isByteBuffer() {
        return getIsByteBuffer();
    }

    public final boolean isHardwareBuffer() {
        return getIsHardwareBuffer();
    }

    public final boolean isOwner() {
        return getIsOwner();
    }

    public final byte[] toByteArray() {
        ByteBuffer buffer = getBuffer(false);
        if (buffer.hasArray()) {
            byte[] array = buffer.array();
            if (array.length == getSize() && buffer.arrayOffset() == 0) {
                return array;
            }
        }
        byte[] bArr = new byte[getSize()];
        buffer.get(bArr);
        return bArr;
    }

    public ArrayBuffer(HardwareBuffer hardwareBuffer) {
        AbstractC10379bz0.m10865q(hardwareBuffer, "hardwareBuffer");
        if (!hardwareBuffer.isClosed()) {
            this.mHybridData = initHybridBoxedHardwareBuffer(hardwareBuffer);
            return;
        }
        throw new Error("Cannot create ArrayBuffer from an already-closed HardwareBuffer!");
    }

    @InterfaceC7539kV
    @Keep
    private ArrayBuffer(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
