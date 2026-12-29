package com.google.android.gms.internal.measurement;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p000.AbstractC14245zj0;
import p000.AbstractC1676ZI;
import p000.AbstractC8122sm;
import p000.AbstractC8432xM;
import p000.AbstractC8780Cj0;
import p000.C10882f31;
import p000.C11045g31;
import p000.C14083yj0;
import p000.InterfaceC11861l32;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzmz {
    private final AbstractC8122sm zza = AbstractC8122sm.f57208a;
    private final InterfaceC11861l32 zzb;
    private final InterfaceC11861l32 zzc;

    public zzmz(final zzacr zzacrVar, final String str, String str2) {
        this.zzb = AbstractC1676ZI.m8910J(new InterfaceC11861l32() { // from class: com.google.android.gms.internal.measurement.zzmy
            @Override // p000.InterfaceC11861l32
            public final /* synthetic */ Object get() {
                return zzmz.this.zzb(zzacrVar);
            }
        });
        final String str3 = "";
        this.zzc = AbstractC1676ZI.m8910J(new InterfaceC11861l32(str, str3) { // from class: com.google.android.gms.internal.measurement.zzmx
            private final /* synthetic */ String zzb;
            private final /* synthetic */ String zzc = "";

            @Override // p000.InterfaceC11861l32
            public final /* synthetic */ Object get() {
                return zzmz.this.zzc(this.zzb, this.zzc);
            }
        });
    }

    public final File zza() {
        String str = (String) this.zzb.get();
        String str2 = (String) this.zzc.get();
        return new File(AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length() + 3), str, "/", str2, ".pb"));
    }

    public final /* synthetic */ String zzb(zzacr zzacrVar) {
        return this.zza.m34415a(zzacrVar.zzm());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String zzc(String str, String str2) {
        long j;
        char c;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        int i = AbstractC8780Cj0.f2172a;
        int i2 = C11045g31.f45360l;
        C10882f31 m29288c = new C10882f31().m29288c(str.getBytes());
        ByteBuffer byteBuffer = m29288c.f44606a;
        byteBuffer.put((byte) 0);
        if (byteBuffer.remaining() < 8) {
            m29288c.m29286a();
        }
        C10882f31 m29288c2 = m29288c.m29288c("".getBytes());
        m29288c2.m29286a();
        ByteBuffer byteBuffer2 = m29288c2.f44606a;
        byteBuffer2.flip();
        if (byteBuffer2.remaining() > 0) {
            m29288c2.f44611f = byteBuffer2.remaining() + m29288c2.f44611f;
            long j8 = 0;
            switch (byteBuffer2.remaining()) {
                case 1:
                    j = 0;
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 2:
                    c = '\b';
                    j2 = 0;
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 3:
                    c = '\b';
                    j3 = 0;
                    j2 = j3 ^ ((byteBuffer2.get(2) & 255) << 16);
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 4:
                    c = '\b';
                    j4 = 0;
                    j3 = j4 ^ ((byteBuffer2.get(3) & 255) << 24);
                    j2 = j3 ^ ((byteBuffer2.get(2) & 255) << 16);
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 5:
                    c = '\b';
                    j5 = 0;
                    j4 = j5 ^ ((byteBuffer2.get(4) & 255) << 32);
                    j3 = j4 ^ ((byteBuffer2.get(3) & 255) << 24);
                    j2 = j3 ^ ((byteBuffer2.get(2) & 255) << 16);
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 6:
                    j6 = 0;
                    c = '\b';
                    j5 = ((byteBuffer2.get(5) & 255) << 40) ^ j6;
                    j4 = j5 ^ ((byteBuffer2.get(4) & 255) << 32);
                    j3 = j4 ^ ((byteBuffer2.get(3) & 255) << 24);
                    j2 = j3 ^ ((byteBuffer2.get(2) & 255) << 16);
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 7:
                    j6 = (byteBuffer2.get(6) & 255) << 48;
                    c = '\b';
                    j5 = ((byteBuffer2.get(5) & 255) << 40) ^ j6;
                    j4 = j5 ^ ((byteBuffer2.get(4) & 255) << 32);
                    j3 = j4 ^ ((byteBuffer2.get(3) & 255) << 24);
                    j2 = j3 ^ ((byteBuffer2.get(2) & 255) << 16);
                    j = j2 ^ ((byteBuffer2.get(1) & 255) << c);
                    j7 = j ^ (byteBuffer2.get(0) & 255);
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 8:
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 9:
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 10:
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 11:
                    j8 ^= (byteBuffer2.get(10) & 255) << 16;
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 12:
                    j8 ^= (byteBuffer2.get(11) & 255) << 24;
                    j8 ^= (byteBuffer2.get(10) & 255) << 16;
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 13:
                    j8 ^= (byteBuffer2.get(12) & 255) << 32;
                    j8 ^= (byteBuffer2.get(11) & 255) << 24;
                    j8 ^= (byteBuffer2.get(10) & 255) << 16;
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 14:
                    j8 ^= (byteBuffer2.get(13) & 255) << 40;
                    j8 ^= (byteBuffer2.get(12) & 255) << 32;
                    j8 ^= (byteBuffer2.get(11) & 255) << 24;
                    j8 ^= (byteBuffer2.get(10) & 255) << 16;
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                case 15:
                    j8 = (byteBuffer2.get(14) & 255) << 48;
                    j8 ^= (byteBuffer2.get(13) & 255) << 40;
                    j8 ^= (byteBuffer2.get(12) & 255) << 32;
                    j8 ^= (byteBuffer2.get(11) & 255) << 24;
                    j8 ^= (byteBuffer2.get(10) & 255) << 16;
                    j8 ^= (byteBuffer2.get(9) & 255) << 8;
                    j8 ^= byteBuffer2.get(8) & 255;
                    j7 = byteBuffer2.getLong();
                    m29288c2.f44609d = (Long.rotateLeft(j7 * (-8663945395140668459L), 31) * 5545529020109919103L) ^ m29288c2.f44609d;
                    m29288c2.f44610e ^= Long.rotateLeft(j8 * 5545529020109919103L, 33) * (-8663945395140668459L);
                    byteBuffer2.position(byteBuffer2.limit());
                    break;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
        long j9 = m29288c2.f44609d;
        long j10 = m29288c2.f44611f;
        long j11 = j9 ^ j10;
        long j12 = j10 ^ m29288c2.f44610e;
        long j13 = j11 + j12;
        long j14 = j12 + j13;
        long j15 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
        long j16 = (j15 ^ (j15 >>> 33)) * (-4265267296055464877L);
        long j17 = (j14 ^ (j14 >>> 33)) * (-49064778989728563L);
        long j18 = (j17 ^ (j17 >>> 33)) * (-4265267296055464877L);
        long j19 = j18 ^ (j18 >>> 33);
        long j20 = (j16 ^ (j16 >>> 33)) + j19;
        m29288c2.f44609d = j20;
        m29288c2.f44610e = j19 + j20;
        byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(m29288c2.f44609d).putLong(m29288c2.f44610e).array();
        char[] cArr = AbstractC14245zj0.f61977a;
        new C14083yj0(array);
        return this.zza.m34415a((byte[]) array.clone());
    }
}
