package p000;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import io.sentry.config.AbstractC7152a;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: uQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13385uQ0 extends AbstractC14198zQ0 {

    /* renamed from: c */
    public final /* synthetic */ int f58436c;

    /* renamed from: d */
    public final ContentResolver f58437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13385uQ0(Executor executor, C9076Hw0 c9076Hw0, ContentResolver contentResolver, int i) {
        super(executor, c9076Hw0);
        this.f58436c = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(executor, "executor");
                AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                AbstractC10379bz0.m10865q(contentResolver, "contentResolver");
                super(executor, c9076Hw0);
                this.f58437d = contentResolver;
                break;
            default:
                AbstractC10379bz0.m10865q(executor, "executor");
                AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                AbstractC10379bz0.m10865q(contentResolver, "contentResolver");
                this.f58437d = contentResolver;
                break;
        }
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: d */
    public final F00 mo34229d(C9120Ir0 c9120Ir0) {
        F00 f00;
        ParcelFileDescriptor openFileDescriptor;
        InputStream createInputStream;
        int i = this.f58436c;
        ContentResolver contentResolver = this.f58437d;
        AbstractC10379bz0.m10865q(c9120Ir0, "imageRequest");
        switch (i) {
            case 0:
                Uri uri = c9120Ir0.f6636b;
                AbstractC10379bz0.m10864p(uri, "getSourceUri(...)");
                Uri uri2 = Ck2.f2204a;
                if (uri.getPath() == null || !"content".equals(Ck2.m1380b(uri)) || !"com.android.contacts".equals(uri.getAuthority()) || uri.getPath().startsWith(Ck2.f2204a.getPath())) {
                    String uri3 = uri.toString();
                    if (uri3.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || uri3.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString())) {
                        try {
                            openFileDescriptor = contentResolver.openFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                        } catch (FileNotFoundException unused) {
                            f00 = null;
                        }
                        if (openFileDescriptor == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        FileDescriptor fileDescriptor = openFileDescriptor.getFileDescriptor();
                        F00 m36310c = m36310c((int) openFileDescriptor.getStatSize(), AbstractC7152a.m31038h(new FileInputStream(fileDescriptor), fileDescriptor));
                        openFileDescriptor.close();
                        f00 = m36310c;
                        if (f00 != null) {
                            return f00;
                        }
                    }
                    InputStream openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream != null) {
                        return m36310c(-1, openInputStream);
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                String uri4 = uri.toString();
                AbstractC10379bz0.m10864p(uri4, "toString(...)");
                if (E12.m1724k0(uri4, "/photo", false)) {
                    createInputStream = contentResolver.openInputStream(uri);
                } else {
                    String uri5 = uri.toString();
                    AbstractC10379bz0.m10864p(uri5, "toString(...)");
                    if (E12.m1724k0(uri5, "/display_photo", false)) {
                        try {
                            AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                            if (openAssetFileDescriptor == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            createInputStream = openAssetFileDescriptor.createInputStream();
                        } catch (IOException unused2) {
                            throw new IOException(AbstractC9327Mm1.m4807n(uri, "Contact photo does not exist: "));
                        }
                    } else {
                        InputStream openContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
                        if (openContactPhotoInputStream == null) {
                            throw new IOException(AbstractC9327Mm1.m4807n(uri, "Contact photo does not exist: "));
                        }
                        createInputStream = openContactPhotoInputStream;
                    }
                }
                if (createInputStream != null) {
                    return m36310c(-1, createInputStream);
                }
                throw new IllegalStateException("Required value was null.");
            default:
                InputStream openInputStream2 = contentResolver.openInputStream(c9120Ir0.f6636b);
                if (openInputStream2 != null) {
                    return m36310c(-1, openInputStream2);
                }
                throw new IllegalStateException("ContentResolver returned null InputStream");
        }
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: e */
    public final String mo34230e() {
        switch (this.f58436c) {
            case 0:
                return "LocalContentUriFetchProducer";
            default:
                return "QualifiedResourceFetchProducer";
        }
    }
}
