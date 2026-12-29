package p000;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import com.safedk.android.utils.C5668j;
import io.sentry.android.core.AbstractC6925S;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: uJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13372uJ1 {
    public static final C13209tJ1 Companion = new C13209tJ1();
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private AbstractC8191tk autoCloser;
    private final Map<String, Object> backingFieldMap;
    private InterfaceC13820x32 internalOpenHelper;
    private Executor internalQueryExecutor;
    private Executor internalTransactionExecutor;
    protected List<? extends C0260Dx> mCallbacks;
    protected volatile InterfaceC13494v32 mDatabase;
    private final Map<Class<?>, Object> typeConverters;
    private boolean writeAheadLoggingEnabled;
    private final C12336nz0 invalidationTracker = createInvalidationTracker();
    private Map<Class<Object>, Object> autoMigrationSpecs = new LinkedHashMap();
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();

    public AbstractC13372uJ1() {
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        AbstractC10379bz0.m10864p(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.backingFieldMap = synchronizedMap;
        this.typeConverters = new LinkedHashMap();
    }

    public static final void access$internalBeginTransaction(AbstractC13372uJ1 abstractC13372uJ1) {
        abstractC13372uJ1.assertNotMainThread();
        InterfaceC13494v32 mo29804U = abstractC13372uJ1.getOpenHelper().mo29804U();
        abstractC13372uJ1.getInvalidationTracker().m32887f(mo29804U);
        if (mo29804U.mo11079e0()) {
            mo29804U.mo11084u();
        } else {
            mo29804U.mo11080k();
        }
    }

    /* renamed from: b */
    public static Object m34875b(Class cls, InterfaceC13820x32 interfaceC13820x32) {
        if (cls.isInstance(interfaceC13820x32)) {
            return interfaceC13820x32;
        }
        if (interfaceC13820x32 instanceof InterfaceC0833MQ) {
            return m34875b(cls, ((InterfaceC0833MQ) interfaceC13820x32).getDelegate());
        }
        return null;
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @InterfaceC7607lR
    public static /* synthetic */ void getMDatabase$annotations() {
    }

    public static /* synthetic */ void isOpen$annotations() {
    }

    public static /* synthetic */ Cursor query$default(AbstractC13372uJ1 abstractC13372uJ1, InterfaceC14145z32 interfaceC14145z32, CancellationSignal cancellationSignal, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i & 2) != 0) {
            cancellationSignal = null;
        }
        return abstractC13372uJ1.query(interfaceC14145z32, cancellationSignal);
    }

    /* renamed from: a */
    public final void m34876a() {
        getOpenHelper().mo29804U().mo11085x();
        if (inTransaction()) {
            return;
        }
        C12336nz0 invalidationTracker = getInvalidationTracker();
        if (invalidationTracker.f53676f.compareAndSet(false, true)) {
            invalidationTracker.f53671a.getQueryExecutor().execute(invalidationTracker.f53684n);
        }
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (!inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @InterfaceC7607lR
    public void beginTransaction() {
        assertNotMainThread();
        assertNotMainThread();
        InterfaceC13494v32 mo29804U = getOpenHelper().mo29804U();
        getInvalidationTracker().m32887f(mo29804U);
        if (mo29804U.mo11079e0()) {
            mo29804U.mo11084u();
        } else {
            mo29804U.mo11080k();
        }
    }

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.readWriteLock.writeLock();
            AbstractC10379bz0.m10864p(writeLock, "readWriteLock.writeLock()");
            writeLock.lock();
            try {
                getInvalidationTracker().m32886e();
                getOpenHelper().close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public A32 compileStatement(String str) {
        AbstractC10379bz0.m10865q(str, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().mo29804U().mo11074L(str);
    }

    public abstract C12336nz0 createInvalidationTracker();

    public abstract InterfaceC13820x32 createOpenHelper(C0614JK c0614jk);

    @InterfaceC7607lR
    public void endTransaction() {
        m34876a();
    }

    public final Map<Class<Object>, Object> getAutoMigrationSpecs() {
        return this.autoMigrationSpecs;
    }

    public List getAutoMigrations(Map map) {
        AbstractC10379bz0.m10865q(map, "autoMigrationSpecs");
        return C12994s00.f56619a;
    }

    public final Map<String, Object> getBackingFieldMap() {
        return this.backingFieldMap;
    }

    public final Lock getCloseLock$room_runtime_release() {
        ReentrantReadWriteLock.ReadLock readLock = this.readWriteLock.readLock();
        AbstractC10379bz0.m10864p(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    public C12336nz0 getInvalidationTracker() {
        return this.invalidationTracker;
    }

    public InterfaceC13820x32 getOpenHelper() {
        InterfaceC13820x32 interfaceC13820x32 = this.internalOpenHelper;
        if (interfaceC13820x32 != null) {
            return interfaceC13820x32;
        }
        AbstractC10379bz0.m10851d0("internalOpenHelper");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        AbstractC10379bz0.m10851d0("internalQueryExecutor");
        throw null;
    }

    public Set getRequiredAutoMigrationSpecs() {
        return C13972y00.f60869a;
    }

    public Map getRequiredTypeConverters() {
        return C13157t00.f57499a;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        AbstractC10379bz0.m10851d0("internalTransactionExecutor");
        throw null;
    }

    public <T> T getTypeConverter(Class<T> cls) {
        AbstractC10379bz0.m10865q(cls, "klass");
        return (T) this.typeConverters.get(cls);
    }

    public boolean inTransaction() {
        return getOpenHelper().mo29804U().mo11077b0();
    }

    public void init(C0614JK c0614jk) {
        AbstractC10379bz0.m10865q(c0614jk, C5668j.f41191c);
        String str = c0614jk.f7035b;
        Intent intent = c0614jk.f7043j;
        K71 k71 = c0614jk.f7037d;
        List list = c0614jk.f7048o;
        List list2 = c0614jk.f7047n;
        this.internalOpenHelper = createOpenHelper(c0614jk);
        Set requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        BitSet bitSet = new BitSet();
        Iterator it = requiredAutoMigrationSpecs.iterator();
        while (true) {
            int i = -1;
            if (it.hasNext()) {
                Class<Object> cls = (Class) it.next();
                int size = list.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i2 = size - 1;
                        if (cls.isAssignableFrom(list.get(size).getClass())) {
                            bitSet.set(size);
                            i = size;
                            break;
                        } else if (i2 < 0) {
                            break;
                        } else {
                            size = i2;
                        }
                    }
                }
                if (i < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + cls.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
                this.autoMigrationSpecs.put(cls, list.get(i));
            } else {
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i3 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i3 < 0) {
                            break;
                        } else {
                            size2 = i3;
                        }
                    }
                }
                Iterator it2 = getAutoMigrations(this.autoMigrationSpecs).iterator();
                while (true) {
                    boolean z = false;
                    if (!it2.hasNext()) {
                        break;
                    }
                    AbstractC12506p01 abstractC12506p01 = (AbstractC12506p01) it2.next();
                    int i4 = abstractC12506p01.f54524a;
                    int i5 = abstractC12506p01.f54525b;
                    LinkedHashMap linkedHashMap = (LinkedHashMap) k71.f7670b;
                    if (linkedHashMap.containsKey(Integer.valueOf(i4))) {
                        Map map = (Map) linkedHashMap.get(Integer.valueOf(i4));
                        if (map == null) {
                            map = C13157t00.f57499a;
                        }
                        z = map.containsKey(Integer.valueOf(i5));
                    }
                    if (!z) {
                        k71.m3988o(abstractC12506p01);
                    }
                }
                boolean z2 = c0614jk.f7040g == 3;
                getOpenHelper().setWriteAheadLoggingEnabled(z2);
                this.mCallbacks = c0614jk.f7038e;
                this.internalQueryExecutor = c0614jk.f7041h;
                this.internalTransactionExecutor = new DQ1(c0614jk.f7042i, 1);
                this.allowMainThreadQueries = c0614jk.f7039f;
                this.writeAheadLoggingEnabled = z2;
                if (intent != null) {
                    if (str == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    C12336nz0 invalidationTracker = getInvalidationTracker();
                    Context context = c0614jk.f7034a;
                    invalidationTracker.getClass();
                    AbstractC10379bz0.m10865q(context, "context");
                    invalidationTracker.f53681k = new C13734wb0(context, str, intent, invalidationTracker, invalidationTracker.f53671a.getQueryExecutor());
                }
                Map requiredTypeConverters = getRequiredTypeConverters();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry entry : requiredTypeConverters.entrySet()) {
                    Class cls2 = (Class) entry.getKey();
                    for (Class<?> cls3 : (List) entry.getValue()) {
                        int size3 = list2.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i6 = size3 - 1;
                                if (cls3.isAssignableFrom(list2.get(size3).getClass())) {
                                    bitSet2.set(size3);
                                    break;
                                } else if (i6 < 0) {
                                    break;
                                } else {
                                    size3 = i6;
                                }
                            }
                        }
                        size3 = -1;
                        if (!(size3 >= 0)) {
                            throw new IllegalArgumentException(("A required type converter (" + cls3 + ") for " + cls2.getCanonicalName() + " is missing in the database configuration.").toString());
                        }
                        this.typeConverters.put(cls3, list2.get(size3));
                    }
                }
                int size4 = list2.size() - 1;
                if (size4 < 0) {
                    return;
                }
                while (true) {
                    int i7 = size4 - 1;
                    if (!bitSet2.get(size4)) {
                        throw new IllegalArgumentException(AbstractC9327Mm1.m4810q(list2.get(size4), "Unexpected type converter ", ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."));
                    }
                    if (i7 < 0) {
                        return;
                    } else {
                        size4 = i7;
                    }
                }
            }
        }
    }

    public void internalInitInvalidationTracker(InterfaceC13494v32 interfaceC13494v32) {
        AbstractC10379bz0.m10865q(interfaceC13494v32, "db");
        C12336nz0 invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        synchronized (invalidationTracker.f53683m) {
            if (invalidationTracker.f53677g) {
                AbstractC6925S.m30751h("ROOM", "Invalidation tracker is initialized twice :/.");
                return;
            }
            interfaceC13494v32.mo11082m("PRAGMA temp_store = MEMORY;");
            interfaceC13494v32.mo11082m("PRAGMA recursive_triggers='ON';");
            interfaceC13494v32.mo11082m("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            invalidationTracker.m32887f(interfaceC13494v32);
            invalidationTracker.f53678h = interfaceC13494v32.mo11074L("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            invalidationTracker.f53677g = true;
        }
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        InterfaceC13494v32 interfaceC13494v32 = this.mDatabase;
        return AbstractC10379bz0.m10859k(interfaceC13494v32 != null ? Boolean.valueOf(interfaceC13494v32.isOpen()) : null, Boolean.TRUE);
    }

    public final Cursor query(InterfaceC14145z32 interfaceC14145z32) {
        AbstractC10379bz0.m10865q(interfaceC14145z32, "query");
        return query$default(this, interfaceC14145z32, null, 2, null);
    }

    public void runInTransaction(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "body");
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    public final void setAutoMigrationSpecs(Map<Class<Object>, Object> map) {
        AbstractC10379bz0.m10865q(map, "<set-?>");
        this.autoMigrationSpecs = map;
    }

    @InterfaceC7607lR
    public void setTransactionSuccessful() {
        getOpenHelper().mo29804U().mo11083t();
    }

    public Cursor query(String str, Object[] objArr) {
        AbstractC10379bz0.m10865q(str, "query");
        return getOpenHelper().mo29804U().mo11081l(new HU1(str, objArr));
    }

    public Cursor query(InterfaceC14145z32 interfaceC14145z32, CancellationSignal cancellationSignal) {
        AbstractC10379bz0.m10865q(interfaceC14145z32, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().mo29804U().mo11075S(interfaceC14145z32, cancellationSignal);
        }
        return getOpenHelper().mo29804U().mo11081l(interfaceC14145z32);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        AbstractC10379bz0.m10865q(callable, "body");
        beginTransaction();
        try {
            V call = callable.call();
            setTransactionSuccessful();
            return call;
        } finally {
            endTransaction();
        }
    }
}
