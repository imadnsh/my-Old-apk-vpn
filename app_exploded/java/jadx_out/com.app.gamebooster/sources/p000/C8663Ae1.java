package p000;

import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Ae1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8663Ae1 {

    /* renamed from: c */
    public static volatile boolean f383c;

    /* renamed from: a */
    public static final C8663Ae1 f381a = new C8663Ae1();

    /* renamed from: b */
    public static volatile C0044b f382b = new C0044b();

    /* renamed from: d */
    public static final Object f384d = new Object();

    /* renamed from: Ae1$b */
    public static final class C0044b {

        /* renamed from: a */
        public final C13497v42 f388a = AbstractC13019s81.m34078U(f.f402i);

        /* renamed from: b */
        public final C13497v42 f389b = AbstractC13019s81.m34078U(h.f404i);

        /* renamed from: c */
        public final C13497v42 f390c = AbstractC13019s81.m34078U(d.f400i);

        /* renamed from: d */
        public final C13497v42 f391d = AbstractC13019s81.m34078U(new b());

        /* renamed from: e */
        public final C13497v42 f392e = AbstractC13019s81.m34078U(new a());

        /* renamed from: f */
        public final C13497v42 f393f = AbstractC13019s81.m34078U(new c());

        /* renamed from: g */
        public final C13497v42 f394g = AbstractC13019s81.m34078U(new g());

        /* renamed from: h */
        public final C13497v42 f395h = AbstractC13019s81.m34078U(new e());

        /* renamed from: i */
        public final C13497v42 f396i = AbstractC13019s81.m34078U(new i());

        /* renamed from: Ae1$b$a */
        public static final class a extends EI0 implements InterfaceC13254te0 {
            public a() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    return new U20((ThreadPoolExecutor) C0044b.this.f390c.getValue());
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Using fallback Dispatchers.Default dispatcher: " + e.getMessage(), null);
                    return AbstractC0624JU.f7176a;
                }
            }
        }

        /* renamed from: Ae1$b$b */
        public static final class b extends EI0 implements InterfaceC13254te0 {
            public b() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    return new U20((ThreadPoolExecutor) C0044b.this.f388a.getValue());
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Using fallback Dispatchers.IO dispatcher: " + e.getMessage(), null);
                    return ExecutorC0554IO.f6345b;
                }
            }
        }

        /* renamed from: Ae1$b$c */
        public static final class c extends EI0 implements InterfaceC13254te0 {
            public c() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    Object value = C0044b.this.f389b.getValue();
                    AbstractC10379bz0.m10864p(value, "<get-value>(...)");
                    return new U20((ExecutorService) value);
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Using fallback serialized Dispatchers.IO: " + e.getMessage(), null);
                    ExecutorC0554IO.f6345b.getClass();
                    return C13108sj2.f57178b.mo3538j0(1);
                }
            }
        }

        /* renamed from: Ae1$b$d */
        public static final class d extends EI0 implements InterfaceC13254te0 {

            /* renamed from: i */
            public static final d f400i = new d();

            public d() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new ThreadFactoryC0043a("OneSignal-Default", 0, 2, null));
                    threadPoolExecutor.allowCoreThreadTimeOut(false);
                    return threadPoolExecutor;
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Failed to create Default executor: " + e.getMessage(), null);
                    throw e;
                }
            }
        }

        /* renamed from: Ae1$b$e */
        public static final class e extends EI0 implements InterfaceC13254te0 {
            public e() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                return AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), (AbstractC0685KG) C0044b.this.f392e.getValue()));
            }
        }

        /* renamed from: Ae1$b$f */
        public static final class f extends EI0 implements InterfaceC13254te0 {

            /* renamed from: i */
            public static final f f402i = new f();

            public f() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 3, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(200), new ThreadFactoryC0043a("OneSignal-IO", 4));
                    threadPoolExecutor.allowCoreThreadTimeOut(false);
                    return threadPoolExecutor;
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Failed to create IO executor: " + e.getMessage(), null);
                    throw e;
                }
            }
        }

        /* renamed from: Ae1$b$g */
        public static final class g extends EI0 implements InterfaceC13254te0 {
            public g() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                return AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), (AbstractC0685KG) C0044b.this.f391d.getValue()));
            }
        }

        /* renamed from: Ae1$b$h */
        public static final class h extends EI0 implements InterfaceC13254te0 {

            /* renamed from: i */
            public static final h f404i = new h();

            public h() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                try {
                    return Executors.newSingleThreadExecutor(new ThreadFactoryC0043a("OneSignal-SerialIO", 4));
                } catch (Exception e) {
                    PS0.m5635b("OneSignalDispatchers: Failed to create SerialIO executor: " + e.getMessage(), null);
                    throw e;
                }
            }
        }

        /* renamed from: Ae1$b$i */
        public static final class i extends EI0 implements InterfaceC13254te0 {
            public i() {
                super(0);
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                return AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), (AbstractC0685KG) C0044b.this.f393f.getValue()));
            }
        }
    }

    private C8663Ae1() {
    }

    /* renamed from: a */
    public static C14217zZ1 m257a(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "block");
        return AbstractC13263th0.m34687G((InterfaceC1218SG) f382b.f395h.getValue(), null, null, new C8717Be1(function1, null), 3);
    }

    /* renamed from: b */
    public static C14217zZ1 m258b(Function1 function1) {
        AbstractC10379bz0.m10865q(function1, "block");
        return AbstractC13263th0.m34687G((InterfaceC1218SG) f382b.f394g.getValue(), null, null, new C8771Ce1(function1, null), 3);
    }

    /* renamed from: c */
    public static void m259c(Function1 function1) {
        AbstractC13263th0.m34687G((InterfaceC1218SG) f382b.f396i.getValue(), null, null, new C8825De1(function1, null), 3);
    }

    /* renamed from: d */
    public static void m260d() {
        if (f383c) {
            return;
        }
        synchronized (f384d) {
            if (f383c) {
                return;
            }
            f383c = true;
            try {
                Thread thread = new Thread(new RunnableC0399G6(6), "OneSignal-prewarm");
                thread.setDaemon(true);
                thread.setPriority(3);
                thread.start();
            } catch (Throwable th) {
                synchronized (f384d) {
                    f383c = false;
                    GD0.m2539u(th, new StringBuilder("OneSignalDispatchers.prewarm failed to start daemon: "), th);
                }
            }
        }
    }

    /* renamed from: Ae1$a */
    public static final class ThreadFactoryC0043a implements ThreadFactory {

        /* renamed from: a */
        public final String f385a;

        /* renamed from: b */
        public final int f386b;

        /* renamed from: c */
        public final AtomicInteger f387c;

        public ThreadFactoryC0043a(String str, int i) {
            AbstractC10379bz0.m10865q(str, "namePrefix");
            this.f385a = str;
            this.f386b = i;
            this.f387c = new AtomicInteger(1);
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            AbstractC10379bz0.m10865q(runnable, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
            Thread thread = new Thread(runnable, this.f385a + '-' + this.f387c.getAndIncrement());
            thread.setDaemon(true);
            thread.setPriority(this.f386b);
            return thread;
        }

        public /* synthetic */ ThreadFactoryC0043a(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 5 : i);
        }
    }
}
