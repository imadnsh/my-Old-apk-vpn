package p000;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;

/* renamed from: tD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13196tD0 implements InterfaceC9919Xl1 {

    /* renamed from: a */
    public final /* synthetic */ int f57624a;

    static {
        int i = X40.f17388b;
    }

    public /* synthetic */ C13196tD0(int i) {
        this.f57624a = i;
    }

    @Override // p000.InterfaceC9919Xl1
    /* renamed from: a */
    public final Object mo8265a(C6534ez c6534ez, X40 x40) {
        switch (this.f57624a) {
            case 0:
                return new C13522vD0(c6534ez);
            case 1:
                return new C13685wD0(c6534ez);
            case 2:
                return new C14010yD0(c6534ez, x40);
            case 3:
                return new DD0(c6534ez, x40);
            case 4:
                return new CD0(c6534ez);
            case 5:
                return new C9611Rt1(c6534ez, x40);
            case 6:
                return new C9503Pt1(c6534ez, x40);
            case 7:
                return new C9449Ot1(c6534ez, x40);
            case 8:
                return new C9773Ut1(c6534ez, x40);
            case 9:
                return new C9827Vt1(c6534ez);
            case 10:
                return new C9935Xt1(c6534ez, x40);
            case 11:
                return new C10043Zt1(c6534ez, x40);
            case 12:
                return new C10692du1(c6534ez, x40);
            case 13:
                return new C11018fu1(c6534ez, x40);
            case 14:
                return new C11507iu1(c6534ez, x40);
            case 15:
                return new C11833ku1(c6534ez, x40);
            case 16:
                return new C12488ou1(c6534ez, x40);
            case 17:
                return new C12814qu1(c6534ez, x40);
            case 18:
                return new C13140su1(c6534ez, x40);
            case 19:
                return new C13792wu1(c6534ez, x40);
            case 20:
                return new C13629vu1(c6534ez);
            case 21:
                return new C13955xu1(c6534ez);
            case 22:
                return new C8803Cu1(c6534ez, x40);
            case 23:
                return new C8695Au1(c6534ez, x40);
            case 24:
                return new C8911Eu1(c6534ez, x40);
            case 25:
                return new C9073Hu1(c6534ez, x40);
            case 26:
                return new C9127Iu1(c6534ez, x40);
            case 27:
                return new C9235Ku1(c6534ez, x40);
            case 28:
                return new C9451Ou1(c6534ez);
            default:
                return new C9505Pu1(c6534ez, x40);
        }
    }

    /* renamed from: b */
    public final AbstractC0200D1 m34610b(ByteArrayInputStream byteArrayInputStream, X40 x40) {
        AbstractC0200D1 abstractC0200D1;
        try {
            int read = byteArrayInputStream.read();
            if (read == -1) {
                abstractC0200D1 = null;
            } else {
                if ((read & 128) != 0) {
                    read &= 127;
                    int i = 7;
                    while (true) {
                        if (i >= 32) {
                            while (i < 64) {
                                int read2 = byteArrayInputStream.read();
                                if (read2 == -1) {
                                    throw InvalidProtocolBufferException.m32057b();
                                }
                                if ((read2 & 128) != 0) {
                                    i += 7;
                                }
                            }
                            throw new InvalidProtocolBufferException("CodedInputStream encountered a malformed varint.");
                        }
                        int read3 = byteArrayInputStream.read();
                        if (read3 == -1) {
                            throw InvalidProtocolBufferException.m32057b();
                        }
                        read |= (read3 & 127) << i;
                        if ((read3 & 128) == 0) {
                            break;
                        }
                        i += 7;
                    }
                }
                C6534ez c6534ez = new C6534ez(new C0069B1(byteArrayInputStream, read, 0));
                AbstractC0200D1 abstractC0200D12 = (AbstractC0200D1) mo8265a(c6534ez, x40);
                try {
                    c6534ez.m29254a(0);
                    abstractC0200D1 = abstractC0200D12;
                } catch (InvalidProtocolBufferException e) {
                    e.f51159a = abstractC0200D12;
                    throw e;
                }
            }
            if (abstractC0200D1 == null || abstractC0200D1.isInitialized()) {
                return abstractC0200D1;
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
            invalidProtocolBufferException.f51159a = abstractC0200D1;
            throw invalidProtocolBufferException;
        } catch (IOException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        }
    }
}
