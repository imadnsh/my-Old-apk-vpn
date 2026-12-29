package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;
import io.sentry.android.core.performance.C7013g;
import p000.AbstractC13263th0;
import p000.C0495HS;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        C7013g.m30852e(this);
        Context context = getContext();
        if (context == null) {
            StartupException startupException = new StartupException("Context cannot be null");
            C7013g.m30853f(this);
            throw startupException;
        }
        if (context.getApplicationContext() != null) {
            C0495HS m3153F = C0495HS.m3153F(context);
            Context context2 = (Context) m3153F.f5795c;
            try {
                try {
                    AbstractC13263th0.m34717h("Startup");
                    m3153F.m3190w(context2.getPackageManager().getProviderInfo(new ComponentName(context2.getPackageName(), InitializationProvider.class.getName()), 128).metaData);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new StartupException(e);
                }
            } finally {
                Trace.endSection();
            }
        }
        C7013g.m30853f(this);
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
