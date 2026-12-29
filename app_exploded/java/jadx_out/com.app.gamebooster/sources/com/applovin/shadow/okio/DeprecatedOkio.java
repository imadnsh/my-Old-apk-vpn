package com.applovin.shadow.okio;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.util.Arrays;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7607lR;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J)\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J)\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015\"\u00020\u0016H\u0007¢\u0006\u0002\u0010\u001a¨\u0006\u001b"}, m32050d2 = {"Lcom/applovin/shadow/okio/-DeprecatedOkio;", "", "()V", "appendingSink", "Lcom/applovin/shadow/okio/Sink;", "file", "Ljava/io/File;", "blackhole", "buffer", "Lcom/applovin/shadow/okio/BufferedSink;", "sink", "Lcom/applovin/shadow/okio/BufferedSource;", "source", "Lcom/applovin/shadow/okio/Source;", "outputStream", "Ljava/io/OutputStream;", "socket", "Ljava/net/Socket;", "path", "Ljava/nio/file/Path;", "options", "", "Ljava/nio/file/OpenOption;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/Sink;", "inputStream", "Ljava/io/InputStream;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/Source;", "com.applovin.shadow.okio"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.applovin.shadow.okio.-DeprecatedOkio, reason: invalid class name */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class DeprecatedOkio {
    public static final DeprecatedOkio INSTANCE = new DeprecatedOkio();

    private DeprecatedOkio() {
    }

    @InterfaceC7607lR
    public final Sink appendingSink(File file) {
        AbstractC10379bz0.m10865q(file, "file");
        return Okio.appendingSink(file);
    }

    @InterfaceC7607lR
    public final Sink blackhole() {
        return Okio.blackhole();
    }

    @InterfaceC7607lR
    public final BufferedSink buffer(Sink sink) {
        AbstractC10379bz0.m10865q(sink, "sink");
        return Okio.buffer(sink);
    }

    @InterfaceC7607lR
    public final Sink sink(File file) {
        AbstractC10379bz0.m10865q(file, "file");
        return Okio__JvmOkioKt.sink$default(file, false, 1, null);
    }

    @InterfaceC7607lR
    public final Source source(File file) {
        AbstractC10379bz0.m10865q(file, "file");
        return Okio.source(file);
    }

    @InterfaceC7607lR
    public final BufferedSource buffer(Source source) {
        AbstractC10379bz0.m10865q(source, "source");
        return Okio.buffer(source);
    }

    @InterfaceC7607lR
    public final Sink sink(OutputStream outputStream) {
        AbstractC10379bz0.m10865q(outputStream, "outputStream");
        return Okio.sink(outputStream);
    }

    @InterfaceC7607lR
    public final Source source(InputStream inputStream) {
        AbstractC10379bz0.m10865q(inputStream, "inputStream");
        return Okio.source(inputStream);
    }

    @InterfaceC7607lR
    public final Sink sink(java.nio.file.Path path, OpenOption... openOptionArr) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(openOptionArr, "options");
        return Okio.sink(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @InterfaceC7607lR
    public final Source source(java.nio.file.Path path, OpenOption... openOptionArr) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(openOptionArr, "options");
        return Okio.source(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @InterfaceC7607lR
    public final Sink sink(Socket socket) {
        AbstractC10379bz0.m10865q(socket, "socket");
        return Okio.sink(socket);
    }

    @InterfaceC7607lR
    public final Source source(Socket socket) {
        AbstractC10379bz0.m10865q(socket, "socket");
        return Okio.source(socket);
    }
}
