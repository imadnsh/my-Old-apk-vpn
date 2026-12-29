package p000;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* renamed from: sQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13059sQ0 extends AbstractC14198zQ0 {

    /* renamed from: c */
    public final /* synthetic */ int f56985c = 0;

    /* renamed from: d */
    public final Object f56986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13059sQ0(Executor executor, C9076Hw0 c9076Hw0, AssetManager assetManager) {
        super(executor, c9076Hw0);
        AbstractC10379bz0.m10865q(executor, "executor");
        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
        AbstractC10379bz0.m10865q(assetManager, "assetManager");
        this.f56986d = assetManager;
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: d */
    public final F00 mo34229d(C9120Ir0 c9120Ir0) {
        int i;
        int i2;
        switch (this.f56985c) {
            case 0:
                AbstractC10379bz0.m10865q(c9120Ir0, "imageRequest");
                AssetManager assetManager = (AssetManager) this.f56986d;
                Uri uri = c9120Ir0.f6636b;
                String path = uri.getPath();
                AbstractC10379bz0.m10862n(path);
                String substring = path.substring(1);
                AbstractC10379bz0.m10864p(substring, "substring(...)");
                InputStream open = assetManager.open(substring, 2);
                AssetFileDescriptor assetFileDescriptor = null;
                try {
                    String path2 = uri.getPath();
                    AbstractC10379bz0.m10862n(path2);
                    String substring2 = path2.substring(1);
                    AbstractC10379bz0.m10864p(substring2, "substring(...)");
                    assetFileDescriptor = assetManager.openFd(substring2);
                    i = (int) assetFileDescriptor.getLength();
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    if (assetFileDescriptor != null) {
                        try {
                            assetFileDescriptor.close();
                        } catch (IOException unused3) {
                        }
                    }
                    i = -1;
                } catch (Throwable th) {
                    if (assetFileDescriptor != null) {
                        try {
                            assetFileDescriptor.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
                return m36310c(i, open);
            default:
                AbstractC10379bz0.m10865q(c9120Ir0, "imageRequest");
                Resources resources = (Resources) this.f56986d;
                InputStream openRawResource = resources.openRawResource(Y81.m8444f(c9120Ir0));
                AssetFileDescriptor assetFileDescriptor2 = null;
                try {
                    assetFileDescriptor2 = resources.openRawResourceFd(Y81.m8444f(c9120Ir0));
                    i2 = (int) assetFileDescriptor2.getLength();
                    try {
                        assetFileDescriptor2.close();
                    } catch (IOException unused5) {
                    }
                } catch (Resources.NotFoundException unused6) {
                    if (assetFileDescriptor2 != null) {
                        try {
                            assetFileDescriptor2.close();
                        } catch (IOException unused7) {
                        }
                    }
                    i2 = -1;
                } catch (Throwable th2) {
                    if (assetFileDescriptor2 != null) {
                        try {
                            assetFileDescriptor2.close();
                        } catch (IOException unused8) {
                        }
                    }
                    throw th2;
                }
                return m36310c(i2, openRawResource);
        }
    }

    @Override // p000.AbstractC14198zQ0
    /* renamed from: e */
    public final String mo34230e() {
        switch (this.f56985c) {
            case 0:
                return "LocalAssetFetchProducer";
            default:
                return "LocalResourceFetchProducer";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13059sQ0(Executor executor, C9076Hw0 c9076Hw0, Resources resources) {
        super(executor, c9076Hw0);
        AbstractC10379bz0.m10865q(executor, "executor");
        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
        AbstractC10379bz0.m10865q(resources, "resources");
        this.f56986d = resources;
    }
}
