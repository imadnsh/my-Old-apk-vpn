package p000;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.os.Trace;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* renamed from: Sb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9627Sb0 {

    /* renamed from: a */
    public static final YU0 f13997a = new YU0(2);

    /* renamed from: b */
    public static final C8579za f13998b = new C8579za(13);

    /* renamed from: a */
    public static C12759qc0 m6745a(Context context, List list) {
        String str;
        Typeface m11126c;
        AbstractC13263th0.m34717h("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                C9681Tb0 c9681Tb0 = (C9681Tb0) list.get(i);
                if (Build.VERSION.SDK_INT < 31 || (m11126c = AbstractC10490ch2.m11126c((str = c9681Tb0.f14832e))) == null || AbstractC10490ch2.m11127d(m11126c) == null) {
                    ProviderInfo m6746b = m6746b(context.getPackageManager(), c9681Tb0, context.getResources());
                    if (m6746b == null) {
                        return new C12759qc0();
                    }
                    arrayList.add(m6747c(context, c9681Tb0, m6746b.authority));
                } else {
                    arrayList.add(new C12922rc0[]{new C12922rc0(str, c9681Tb0.f14833f)});
                }
            }
            return new C12759qc0(arrayList);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: b */
    public static ProviderInfo m6746b(PackageManager packageManager, C9681Tb0 c9681Tb0, Resources resources) {
        C8579za c8579za = f13998b;
        YU0 yu0 = f13997a;
        AbstractC13263th0.m34717h("FontProvider.getProvider");
        try {
            List list = c9681Tb0.f14831d;
            String str = c9681Tb0.f14828a;
            String str2 = c9681Tb0.f14829b;
            if (list == null) {
                list = C10987fk0.m29564f0(resources, 0);
            }
            C9573Rb0 c9573Rb0 = new C9573Rb0();
            c9573Rb0.f13225a = str;
            c9573Rb0.f13226b = str2;
            c9573Rb0.f13227c = list;
            ProviderInfo providerInfo = (ProviderInfo) yu0.get(c9573Rb0);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!resolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            Collections.sort(arrayList, c8579za);
            for (int i = 0; i < list.size(); i++) {
                ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                Collections.sort(arrayList2, c8579za);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                            break;
                        }
                    }
                    yu0.put(c9573Rb0, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            Trace.endSection();
            return null;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: c */
    public static C12922rc0[] m6747c(Context context, C9681Tb0 c9681Tb0, String str) {
        AbstractC13263th0.m34717h("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                AbstractC13263th0.m34717h("ContentQueryWrapper.query");
                try {
                    String[] strArr2 = {c9681Tb0.f14830c};
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e) {
                            AbstractC6925S.m30742A("FontsProvider", "Unable to query the content provider", e);
                        }
                    }
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            arrayList2.add(new C12922rc0(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (acquireUnstableContentProviderClient != null) {
                        acquireUnstableContentProviderClient.close();
                    }
                    return (C12922rc0[]) arrayList.toArray(new C12922rc0[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                if (acquireUnstableContentProviderClient != null) {
                    acquireUnstableContentProviderClient.close();
                }
                throw th;
            }
        } finally {
        }
    }
}
