package io.sentry.util;

import com.adjust.sdk.Constants;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7251n0;
import io.sentry.protocol.C7280J;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* renamed from: io.sentry.util.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7388d {

    /* renamed from: a */
    public static final Charset f49416a = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public static ArrayList m31287a(AtomicIntegerArray atomicIntegerArray) {
        int length = atomicIntegerArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(Integer.valueOf(atomicIntegerArray.get(i)));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static long m31288b(InterfaceC7251n0 interfaceC7251n0, ILogger iLogger, InterfaceC6831M0 interfaceC6831M0) {
        try {
            C7387c c7387c = new C7387c();
            interfaceC7251n0.mo30580c(interfaceC6831M0, c7387c);
            return c7387c.f49415a;
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Could not calculate size of serializable", th);
            return 0L;
        }
    }

    /* renamed from: c */
    public static byte[] m31289c(InterfaceC7251n0 interfaceC7251n0, ILogger iLogger, C7280J c7280j) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f49416a));
                try {
                    interfaceC7251n0.mo30580c(c7280j, bufferedWriter);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Could not serialize serializable", th);
            return null;
        }
    }

    /* renamed from: d */
    public static HashMap m31290d(Calendar calendar) {
        HashMap hashMap = new HashMap();
        hashMap.put("year", Integer.valueOf(calendar.get(1)));
        hashMap.put("month", Integer.valueOf(calendar.get(2)));
        hashMap.put("dayOfMonth", Integer.valueOf(calendar.get(5)));
        hashMap.put("hourOfDay", Integer.valueOf(calendar.get(11)));
        hashMap.put("minute", Integer.valueOf(calendar.get(12)));
        hashMap.put("second", Integer.valueOf(calendar.get(13)));
        return hashMap;
    }
}
