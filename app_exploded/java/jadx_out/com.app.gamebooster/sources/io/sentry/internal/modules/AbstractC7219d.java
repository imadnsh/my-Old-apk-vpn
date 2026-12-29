package io.sentry.internal.modules;

import com.adjust.sdk.Constants;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.util.C7385a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: io.sentry.internal.modules.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC7219d implements InterfaceC7216a {

    /* renamed from: d */
    public static final Charset f48816d = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final ILogger f48817a;

    /* renamed from: b */
    public final C7385a f48818b = new C7385a();

    /* renamed from: c */
    public volatile Map f48819c = null;

    public AbstractC7219d(ILogger iLogger) {
        this.f48817a = iLogger;
    }

    @Override // io.sentry.internal.modules.InterfaceC7216a
    /* renamed from: a */
    public final Map mo31144a() {
        if (this.f48819c == null) {
            C7385a c7385a = this.f48818b;
            c7385a.m31259c();
            try {
                if (this.f48819c == null) {
                    this.f48819c = mo31145b();
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return this.f48819c;
    }

    /* renamed from: b */
    public abstract Map mo31145b();

    /* renamed from: c */
    public final TreeMap m31146c(InputStream inputStream) {
        ILogger iLogger = this.f48817a;
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f48816d));
            try {
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    int lastIndexOf = readLine.lastIndexOf(58);
                    treeMap.put(readLine.substring(0, lastIndexOf), readLine.substring(lastIndexOf + 1));
                }
                iLogger.mo30505i(EnumC7361t2.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
                return treeMap;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            iLogger.mo30504f(EnumC7361t2.ERROR, "Error extracting modules.", e);
            return treeMap;
        } catch (RuntimeException e2) {
            iLogger.mo30503d(EnumC7361t2.ERROR, e2, "%s file is malformed.", "sentry-external-modules.txt");
            return treeMap;
        }
    }
}
