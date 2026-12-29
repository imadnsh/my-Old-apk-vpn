package io.sentry.cache;

import com.adjust.sdk.Constants;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* renamed from: io.sentry.cache.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC7130a {

    /* renamed from: a */
    public static final Charset f48599a = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public static void m30964a(SentryAndroidOptions sentryAndroidOptions, String str, String str2) {
        File m30965b = m30965b(sentryAndroidOptions, str);
        if (m30965b == null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(m30965b, str2);
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Deleting %s from scope cache", str2);
        if (file.delete()) {
            return;
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Failed to delete: %s", file.getAbsolutePath());
    }

    /* renamed from: b */
    public static File m30965b(C6864U2 c6864u2, String str) {
        String cacheDirPath = c6864u2.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    /* renamed from: c */
    public static Object m30966c(C6864U2 c6864u2, String str, String str2, Class cls) {
        File m30965b = m30965b(c6864u2, str);
        if (m30965b == null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(m30965b, str2);
        if (!file.exists()) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.DEBUG, "No entry stored for %s", str2);
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f48599a));
            try {
                Object mo30581d = c6864u2.getSerializer().mo30581d(bufferedReader, cls);
                bufferedReader.close();
                return mo30581d;
            } finally {
            }
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Error reading entity from scope cache: %s", str2);
            return null;
        }
    }

    /* renamed from: d */
    public static void m30967d(C6864U2 c6864u2, Object obj, String str, String str2) {
        File m30965b = m30965b(c6864u2, str);
        if (m30965b == null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(m30965b, str2));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f48599a));
                try {
                    c6864u2.getSerializer().mo30580c(obj, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            c6864u2.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Error persisting entity: %s", str2);
        }
    }
}
