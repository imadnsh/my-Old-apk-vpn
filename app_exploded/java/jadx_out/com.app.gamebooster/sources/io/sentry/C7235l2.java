package io.sentry;

import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.C7273C;
import io.sentry.protocol.C7275E;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7306v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: io.sentry.l2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7235l2 {

    /* renamed from: a */
    public final C6871W1 f48863a;

    /* renamed from: c */
    public static C7306v m31181c(Throwable th, C7296o c7296o, Long l, List list, boolean z) {
        Package r0 = th.getClass().getPackage();
        String name = th.getClass().getName();
        C7306v c7306v = new C7306v();
        String message = th.getMessage();
        if (r0 != null) {
            name = name.replace(r0.getName() + ".", "");
        }
        String name2 = r0 != null ? r0.getName() : null;
        if (list != null && !list.isEmpty()) {
            C7273C c7273c = new C7273C(list);
            if (z) {
                c7273c.f48944c = Boolean.TRUE;
            }
            c7306v.f49156e = c7273c;
        }
        c7306v.f49155d = l;
        c7306v.f49152a = name;
        c7306v.f49157f = c7296o;
        c7306v.f49154c = name2;
        c7306v.f49153b = message;
        return c7306v;
    }

    /* renamed from: a */
    public void m31182a(Throwable th, AtomicInteger atomicInteger, HashSet hashSet, ArrayDeque arrayDeque, String str) {
        Thread currentThread;
        C7296o c7296o;
        boolean z;
        int i = atomicInteger.get();
        String str2 = str;
        while (th != null && hashSet.add(th)) {
            if (str2 == null) {
                str2 = "chained";
            }
            if (th instanceof ExceptionMechanismException) {
                ExceptionMechanismException exceptionMechanismException = (ExceptionMechanismException) th;
                C7296o c7296o2 = exceptionMechanismException.f48688a;
                Throwable th2 = exceptionMechanismException.f48689b;
                currentThread = exceptionMechanismException.f48690c;
                z = exceptionMechanismException.f48691d;
                th = th2;
                c7296o = c7296o2;
            } else {
                C7296o c7296o3 = new C7296o();
                currentThread = Thread.currentThread();
                c7296o = c7296o3;
                z = false;
            }
            C7306v m31181c = m31181c(th, c7296o, currentThread != null ? Long.valueOf(currentThread.getId()) : null, this.f48863a.m30638i(th.getStackTrace(), Boolean.FALSE.equals(c7296o.f49093d)), z);
            ArrayDeque arrayDeque2 = arrayDeque;
            arrayDeque2.addFirst(m31181c);
            if (c7296o.f49090a == null) {
                c7296o.f49090a = str2;
            }
            if (atomicInteger.get() >= 0) {
                c7296o.f49098i = Integer.valueOf(i);
            }
            i = atomicInteger.incrementAndGet();
            c7296o.f49097h = Integer.valueOf(i);
            Throwable[] suppressed = th.getSuppressed();
            if (suppressed != null && suppressed.length > 0) {
                int length = suppressed.length;
                int i2 = 0;
                while (i2 < length) {
                    m31182a(suppressed[i2], atomicInteger, hashSet, arrayDeque2, "suppressed");
                    i2++;
                    arrayDeque2 = arrayDeque;
                }
            }
            th = th.getCause();
            str2 = null;
        }
    }

    /* renamed from: b */
    public ArrayList m31183b(Map map, ArrayList arrayList, boolean z, boolean z2) {
        ArrayList m30638i;
        Thread currentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!map.containsKey(currentThread)) {
            map.put(currentThread, currentThread.getStackTrace());
        }
        for (Map.Entry entry : map.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            boolean z3 = (thread == currentThread && !z) || !(arrayList == null || !arrayList.contains(Long.valueOf(thread.getId())) || z);
            StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
            Thread thread2 = (Thread) entry.getKey();
            C7275E c7275e = new C7275E();
            c7275e.f48950c = thread2.getName();
            c7275e.f48949b = Integer.valueOf(thread2.getPriority());
            c7275e.f48948a = Long.valueOf(thread2.getId());
            c7275e.f48954g = Boolean.valueOf(thread2.isDaemon());
            c7275e.f48951d = thread2.getState().name();
            c7275e.f48952e = Boolean.valueOf(z3);
            if (z2 && (m30638i = this.f48863a.m30638i(stackTraceElementArr, false)) != null && !m30638i.isEmpty()) {
                C7273C c7273c = new C7273C(m30638i);
                c7273c.f48944c = Boolean.TRUE;
                c7275e.f48956i = c7273c;
            }
            arrayList2.add(c7275e);
        }
        return arrayList2;
    }
}
