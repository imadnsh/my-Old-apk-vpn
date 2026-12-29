package com.safedk.android.utils;

import android.util.Base64;
import com.safedk.android.analytics.reporters.CrashReporter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* renamed from: com.safedk.android.utils.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5667i {

    /* renamed from: a */
    private static final String f41188a = "SerializingUtils";

    /* renamed from: a */
    public static String m26876a(Object obj) {
        Closeable closeable;
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        String str = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            synchronized (obj) {
                                objectOutputStream.writeObject(obj);
                            }
                            objectOutputStream.flush();
                            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                            try {
                                C5672n.m26968a((Closeable) objectOutputStream);
                                C5672n.m26968a((Closeable) byteArrayOutputStream);
                                return encodeToString;
                            } catch (Throwable th) {
                                th = th;
                                str = encodeToString;
                                Logger.m26788d(f41188a, "failed during serializing object : ", th.getMessage(), " for object : ", obj, th);
                                new CrashReporter().caughtException(th);
                                return str;
                            }
                        } catch (IOException e) {
                            e = e;
                            Logger.m26788d(f41188a, "failed during serialization object: ", obj, " : ", e.getMessage(), e);
                            C5672n.m26968a((Closeable) objectOutputStream);
                            C5672n.m26968a((Closeable) byteArrayOutputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        objectOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        C5672n.m26968a(closeable);
                        C5672n.m26968a((Closeable) byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e3) {
                e = e3;
                byteArrayOutputStream = null;
                objectOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                closeable = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: a */
    public static Object m26875a(String str) throws ClassNotFoundException, IOException {
        ByteArrayInputStream byteArrayInputStream;
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 2));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            Object readObject = objectInputStream.readObject();
            C5672n.m26968a((Closeable) objectInputStream);
            C5672n.m26968a((Closeable) byteArrayInputStream);
            return readObject;
        } catch (Throwable th3) {
            objectInputStream2 = objectInputStream;
            th = th3;
            C5672n.m26968a((Closeable) objectInputStream2);
            C5672n.m26968a((Closeable) byteArrayInputStream);
            throw th;
        }
    }
}
