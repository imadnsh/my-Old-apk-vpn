package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.RawResourceDataSource$RawResourceDataSourceException;
import io.sentry.config.AbstractC7152a;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* renamed from: ly1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12008ly1 extends AbstractC7696mm {

    /* renamed from: e */
    public final Context f51982e;

    /* renamed from: f */
    public C1221SJ f51983f;

    /* renamed from: g */
    public AssetFileDescriptor f51984g;

    /* renamed from: h */
    public FileInputStream f51985h;

    /* renamed from: i */
    public long f51986i;

    /* renamed from: j */
    public boolean f51987j;

    public C12008ly1(Context context) {
        super(false);
        this.f51982e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f51983f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f51985h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f51985h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f51984g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new RawResourceDataSource$RawResourceDataSourceException(2000, null, e);
                    }
                } finally {
                    this.f51984g = null;
                    if (this.f51987j) {
                        this.f51987j = false;
                        m32532k();
                    }
                }
            } catch (IOException e2) {
                throw new RawResourceDataSource$RawResourceDataSourceException(2000, null, e2);
            }
        } catch (Throwable th) {
            this.f51985h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f51984g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f51984g = null;
                    if (this.f51987j) {
                        this.f51987j = false;
                        m32532k();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2000, null, e3);
                }
            } finally {
                this.f51984g = null;
                if (this.f51987j) {
                    this.f51987j = false;
                    m32532k();
                }
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        C1221SJ c1221sj = this.f51983f;
        if (c1221sj != null) {
            return c1221sj.f13780a;
        }
        return null;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        Resources resourcesForApplication;
        int parseInt;
        int i;
        Resources resources;
        this.f51983f = c1221sj;
        m32533l();
        Uri uri = c1221sj.f13780a;
        long j = c1221sj.f13786g;
        long j2 = c1221sj.f13785f;
        Uri normalizeScheme = uri.normalizeScheme();
        boolean equals = TextUtils.equals("rawresource", normalizeScheme.getScheme());
        Context context = this.f51982e;
        if (equals) {
            resources = context.getResources();
            List<String> pathSegments = normalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new RawResourceDataSource$RawResourceDataSourceException(2000, "rawresource:// URI must have exactly one path element, found " + pathSegments.size(), null);
            }
            try {
                i = Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new RawResourceDataSource$RawResourceDataSourceException(1004, "Resource identifier must be an integer.", null);
            }
        } else {
            if (!TextUtils.equals("android.resource", normalizeScheme.getScheme())) {
                throw new RawResourceDataSource$RawResourceDataSourceException(1004, "Unsupported URI scheme (" + normalizeScheme.getScheme() + "). Only android.resource is supported.", null);
            }
            String str = (String) Assertions.checkNotNull(normalizeScheme.getPath());
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            String packageName = TextUtils.isEmpty(normalizeScheme.getHost()) ? context.getPackageName() : normalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2005, "Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e);
                }
            }
            if (str.matches("\\d+")) {
                try {
                    parseInt = Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(1004, "Resource identifier must be an integer.", null);
                }
            } else {
                parseInt = resourcesForApplication.getIdentifier(AbstractC8323vk.m35212w(packageName, ":", str), "raw", null);
                if (parseInt == 0) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2005, "Resource not found.", null);
                }
            }
            i = parseInt;
            resources = resourcesForApplication;
        }
        try {
            AssetFileDescriptor openRawResourceFd = resources.openRawResourceFd(i);
            if (openRawResourceFd == null) {
                throw new RawResourceDataSource$RawResourceDataSourceException(2000, AbstractC9327Mm1.m4807n(normalizeScheme, "Resource is compressed: "), null);
            }
            this.f51984g = openRawResourceFd;
            long length = openRawResourceFd.getLength();
            FileDescriptor fileDescriptor = this.f51984g.getFileDescriptor();
            FileInputStream m31038h = AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor);
            this.f51985h = m31038h;
            try {
                if (length != -1 && j2 > length) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2008, null, null);
                }
                long startOffset = this.f51984g.getStartOffset();
                long skip = m31038h.skip(startOffset + j2) - startOffset;
                if (skip != j2) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2008, null, null);
                }
                if (length == -1) {
                    FileChannel channel = m31038h.getChannel();
                    if (channel.size() == 0) {
                        this.f51986i = -1L;
                    } else {
                        long size = channel.size() - channel.position();
                        this.f51986i = size;
                        if (size < 0) {
                            throw new RawResourceDataSource$RawResourceDataSourceException(2008, null, null);
                        }
                    }
                } else {
                    long j3 = length - skip;
                    this.f51986i = j3;
                    if (j3 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
                if (j != -1) {
                    long j4 = this.f51986i;
                    this.f51986i = j4 == -1 ? j : Math.min(j4, j);
                }
                this.f51987j = true;
                m32534m(c1221sj);
                return j != -1 ? j : this.f51986i;
            } catch (RawResourceDataSource$RawResourceDataSourceException e2) {
                throw e2;
            } catch (IOException e3) {
                throw new RawResourceDataSource$RawResourceDataSourceException(2000, null, e3);
            }
        } catch (Resources.NotFoundException e4) {
            throw new RawResourceDataSource$RawResourceDataSourceException(2005, null, e4);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f51986i;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new RawResourceDataSource$RawResourceDataSourceException(2000, null, e);
                }
            }
            int read = ((InputStream) Util.castNonNull(this.f51985h)).read(bArr, i, i2);
            if (read != -1) {
                long j2 = this.f51986i;
                if (j2 != -1) {
                    this.f51986i = j2 - read;
                }
                m32531j(read);
                return read;
            }
            if (this.f51986i != -1) {
                throw new RawResourceDataSource$RawResourceDataSourceException(2000, "End of stream reached having not read sufficient data.", new EOFException());
            }
        }
        return -1;
    }
}
