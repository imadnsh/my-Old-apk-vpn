package p000;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;

/* renamed from: vQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13548vQ0 extends AbstractC14198zQ0 implements InterfaceC8708Ba2 {

    /* renamed from: d */
    public static final String[] f59053d = {"_id", "_data"};

    /* renamed from: e */
    public static final String[] f59054e = {"_data"};

    /* renamed from: f */
    public static final Rect f59055f = new Rect(0, 0, 512, 384);

    /* renamed from: g */
    public static final Rect f59056g = new Rect(0, 0, 96, 96);

    /* renamed from: c */
    public final ContentResolver f59057c;

    public C13548vQ0(Executor executor, C9076Hw0 c9076Hw0, ContentResolver contentResolver) {
        super(executor, c9076Hw0);
        this.f59057c = contentResolver;
    }

    @Override // p000.InterfaceC8708Ba2
    /* renamed from: a */
    public final boolean mo692a(FH1 fh1) {
        Rect rect = f59055f;
        return AbstractC6490eM.m29051U(rect.width(), rect.height(), fh1);
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: d */
    public final F00 mo34229d(C9120Ir0 c9120Ir0) {
        FH1 fh1;
        Cursor query;
        F00 m35135f;
        int m34327C;
        Uri uri = c9120Ir0.f6636b;
        Uri uri2 = Ck2.f2204a;
        String uri3 = uri.toString();
        if ((!uri3.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) && !uri3.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) || (fh1 = c9120Ir0.f6642h) == null || (query = this.f59057c.query(uri, f59053d, null, null, null)) == null) {
            return null;
        }
        try {
            if (!query.moveToFirst() || (m35135f = m35135f(fh1, query.getLong(query.getColumnIndex("_id")))) == null) {
                query.close();
                return null;
            }
            int columnIndex = query.getColumnIndex("_data");
            if (columnIndex >= 0) {
                String string = query.getString(columnIndex);
                if (string != null) {
                    try {
                        m34327C = AbstractC13100sh0.m34327C(new ExifInterface(string).getAttributeInt("Orientation", 1));
                    } catch (IOException e) {
                        if (AbstractC13498v50.f58836a.m7861m(6)) {
                            W81.m7859o(C13548vQ0.class.getSimpleName(), 6, "Unable to retrieve thumbnail rotation for ".concat(string), e);
                        }
                    }
                    m35135f.f3895c = m34327C;
                }
                m34327C = 0;
                m35135f.f3895c = m34327C;
            }
            query.close();
            return m35135f;
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: e */
    public final String mo34230e() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    /* renamed from: f */
    public final F00 m35135f(FH1 fh1, long j) {
        int i;
        Cursor queryMiniThumbnail;
        int columnIndex;
        Rect rect = f59056g;
        if (AbstractC6490eM.m29051U(rect.width(), rect.height(), fh1)) {
            i = 3;
        } else {
            Rect rect2 = f59055f;
            i = AbstractC6490eM.m29051U(rect2.width(), rect2.height(), fh1) ? 1 : 0;
        }
        if (i == 0 || (queryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f59057c, j, i, f59054e)) == null) {
            return null;
        }
        try {
            if (queryMiniThumbnail.moveToFirst() && (columnIndex = queryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String string = queryMiniThumbnail.getString(columnIndex);
                string.getClass();
                if (new File(string).exists()) {
                    return m36310c((int) new File(string).length(), AbstractC7152a.m31039i(new FileInputStream(string), string));
                }
            }
            return null;
        } finally {
            queryMiniThumbnail.close();
        }
    }
}
