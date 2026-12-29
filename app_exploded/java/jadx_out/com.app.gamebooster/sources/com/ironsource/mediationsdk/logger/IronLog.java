package com.ironsource.mediationsdk.logger;

import com.ironsource.C5367ub;
import com.ironsource.mediationsdk.logger.IronSourceLogger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public enum IronLog {
    API(IronSourceLogger.IronSourceTag.API),
    CALLBACK(IronSourceLogger.IronSourceTag.CALLBACK),
    ADAPTER_API(IronSourceLogger.IronSourceTag.ADAPTER_API),
    ADAPTER_CALLBACK(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK),
    NETWORK(IronSourceLogger.IronSourceTag.NETWORK),
    INTERNAL(IronSourceLogger.IronSourceTag.INTERNAL),
    NATIVE(IronSourceLogger.IronSourceTag.NATIVE),
    EVENT(IronSourceLogger.IronSourceTag.EVENT);


    /* renamed from: a */
    IronSourceLogger.IronSourceTag f36444a;

    IronLog(IronSourceLogger.IronSourceTag ironSourceTag) {
        this.f36444a = ironSourceTag;
    }

    public void error(String str, Throwable th) {
        IronSourceLoggerManager.getLogger().m22830a(this.f36444a, new C5367ub(str, 3), th);
    }

    public void general(String str) {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub(str, 4));
    }

    public void info(String str) {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub(str, 1));
    }

    public void verbose(String str) {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub(str, 0));
    }

    public void warning(String str) {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub(str, 2));
    }

    public void error(String str) {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub(str, 3));
    }

    public void general() {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub("", 4));
    }

    public void info() {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub("", 1));
    }

    public void verbose() {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub("", 0));
    }

    public void warning() {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub("", 2));
    }

    public void error() {
        IronSourceLoggerManager.getLogger().m22829a(this.f36444a, new C5367ub("", 3));
    }
}
