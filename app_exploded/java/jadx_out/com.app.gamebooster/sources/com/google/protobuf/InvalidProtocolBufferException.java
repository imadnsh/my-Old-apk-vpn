package com.google.protobuf;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class InvalidProtocolBufferException extends IOException {

    /* renamed from: a */
    public boolean f27399a;

    public static class InvalidWireTypeException extends InvalidProtocolBufferException {
    }

    /* renamed from: a */
    public static InvalidProtocolBufferException m16642a() {
        return new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    /* renamed from: b */
    public static InvalidProtocolBufferException m16643b() {
        return new InvalidProtocolBufferException("Protocol message had invalid UTF-8.");
    }

    /* renamed from: c */
    public static InvalidWireTypeException m16644c() {
        return new InvalidWireTypeException("Protocol message tag had invalid wire type.");
    }

    /* renamed from: d */
    public static InvalidProtocolBufferException m16645d() {
        return new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
    }

    /* renamed from: e */
    public static InvalidProtocolBufferException m16646e() {
        return new InvalidProtocolBufferException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* renamed from: f */
    public static InvalidProtocolBufferException m16647f() {
        return new InvalidProtocolBufferException("Failed to parse the message.");
    }

    /* renamed from: g */
    public static InvalidProtocolBufferException m16648g() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
