package io.sentry;

import io.sentry.vendor.gson.stream.EnumC7412b;
import java.io.Closeable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;

/* renamed from: io.sentry.o1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public interface InterfaceC7258o1 extends Closeable {
    /* renamed from: B */
    Object mo30527B(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0);

    /* renamed from: K */
    Integer mo30528K();

    /* renamed from: N */
    Long mo30529N();

    /* renamed from: O */
    String mo30530O();

    /* renamed from: P */
    HashMap mo30531P(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0);

    /* renamed from: Z */
    Float mo30532Z();

    void beginArray();

    void beginObject();

    /* renamed from: c0 */
    Object mo30534c0();

    void endArray();

    void endObject();

    /* renamed from: f0 */
    ArrayList mo30536f0(ILogger iLogger, InterfaceC7427z0 interfaceC7427z0);

    boolean hasNext();

    double nextDouble();

    float nextFloat();

    int nextInt();

    long nextLong();

    String nextName();

    String nextString();

    /* renamed from: o */
    void mo30540o(ILogger iLogger, AbstractMap abstractMap, String str);

    EnumC7412b peek();

    /* renamed from: r */
    TimeZone mo30541r(ILogger iLogger);

    void setLenient(boolean z);

    void skipValue();

    /* renamed from: v */
    Double mo30542v();

    /* renamed from: w */
    Date mo30543w(ILogger iLogger);

    /* renamed from: y */
    Boolean mo30544y();
}
