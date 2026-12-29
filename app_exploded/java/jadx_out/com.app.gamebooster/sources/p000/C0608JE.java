package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.ContentDataSource$ContentDataSourceException;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.sentry.config.AbstractC7152a;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: JE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0608JE extends AbstractC7696mm {

    /* renamed from: e */
    public final ContentResolver f6967e;

    /* renamed from: f */
    public Uri f6968f;

    /* renamed from: g */
    public AssetFileDescriptor f6969g;

    /* renamed from: h */
    public FileInputStream f6970h;

    /* renamed from: i */
    public long f6971i;

    /* renamed from: j */
    public boolean f6972j;

    public C0608JE(Context context) {
        super(false);
        this.f6967e = context.getContentResolver();
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f6968f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f6970h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f6970h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f6969g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } catch (IOException e) {
                        throw new ContentDataSource$ContentDataSourceException(e, 2000);
                    }
                } finally {
                    this.f6969g = null;
                    if (this.f6972j) {
                        this.f6972j = false;
                        m32532k();
                    }
                }
            } catch (IOException e2) {
                throw new ContentDataSource$ContentDataSourceException(e2, 2000);
            }
        } catch (Throwable th) {
            this.f6970h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f6969g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f6969g = null;
                    if (this.f6972j) {
                        this.f6972j = false;
                        m32532k();
                    }
                    throw th;
                } catch (IOException e3) {
                    throw new ContentDataSource$ContentDataSourceException(e3, 2000);
                }
            } finally {
                this.f6969g = null;
                if (this.f6972j) {
                    this.f6972j = false;
                    m32532k();
                }
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f6968f;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        int i;
        AssetFileDescriptor openAssetFileDescriptor;
        try {
            try {
                Uri uri = c1221sj.f13780a;
                long j = c1221sj.f13786g;
                long j2 = c1221sj.f13785f;
                Uri normalizeScheme = uri.normalizeScheme();
                this.f6968f = normalizeScheme;
                m32533l();
                boolean equals = "content".equals(normalizeScheme.getScheme());
                ContentResolver contentResolver = this.f6967e;
                if (equals) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                    openAssetFileDescriptor = contentResolver.openTypedAssetFileDescriptor(normalizeScheme, "*/*", bundle);
                } else {
                    openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(normalizeScheme, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                }
                this.f6969g = openAssetFileDescriptor;
                if (openAssetFileDescriptor == null) {
                    i = 2000;
                    try {
                        throw new ContentDataSource$ContentDataSourceException(new IOException("Could not open file descriptor for: " + normalizeScheme), 2000);
                    } catch (IOException e) {
                        e = e;
                        if (e instanceof FileNotFoundException) {
                            i = 2005;
                        }
                        throw new ContentDataSource$ContentDataSourceException(e, i);
                    }
                }
                long length = openAssetFileDescriptor.getLength();
                FileDescriptor fileDescriptor = openAssetFileDescriptor.getFileDescriptor();
                FileInputStream m31038h = AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor);
                this.f6970h = m31038h;
                if (length != -1 && j2 > length) {
                    throw new ContentDataSource$ContentDataSourceException(null, 2008);
                }
                long startOffset = openAssetFileDescriptor.getStartOffset();
                long skip = m31038h.skip(startOffset + j2) - startOffset;
                if (skip != j2) {
                    throw new ContentDataSource$ContentDataSourceException(null, 2008);
                }
                if (length == -1) {
                    FileChannel channel = m31038h.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f6971i = -1L;
                    } else {
                        long position = size - channel.position();
                        this.f6971i = position;
                        if (position < 0) {
                            throw new ContentDataSource$ContentDataSourceException(null, 2008);
                        }
                    }
                } else {
                    long j3 = length - skip;
                    this.f6971i = j3;
                    if (j3 < 0) {
                        throw new ContentDataSource$ContentDataSourceException(null, 2008);
                    }
                }
                if (j != -1) {
                    long j4 = this.f6971i;
                    this.f6971i = j4 == -1 ? j : Math.min(j4, j);
                }
                this.f6972j = true;
                m32534m(c1221sj);
                return j != -1 ? j : this.f6971i;
            } catch (IOException e2) {
                e = e2;
                i = 2000;
            }
        } catch (ContentDataSource$ContentDataSourceException e3) {
            throw e3;
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f6971i;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new ContentDataSource$ContentDataSourceException(e, 2000);
                }
            }
            int read = ((FileInputStream) Util.castNonNull(this.f6970h)).read(bArr, i, i2);
            if (read != -1) {
                long j2 = this.f6971i;
                if (j2 != -1) {
                    this.f6971i = j2 - read;
                }
                m32531j(read);
                return read;
            }
        }
        return -1;
    }
}
