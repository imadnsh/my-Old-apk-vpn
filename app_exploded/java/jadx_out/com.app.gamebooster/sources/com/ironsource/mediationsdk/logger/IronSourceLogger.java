package com.ironsource.mediationsdk.logger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class IronSourceLogger {

    /* renamed from: a */
    int f36447a;

    /* renamed from: b */
    private String f36448b;

    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int GENERAL = 4;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;

        public IronSourceLogLevel() {
        }
    }

    public enum IronSourceTag {
        API,
        ADAPTER_API,
        CALLBACK,
        ADAPTER_CALLBACK,
        NETWORK,
        INTERNAL,
        NATIVE,
        EVENT
    }

    public IronSourceLogger(String str) {
        this.f36448b = str;
        this.f36447a = 0;
    }

    /* renamed from: a */
    public int m22823a() {
        return this.f36447a;
    }

    /* renamed from: b */
    public String m22824b() {
        return this.f36448b;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof IronSourceLogger)) {
            IronSourceLogger ironSourceLogger = (IronSourceLogger) obj;
            String str = this.f36448b;
            if (str != null && str.equals(ironSourceLogger.f36448b)) {
                return true;
            }
        }
        return false;
    }

    public abstract void log(IronSourceTag ironSourceTag, String str, int i);

    public abstract void logException(IronSourceTag ironSourceTag, String str, Throwable th);

    public void setDebugLevel(int i) {
        this.f36447a = i;
    }

    public IronSourceLogger(String str, int i) {
        this.f36448b = str;
        this.f36447a = i;
    }
}
