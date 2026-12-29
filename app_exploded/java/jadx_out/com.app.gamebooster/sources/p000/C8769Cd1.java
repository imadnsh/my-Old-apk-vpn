package p000;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import java.io.EOFException;

/* renamed from: Cd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8769Cd1 {

    /* renamed from: a */
    public int f2098a;

    /* renamed from: b */
    public long f2099b;

    /* renamed from: c */
    public int f2100c;

    /* renamed from: d */
    public int f2101d;

    /* renamed from: e */
    public int f2102e;

    /* renamed from: f */
    public final int[] f2103f = new int[255];

    /* renamed from: g */
    public final ParsableByteArray f2104g = new ParsableByteArray(255);

    /* renamed from: a */
    public final boolean m1267a(InterfaceC12520p50 interfaceC12520p50, boolean z) {
        boolean z2;
        boolean z3;
        this.f2098a = 0;
        this.f2099b = 0L;
        this.f2100c = 0;
        this.f2101d = 0;
        this.f2102e = 0;
        ParsableByteArray parsableByteArray = this.f2104g;
        parsableByteArray.reset(27);
        try {
            z2 = interfaceC12520p50.mo5271a(parsableByteArray.getData(), 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && parsableByteArray.readUnsignedInt() == 1332176723) {
            if (parsableByteArray.readUnsignedByte() == 0) {
                this.f2098a = parsableByteArray.readUnsignedByte();
                this.f2099b = parsableByteArray.readLittleEndianLong();
                parsableByteArray.readLittleEndianUnsignedInt();
                parsableByteArray.readLittleEndianUnsignedInt();
                parsableByteArray.readLittleEndianUnsignedInt();
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                this.f2100c = readUnsignedByte;
                this.f2101d = readUnsignedByte + 27;
                parsableByteArray.reset(readUnsignedByte);
                try {
                    z3 = interfaceC12520p50.mo5271a(parsableByteArray.getData(), 0, this.f2100c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.f2100c; i++) {
                        int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                        this.f2103f[i] = readUnsignedByte2;
                        this.f2102e += readUnsignedByte2;
                    }
                    return true;
                }
            } else if (!z) {
                throw ParserException.createForUnsupportedContainerFeature("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m1268b(InterfaceC12520p50 interfaceC12520p50, long j) {
        boolean z;
        Assertions.checkArgument(interfaceC12520p50.getPosition() == interfaceC12520p50.mo5275e());
        ParsableByteArray parsableByteArray = this.f2104g;
        parsableByteArray.reset(4);
        while (true) {
            if (j != -1 && interfaceC12520p50.getPosition() + 4 >= j) {
                break;
            }
            try {
                z = interfaceC12520p50.mo5271a(parsableByteArray.getData(), 0, 4, true);
            } catch (EOFException unused) {
                z = false;
            }
            if (!z) {
                break;
            }
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt() == 1332176723) {
                interfaceC12520p50.mo5272b();
                return true;
            }
            interfaceC12520p50.mo5279i(1);
        }
        do {
            if (j != -1 && interfaceC12520p50.getPosition() >= j) {
                break;
            }
        } while (interfaceC12520p50.mo5278h(1) != -1);
        return false;
    }
}
