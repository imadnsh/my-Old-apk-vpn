package p000;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.AssetDataSource$AssetDataSourceException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: wi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8385wi extends AbstractC7696mm {

    /* renamed from: e */
    public final AssetManager f59892e;

    /* renamed from: f */
    public Uri f59893f;

    /* renamed from: g */
    public InputStream f59894g;

    /* renamed from: h */
    public long f59895h;

    /* renamed from: i */
    public boolean f59896i;

    public C8385wi(Context context) {
        super(false);
        this.f59892e = context.getAssets();
    }

    @Override // p000.InterfaceC0955OJ
    public final void close() {
        this.f59893f = null;
        try {
            try {
                InputStream inputStream = this.f59894g;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new AssetDataSource$AssetDataSourceException(e, 2000);
            }
        } finally {
            this.f59894g = null;
            if (this.f59896i) {
                this.f59896i = false;
                m32532k();
            }
        }
    }

    @Override // p000.InterfaceC0955OJ
    public final Uri getUri() {
        return this.f59893f;
    }

    @Override // p000.InterfaceC0955OJ
    public final long open(C1221SJ c1221sj) {
        try {
            Uri uri = c1221sj.f13780a;
            long j = c1221sj.f13785f;
            this.f59893f = uri;
            String str = (String) Assertions.checkNotNull(uri.getPath());
            if (str.startsWith("/android_asset/")) {
                str = str.substring(15);
            } else if (str.startsWith("/")) {
                str = str.substring(1);
            }
            m32533l();
            InputStream open = this.f59892e.open(str, 1);
            this.f59894g = open;
            if (open.skip(j) < j) {
                throw new AssetDataSource$AssetDataSourceException(null, 2008);
            }
            long j2 = c1221sj.f13786g;
            if (j2 != -1) {
                this.f59895h = j2;
            } else {
                long available = this.f59894g.available();
                this.f59895h = available;
                if (available == 2147483647L) {
                    this.f59895h = -1L;
                }
            }
            this.f59896i = true;
            m32534m(c1221sj);
            return this.f59895h;
        } catch (AssetDataSource$AssetDataSourceException e) {
            throw e;
        } catch (IOException e2) {
            throw new AssetDataSource$AssetDataSourceException(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f59895h;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new AssetDataSource$AssetDataSourceException(e, 2000);
                }
            }
            int read = ((InputStream) Util.castNonNull(this.f59894g)).read(bArr, i, i2);
            if (read != -1) {
                long j2 = this.f59895h;
                if (j2 != -1) {
                    this.f59895h = j2 - read;
                }
                m32531j(read);
                return read;
            }
        }
        return -1;
    }
}
