package com.applovin.impl;

import android.os.Process;
import com.applovin.impl.sdk.C2782l;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p000.InterfaceC0082BE;

/* renamed from: com.applovin.impl.g4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2587g4 {

    /* renamed from: a */
    private final PriorityBlockingQueue f24168a = new PriorityBlockingQueue();

    /* renamed from: b */
    private final C2782l f24169b;

    /* renamed from: com.applovin.impl.g4$b */
    public static class b extends Thread {

        /* renamed from: a */
        private final BlockingQueue f24170a;

        /* renamed from: b */
        private final C2782l f24171b;

        /* renamed from: a */
        private void m12367a() {
            m12369b((c) this.f24170a.take());
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    m12367a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i, C2782l c2782l) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            }
            if (c2782l == null) {
                throw new IllegalArgumentException("No sdk specified");
            }
            this.f24170a = blockingQueue;
            this.f24171b = c2782l;
            setPriority(((Integer) c2782l.m14652a(C2548c5.f23566S)).intValue());
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x00f3 A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #14 {all -> 0x00ff, blocks: (B:55:0x00db, B:57:0x00f3, B:71:0x013a), top: B:54:0x00db }] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x016d  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void m12369b(com.applovin.impl.C2587g4.c r20) {
            /*
                Method dump skipped, instructions count: 431
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2587g4.b.m12369b(com.applovin.impl.g4$c):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m12368a(c cVar, d dVar) {
            cVar.f24178f.accept(dVar);
        }

        /* renamed from: a */
        private HttpURLConnection m12366a(c cVar) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.f24173a).openConnection();
            httpURLConnection.setRequestMethod(cVar.f24174b);
            httpURLConnection.setConnectTimeout(cVar.f24177e);
            httpURLConnection.setReadTimeout(cVar.f24177e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.f24175c.isEmpty()) {
                for (Map.Entry entry : cVar.f24175c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    /* renamed from: com.applovin.impl.g4$c */
    public static class c implements Comparable {

        /* renamed from: i */
        private static final AtomicInteger f24172i = new AtomicInteger();

        /* renamed from: a */
        private final String f24173a;

        /* renamed from: b */
        private final String f24174b;

        /* renamed from: c */
        private final Map f24175c;

        /* renamed from: d */
        private final byte[] f24176d;

        /* renamed from: e */
        private final int f24177e;

        /* renamed from: f */
        private final InterfaceC0082BE f24178f;

        /* renamed from: g */
        private final Executor f24179g;

        /* renamed from: h */
        private final int f24180h;

        /* renamed from: com.applovin.impl.g4$c$a */
        public static class a {

            /* renamed from: a */
            private String f24181a;

            /* renamed from: b */
            private String f24182b;

            /* renamed from: c */
            private Map f24183c = new HashMap();

            /* renamed from: d */
            private byte[] f24184d;

            /* renamed from: e */
            private int f24185e;

            /* renamed from: f */
            private InterfaceC0082BE f24186f;

            /* renamed from: g */
            private Executor f24187g;

            /* renamed from: a */
            public a m12388a(String str) {
                this.f24181a = str;
                return this;
            }

            /* renamed from: b */
            public a m12394b(String str) {
                this.f24182b = str;
                return this;
            }

            /* renamed from: a */
            public a m12390a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.f24183c = map;
                return this;
            }

            /* renamed from: a */
            public a m12389a(String str, String str2) {
                this.f24183c.put(str, str2);
                return this;
            }

            /* renamed from: a */
            public a m12392a(byte[] bArr) {
                this.f24184d = bArr;
                return this;
            }

            /* renamed from: a */
            public a m12386a(int i) {
                this.f24185e = i;
                return this;
            }

            /* renamed from: a */
            public a m12387a(InterfaceC0082BE interfaceC0082BE) {
                this.f24186f = interfaceC0082BE;
                return this;
            }

            /* renamed from: a */
            public a m12391a(Executor executor) {
                this.f24187g = executor;
                return this;
            }

            /* renamed from: a */
            public c m12393a() {
                return new c(this);
            }
        }

        @Override // java.lang.Comparable
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.f24180h - cVar.f24180h;
        }

        private c(a aVar) {
            this.f24173a = aVar.f24181a;
            this.f24174b = aVar.f24182b;
            this.f24175c = aVar.f24183c != null ? aVar.f24183c : Collections.EMPTY_MAP;
            this.f24176d = aVar.f24184d;
            this.f24177e = aVar.f24185e;
            this.f24178f = aVar.f24186f;
            this.f24179g = aVar.f24187g;
            this.f24180h = f24172i.incrementAndGet();
        }
    }

    /* renamed from: com.applovin.impl.g4$d */
    public static class d {

        /* renamed from: a */
        private final int f24188a;

        /* renamed from: b */
        private final byte[] f24189b;

        /* renamed from: c */
        private final byte[] f24190c;

        /* renamed from: d */
        private final long f24191d;

        /* renamed from: e */
        private final Throwable f24192e;

        /* renamed from: com.applovin.impl.g4$d$a */
        public static class a {

            /* renamed from: a */
            private int f24193a;

            /* renamed from: b */
            private byte[] f24194b;

            /* renamed from: c */
            private byte[] f24195c;

            /* renamed from: d */
            private long f24196d;

            /* renamed from: e */
            private Throwable f24197e;

            /* renamed from: a */
            public a m12406a(int i) {
                this.f24193a = i;
                return this;
            }

            /* renamed from: b */
            public a m12411b(byte[] bArr) {
                this.f24195c = bArr;
                return this;
            }

            /* renamed from: a */
            public a m12409a(byte[] bArr) {
                this.f24194b = bArr;
                return this;
            }

            /* renamed from: a */
            public a m12408a(Throwable th) {
                this.f24197e = th;
                return this;
            }

            /* renamed from: a */
            public a m12407a(long j) {
                this.f24196d = j;
                return this;
            }

            /* renamed from: a */
            public d m12410a() {
                return new d(this);
            }
        }

        /* renamed from: a */
        public static a m12395a() {
            return new a();
        }

        /* renamed from: b */
        public int m12396b() {
            return this.f24188a;
        }

        /* renamed from: c */
        public int m12397c() {
            Throwable th = this.f24192e;
            if (th == null) {
                return this.f24188a;
            }
            throw th;
        }

        /* renamed from: d */
        public byte[] m12398d() {
            Throwable th = this.f24192e;
            if (th == null) {
                return this.f24189b;
            }
            throw th;
        }

        /* renamed from: e */
        public long m12399e() {
            return this.f24191d;
        }

        /* renamed from: f */
        public byte[] m12400f() {
            return this.f24190c;
        }

        private d(a aVar) {
            this.f24188a = aVar.f24193a;
            this.f24189b = aVar.f24194b;
            this.f24190c = aVar.f24195c;
            this.f24191d = aVar.f24196d;
            this.f24192e = aVar.f24197e;
        }
    }

    public C2587g4(C2782l c2782l) {
        this.f24169b = c2782l;
    }

    /* renamed from: a */
    public void m12364a() {
        for (int i = 0; i < ((Integer) this.f24169b.m14652a(C2548c5.f23558R)).intValue(); i++) {
            new b(this.f24168a, i, this.f24169b).start();
        }
    }

    /* renamed from: a */
    public void m12365a(c cVar) {
        if (cVar != null) {
            this.f24168a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
