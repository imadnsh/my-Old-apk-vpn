package com.facebook.soloader;

import android.os.StrictMode;
import android.os.Trace;
import com.ironsource.C5126m4;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000.AbstractC0804Lz;
import p000.AbstractC12108md1;
import p000.AbstractC12586pY0;
import p000.AbstractC12937rh0;
import p000.AbstractC13019s81;
import p000.C13158t01;
import p000.C13785ws0;
import p000.C8109sZ;
import p000.InterfaceC11782kd1;
import p000.InterfaceC8032rZ;

/* renamed from: com.facebook.soloader.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC2949d {

    /* renamed from: a */
    public static final C13785ws0 f26885a;

    static {
        new ReentrantReadWriteLock();
        C13785ws0 c13785ws0 = new C13785ws0();
        c13785ws0.add("libEGL.so");
        c13785ws0.add("libGLESv2.so");
        c13785ws0.add("libGLESv3.so");
        c13785ws0.add("libOpenSLES.so");
        c13785ws0.add("libandroid.so");
        c13785ws0.add("libc.so");
        c13785ws0.add("libdl.so");
        c13785ws0.add("libjnigraphics.so");
        c13785ws0.add("liblog.so");
        c13785ws0.add("libm.so");
        c13785ws0.add("libstdc++.so");
        c13785ws0.add("libz.so");
        f26885a = c13785ws0;
    }

    /* renamed from: a */
    public static String[] m16288a(String str, InterfaceC8032rZ interfaceC8032rZ) {
        boolean z = SoLoader.f26862a;
        if (z) {
            Api18TraceUtils.m16263a("soloader.NativeDeps.getDependencies[", str, C5126m4.j.f36039e);
        }
        AtomicReference atomicReference = AbstractC12108md1.f52614a;
        InterfaceC11782kd1[] interfaceC11782kd1Arr = (InterfaceC11782kd1[]) atomicReference.get();
        if (interfaceC11782kd1Arr != null && interfaceC11782kd1Arr.length > 0) {
            InterfaceC11782kd1 interfaceC11782kd1 = interfaceC11782kd1Arr[0];
            throw null;
        }
        try {
            try {
                String[] m34125z = AbstractC13019s81.m34125z(interfaceC8032rZ);
                InterfaceC11782kd1[] interfaceC11782kd1Arr2 = (InterfaceC11782kd1[]) atomicReference.get();
                if (interfaceC11782kd1Arr2 != null && interfaceC11782kd1Arr2.length > 0) {
                    InterfaceC11782kd1 interfaceC11782kd12 = interfaceC11782kd1Arr2[0];
                    throw null;
                }
                if (z) {
                    Trace.endSection();
                }
                return m34125z;
            } catch (C13158t01 e) {
                throw AbstractC12937rh0.m33923q(str, e);
            } catch (Error e2) {
                throw e2;
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            InterfaceC11782kd1[] interfaceC11782kd1Arr3 = (InterfaceC11782kd1[]) AbstractC12108md1.f52614a.get();
            if (interfaceC11782kd1Arr3 != null && interfaceC11782kd1Arr3.length > 0) {
                InterfaceC11782kd1 interfaceC11782kd13 = interfaceC11782kd1Arr3[0];
                throw null;
            }
            if (SoLoader.f26862a) {
                Trace.endSection();
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static void m16289b(String str, C8109sZ c8109sZ, int i, StrictMode.ThreadPolicy threadPolicy) {
        String[] m16288a = m16288a(str, c8109sZ);
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Loading ", str, "'s dependencies: ");
        m4597n.append(Arrays.toString(m16288a));
        AbstractC12586pY0.m33284l(m4597n.toString());
        for (String str2 : m16288a) {
            if (!str2.startsWith("/") && !f26885a.contains(str2)) {
                SoLoader.m16275l(str2, i, threadPolicy);
            }
        }
    }
}
