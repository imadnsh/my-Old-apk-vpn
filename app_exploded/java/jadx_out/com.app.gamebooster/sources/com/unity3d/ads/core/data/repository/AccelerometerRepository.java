package com.unity3d.ads.core.data.repository;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C10562d51;
import p000.C11051g51;
import p000.C8179tY;
import p000.C8243uY;
import p000.C8475y2;
import p000.InterfaceC13254te0;
import p000.U41;

@Metadata(m32049d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001B\u0018\u0000 E2\u00020\u0001:\u0001EBA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010'J\u0017\u0010*\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b)\u0010%J\u0017\u0010,\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b+\u0010%J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020!0-¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00103R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020!0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, m32050d2 = {"Lcom/unity3d/ads/core/data/repository/AccelerometerRepository;", "", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lkotlin/Function0;", "Landroid/os/Handler;", "newSensorHandler", "", "nanoTimeProvider", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/log/Logger;Lte0;Lte0;)V", "", "applyConfiguration", "()Ljava/lang/Integer;", "samplingIntervalMs", "", "registerListener", "(I)Z", "Landroid/hardware/SensorManager;", "sensorManager", "Landroid/hardware/Sensor;", "sensor", "samplingPeriodUs", "handler", "tryRegisterListener", "(Landroid/hardware/SensorManager;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z", "nowNanos", "shouldAccept", "(J)Z", "LuY;", "sample", "LTi2;", "record", "(LuY;)V", "start", "()V", "stop", "recordSampleForTest$unity_ads_defaultRelease", "recordSampleForTest", "recordThrottledSampleForTest$unity_ads_defaultRelease", "recordThrottledSampleForTest", "", "drainSamples", "()Ljava/util/List;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/log/Logger;", "Lte0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sensorHandler", "Landroid/os/Handler;", "maxSamples", "I", "Ljava/util/ArrayDeque;", "buffer", "Ljava/util/ArrayDeque;", "samplingIntervalNanos", "J", "lastAcceptedNanos", "Ljava/lang/Long;", "com/unity3d/ads/core/data/repository/AccelerometerRepository$sensorListener$1", "sensorListener", "Lcom/unity3d/ads/core/data/repository/AccelerometerRepository$sensorListener$1;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AccelerometerRepository {
    public static final int DEFAULT_MAX_SAMPLES = 50;
    public static final int DEFAULT_SAMPLING_INTERVAL_MS = 100;
    private static final int MICROS_PER_MS = 1000;
    private static final long NANOS_PER_MS = 1000000;
    private static final String SENSOR_THREAD_NAME = "UnityAdsAccelerometer";
    private final ArrayDeque<C8243uY> buffer;
    private final ApplicationContextProvider contextProvider;
    private Long lastAcceptedNanos;
    private final Logger logger;
    private int maxSamples;
    private final InterfaceC13254te0 nanoTimeProvider;
    private final InterfaceC13254te0 newSensorHandler;
    private final AtomicBoolean running;
    private long samplingIntervalNanos;
    private volatile Handler sensorHandler;
    private final AccelerometerRepository$sensorListener$1 sensorListener;
    private final SessionRepository sessionRepository;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.unity3d.ads.core.data.repository.AccelerometerRepository$sensorListener$1] */
    public AccelerometerRepository(ApplicationContextProvider applicationContextProvider, SessionRepository sessionRepository, Logger logger, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(logger, "logger");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "newSensorHandler");
        AbstractC10379bz0.m10865q(interfaceC13254te02, "nanoTimeProvider");
        this.contextProvider = applicationContextProvider;
        this.sessionRepository = sessionRepository;
        this.logger = logger;
        this.newSensorHandler = interfaceC13254te0;
        this.nanoTimeProvider = interfaceC13254te02;
        this.running = new AtomicBoolean(false);
        this.maxSamples = 50;
        this.buffer = new ArrayDeque<>(50);
        this.samplingIntervalNanos = 100000000L;
        this.sensorListener = new SensorEventListener() { // from class: com.unity3d.ads.core.data.repository.AccelerometerRepository$sensorListener$1
            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int accuracy) {
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent event) {
                InterfaceC13254te0 interfaceC13254te03;
                boolean shouldAccept;
                if (event == null) {
                    return;
                }
                AccelerometerRepository accelerometerRepository = AccelerometerRepository.this;
                interfaceC13254te03 = accelerometerRepository.nanoTimeProvider;
                shouldAccept = accelerometerRepository.shouldAccept(((Number) interfaceC13254te03.invoke()).longValue());
                if (shouldAccept) {
                    AccelerometerRepository accelerometerRepository2 = AccelerometerRepository.this;
                    C8179tY m34926i = C8243uY.m34926i();
                    AbstractC10379bz0.m10864p(m34926i, "newBuilder(...)");
                    C3091j fromMillis = TimestampExtensionsKt.fromMillis(System.currentTimeMillis());
                    AbstractC10379bz0.m10865q(fromMillis, "value");
                    m34926i.m34648b(fromMillis);
                    m34926i.m34649c(event.values[0]);
                    m34926i.m34650d(event.values[1]);
                    m34926i.m34651e(event.values[2]);
                    AbstractC3086e build = m34926i.build();
                    AbstractC10379bz0.m10864p(build, "build(...)");
                    accelerometerRepository2.record((C8243uY) build);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler _init_$lambda$1() {
        HandlerThread handlerThread = new HandlerThread(SENSOR_THREAD_NAME);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    private final Integer applyConfiguration() {
        C10562d51 m29732z;
        C11051g51 nativeConfiguration = this.sessionRepository.isNativeConfigReady() ? this.sessionRepository.getNativeConfiguration() : null;
        if (nativeConfiguration == null || (m29732z = nativeConfiguration.m29732z()) == null || !m29732z.m28703f()) {
            return null;
        }
        U41 m29720m = nativeConfiguration.m29720m();
        int m7227g = m29720m.m7227g();
        Integer valueOf = Integer.valueOf(m7227g);
        if (m7227g <= 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 100;
        int m7226f = m29720m.m7226f();
        Integer valueOf2 = m7226f > 0 ? Integer.valueOf(m7226f) : null;
        int intValue2 = valueOf2 != null ? valueOf2.intValue() : 50;
        synchronized (this.buffer) {
            this.maxSamples = intValue2;
            this.samplingIntervalNanos = intValue * 1000000;
        }
        return Integer.valueOf(intValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void record(C8243uY sample) {
        synchronized (this.buffer) {
            while (this.buffer.size() >= this.maxSamples) {
                try {
                    this.buffer.pollFirst();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.buffer.addLast(sample);
        }
    }

    private final boolean registerListener(int samplingIntervalMs) {
        Looper looper;
        Context applicationContext = this.contextProvider.getApplicationContext();
        Handler handler = null;
        Object systemService = applicationContext != null ? applicationContext.getSystemService("sensor") : null;
        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
        if (sensorManager == null || defaultSensor == null) {
            Logger.DefaultImpls.trace$default(this.logger, sensorManager == null ? "AccelerometerRepository: SENSOR_SERVICE unavailable" : "AccelerometerRepository: TYPE_ACCELEROMETER sensor unavailable", null, 2, null);
            return false;
        }
        int i = samplingIntervalMs * 1000;
        try {
            handler = (Handler) this.newSensorHandler.invoke();
        } catch (Throwable th) {
            this.logger.trace("AccelerometerRepository: sensor thread unavailable", th);
        }
        boolean z = handler != null && tryRegisterListener(sensorManager, defaultSensor, i, handler);
        if (z) {
            this.sensorHandler = handler;
        } else if (handler != null && (looper = handler.getLooper()) != null) {
            looper.quitSafely();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldAccept(long nowNanos) {
        synchronized (this.buffer) {
            Long l = this.lastAcceptedNanos;
            if (l != null && nowNanos - l.longValue() < this.samplingIntervalNanos) {
                return false;
            }
            this.lastAcceptedNanos = Long.valueOf(nowNanos);
            return true;
        }
    }

    private final boolean tryRegisterListener(SensorManager sensorManager, Sensor sensor, int samplingPeriodUs, Handler handler) {
        try {
            boolean registerListener = sensorManager.registerListener(this.sensorListener, sensor, samplingPeriodUs, handler);
            if (registerListener) {
                return registerListener;
            }
            Logger.DefaultImpls.trace$default(this.logger, "AccelerometerRepository: registerListener failed", null, 2, null);
            return registerListener;
        } catch (Exception e) {
            this.logger.trace("AccelerometerRepository: registerListener threw", e);
            return false;
        }
    }

    public final List<C8243uY> drainSamples() {
        List<C8243uY> m34825u1;
        synchronized (this.buffer) {
            m34825u1 = AbstractC8207tz.m34825u1(this.buffer);
            this.buffer.clear();
        }
        return m34825u1;
    }

    public final void recordSampleForTest$unity_ads_defaultRelease(C8243uY sample) {
        AbstractC10379bz0.m10865q(sample, "sample");
        record(sample);
    }

    public final void recordThrottledSampleForTest$unity_ads_defaultRelease(C8243uY sample) {
        AbstractC10379bz0.m10865q(sample, "sample");
        if (shouldAccept(((Number) this.nanoTimeProvider.invoke()).longValue())) {
            record(sample);
        }
    }

    public final synchronized void start() {
        if (this.running.get()) {
            return;
        }
        synchronized (this.buffer) {
            this.buffer.clear();
            this.lastAcceptedNanos = null;
        }
        Integer applyConfiguration = applyConfiguration();
        if (applyConfiguration != null) {
            this.running.set(registerListener(applyConfiguration.intValue()));
        }
    }

    public final synchronized void stop() {
        Looper looper;
        Looper looper2;
        Looper looper3;
        try {
            if (this.running.getAndSet(false)) {
                try {
                    try {
                        Context applicationContext = this.contextProvider.getApplicationContext();
                        Object systemService = applicationContext != null ? applicationContext.getSystemService("sensor") : null;
                        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
                        if (sensorManager != null) {
                            sensorManager.unregisterListener(this.sensorListener);
                        }
                        Handler handler = this.sensorHandler;
                        if (handler != null && (looper3 = handler.getLooper()) != null) {
                            looper3.quitSafely();
                        }
                    } catch (Exception e) {
                        this.logger.trace("AccelerometerRepository: unregisterListener failed", e);
                        Handler handler2 = this.sensorHandler;
                        if (handler2 != null && (looper2 = handler2.getLooper()) != null) {
                            looper2.quitSafely();
                        }
                    }
                    this.sensorHandler = null;
                } catch (Throwable th) {
                    Handler handler3 = this.sensorHandler;
                    if (handler3 != null && (looper = handler3.getLooper()) != null) {
                        looper.quitSafely();
                    }
                    this.sensorHandler = null;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public /* synthetic */ AccelerometerRepository(ApplicationContextProvider applicationContextProvider, SessionRepository sessionRepository, Logger logger, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationContextProvider, sessionRepository, logger, (i & 8) != 0 ? new C8475y2(0) : interfaceC13254te0, (i & 16) != 0 ? new C8475y2(1) : interfaceC13254te02);
    }
}
