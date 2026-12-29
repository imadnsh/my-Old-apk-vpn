package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import androidx.core.os.OperationCanceledException;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* renamed from: fI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6554fI extends AbstractC0720Ki {

    /* renamed from: a */
    public final C1478WH f44863a;

    /* renamed from: b */
    public final Uri f44864b;

    /* renamed from: c */
    public final String[] f44865c;

    /* renamed from: d */
    public final String f44866d;

    /* renamed from: e */
    public final String[] f44867e;

    /* renamed from: f */
    public Cursor f44868f;

    /* renamed from: g */
    public C7923pu f44869g;

    public C6554fI(Context context, Uri uri, String[] strArr, String str, String[] strArr2) {
        super(context);
        this.f44863a = new C1478WH(this);
        this.f44864b = uri;
        this.f44865c = strArr;
        this.f44866d = str;
        this.f44867e = strArr2;
    }

    @Override // p000.AbstractC11426iQ0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f44868f;
        this.f44868f = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // p000.AbstractC0720Ki
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Cursor loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new OperationCanceledException();
            }
            this.f44869g = new C7923pu();
        }
        try {
            ContentResolver contentResolver = getContext().getContentResolver();
            Uri uri = this.f44864b;
            String[] strArr = this.f44865c;
            String str = this.f44866d;
            String[] strArr2 = this.f44867e;
            C7923pu c7923pu = this.f44869g;
            try {
                Cursor query = contentResolver.query(uri, strArr, str, strArr2, null, c7923pu != null ? (CancellationSignal) c7923pu.m33440b() : null);
                if (query != null) {
                    try {
                        query.getCount();
                        query.registerContentObserver(this.f44863a);
                    } catch (RuntimeException e) {
                        query.close();
                        throw e;
                    }
                }
                synchronized (this) {
                    this.f44869g = null;
                }
                return query;
            } catch (Exception e2) {
                if (e2 instanceof android.os.OperationCanceledException) {
                    throw new OperationCanceledException();
                }
                throw e2;
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f44869g = null;
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0720Ki
    public final void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            try {
                C7923pu c7923pu = this.f44869g;
                if (c7923pu != null) {
                    c7923pu.m33439a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.AbstractC0720Ki, p000.AbstractC11426iQ0
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f44864b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f44865c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f44866d);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f44867e));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println((String) null);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f44868f);
    }

    @Override // p000.AbstractC0720Ki
    public final void onCanceled(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // p000.AbstractC11426iQ0
    public final void onReset() {
        super.onReset();
        cancelLoad();
        Cursor cursor = this.f44868f;
        if (cursor != null && !cursor.isClosed()) {
            this.f44868f.close();
        }
        this.f44868f = null;
    }

    @Override // p000.AbstractC11426iQ0
    public final void onStartLoading() {
        Cursor cursor = this.f44868f;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.f44868f == null) {
            forceLoad();
        }
    }

    @Override // p000.AbstractC11426iQ0
    public final void onStopLoading() {
        cancelLoad();
    }
}
