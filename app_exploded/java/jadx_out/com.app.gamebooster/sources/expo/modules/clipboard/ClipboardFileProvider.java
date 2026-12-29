package expo.modules.clipboard;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.adjust.sdk.Constants;
import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.performance.C7013g;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import org.apache.commons.p027io.FilenameUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.C6400cy;
import p000.FB1;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m32050d2 = {"Lexpo/modules/clipboard/ClipboardFileProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "FB1", "cy", "expo-clipboard_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ClipboardFileProvider extends ContentProvider {

    /* renamed from: c */
    public static final File f44495c = new File("/");

    /* renamed from: d */
    public static final HashMap f44496d = new HashMap();

    /* renamed from: a */
    public final String[] f44497a = {"_display_name", "_size"};

    /* renamed from: b */
    public C6400cy f44498b;

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(providerInfo, Constants.SAMSUNG_PREINSTALL_CONTENT_URI_PATH);
        super.attachInfo(context, providerInfo);
        if (!providerInfo.exported) {
            throw new AssertionError("ClipboardFileProvider must be exported");
        }
        String str = providerInfo.authority;
        AbstractC10379bz0.m10864p(str, "authority");
        this.f44498b = FB1.m2160j0(context, str);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        AbstractC10379bz0.m10865q(uri, "uri");
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        AbstractC10379bz0.m10865q(uri, "uri");
        C6400cy c6400cy = this.f44498b;
        if (c6400cy == null) {
            AbstractC10379bz0.m10851d0(C5126m4.f.f35843e);
            throw null;
        }
        File m28624a = c6400cy.m28624a(uri);
        String name = m28624a.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        int m35601M0 = AbstractC13814x12.m35601M0(name, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
        if (m35601M0 < 0) {
            return "application/octet-stream";
        }
        String name2 = m28624a.getName();
        AbstractC10379bz0.m10864p(name2, "getName(...)");
        String substring = name2.substring(m35601M0 + 1);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(substring);
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        AbstractC10379bz0.m10865q(uri, "uri");
        throw new UnsupportedOperationException("This is a read-only provider");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        C7013g.m30852e(this);
        C7013g.m30853f(this);
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        AbstractC10379bz0.m10865q(uri, "uri");
        AbstractC10379bz0.m10865q(str, C5126m4.a.f35779t);
        if (!AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ.equals(str)) {
            throw new IllegalArgumentException("mode must be \"r\"");
        }
        C6400cy c6400cy = this.f44498b;
        if (c6400cy != null) {
            return ParcelFileDescriptor.open(c6400cy.m28624a(uri), 268435456);
        }
        AbstractC10379bz0.m10851d0(C5126m4.f.f35843e);
        throw null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        AbstractC10379bz0.m10865q(uri, "uri");
        if (strArr == null) {
            strArr = this.f44497a;
        }
        C6400cy c6400cy = this.f44498b;
        if (c6400cy == null) {
            AbstractC10379bz0.m10851d0(C5126m4.f.f35843e);
            throw null;
        }
        File m28624a = c6400cy.m28624a(uri);
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            if (AbstractC10379bz0.m10859k(str3, "_display_name")) {
                strArr3[i2] = "_display_name";
                i = i2 + 1;
                objArr[i2] = m28624a.getName();
            } else if (AbstractC10379bz0.m10859k(str3, "_size")) {
                strArr3[i2] = "_size";
                i = i2 + 1;
                objArr[i2] = Long.valueOf(m28624a.length());
            }
            i2 = i;
        }
        Object[] copyOf = Arrays.copyOf(strArr3, i2);
        AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
        Object[] copyOf2 = Arrays.copyOf(objArr, i2);
        AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
        MatrixCursor matrixCursor = new MatrixCursor((String[]) copyOf, 1);
        matrixCursor.addRow(copyOf2);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        AbstractC10379bz0.m10865q(uri, "uri");
        throw new UnsupportedOperationException("This is a read-only provider");
    }
}
