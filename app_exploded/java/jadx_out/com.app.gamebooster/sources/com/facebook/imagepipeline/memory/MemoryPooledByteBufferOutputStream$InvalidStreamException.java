package com.facebook.imagepipeline.memory;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"com/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "imagepipeline_release"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class MemoryPooledByteBufferOutputStream$InvalidStreamException extends RuntimeException {
    public MemoryPooledByteBufferOutputStream$InvalidStreamException() {
        super("OutputStream no longer valid");
    }
}
