package p000;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import io.sentry.android.core.AbstractC6925S;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: c12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10387c12 implements NH1 {

    /* renamed from: a */
    public final ArrayList f22228a;

    /* renamed from: b */
    public final C6459ds f22229b;

    /* renamed from: c */
    public final C13210tK0 f22230c;

    public C10387c12(ArrayList arrayList, C6459ds c6459ds, C13210tK0 c13210tK0) {
        this.f22228a = arrayList;
        this.f22229b = c6459ds;
        this.f22230c = c13210tK0;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        return !((Boolean) c8721Bg1.m711a(AbstractC8828Dg0.f2814b)).booleanValue() && AbstractC6490eM.m29047Q(this.f22228a, (InputStream) obj, this.f22230c) == ImageHeaderParser$ImageType.GIF;
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        byte[] bArr;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int read = inputStream.read(bArr2);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, read);
            }
            byteArrayOutputStream.flush();
            bArr = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                AbstractC6925S.m30742A("StreamGifDecoder", "Error reading data from stream", e);
            }
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return this.f22229b.mo226b(ByteBuffer.wrap(bArr), i, i2, c8721Bg1);
    }
}
