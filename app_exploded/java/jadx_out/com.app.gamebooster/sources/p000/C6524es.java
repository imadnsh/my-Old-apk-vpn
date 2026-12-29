package p000;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.C2921a;
import java.nio.ByteBuffer;

/* renamed from: es */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6524es implements InterfaceC0486HJ {

    /* renamed from: a */
    public final /* synthetic */ int f44435a;

    public /* synthetic */ C6524es(int i) {
        this.f44435a = i;
    }

    @Override // p000.InterfaceC0486HJ
    /* renamed from: a */
    public final Class mo3038a() {
        switch (this.f44435a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // p000.InterfaceC0486HJ
    /* renamed from: b */
    public final InterfaceC0549IJ mo3039b(Object obj) {
        switch (this.f44435a) {
            case 0:
                return new T41((ByteBuffer) obj, 7);
            case 1:
                return new C0613JJ(obj);
            default:
                return new C2921a((ParcelFileDescriptor) obj);
        }
    }
}
