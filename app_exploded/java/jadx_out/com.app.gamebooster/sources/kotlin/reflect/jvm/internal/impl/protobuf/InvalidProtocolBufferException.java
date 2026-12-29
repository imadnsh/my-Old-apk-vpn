package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import p000.AbstractC0200D1;
import p000.AbstractC9420Of0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class InvalidProtocolBufferException extends IOException {

    /* renamed from: a */
    public AbstractC0200D1 f51159a;

    public InvalidProtocolBufferException(String str) {
        super(str);
        this.f51159a = null;
    }

    /* renamed from: b */
    public static InvalidProtocolBufferException m32057b() {
        return new InvalidProtocolBufferException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either than the input has been truncated or that an embedded message misreported its own length.");
    }

    /* renamed from: a */
    public final void m32058a(AbstractC9420Of0 abstractC9420Of0) {
        this.f51159a = abstractC9420Of0;
    }
}
