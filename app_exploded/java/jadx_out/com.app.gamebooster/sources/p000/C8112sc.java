package p000;

import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.AtomicFile;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.net.ftp.FTPReply;

/* renamed from: sc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8112sc implements InterfaceC1383Us {

    /* renamed from: f */
    public static final E80 f57086f = new E80();

    /* renamed from: a */
    public boolean f57087a;

    /* renamed from: b */
    public Object f57088b;

    /* renamed from: c */
    public Object f57089c;

    /* renamed from: d */
    public Object f57090d;

    /* renamed from: e */
    public Object f57091e;

    public C8112sc(InterfaceC12354o50 interfaceC12354o50, Format format, TimestampAdjuster timestampAdjuster, C1162RP c1162rp, boolean z) {
        this.f57088b = interfaceC12354o50;
        this.f57089c = format;
        this.f57090d = timestampAdjuster;
        this.f57091e = c1162rp;
        this.f57087a = z;
    }

    /* renamed from: c */
    public static int m34269c(C1256Ss c1256Ss, int i) {
        int hashCode = c1256Ss.f14173b.hashCode() + (c1256Ss.f14172a * 31);
        if (i < 2) {
            long m8170a = InterfaceC1540XE.m8170a(c1256Ss.f14176e);
            return (hashCode * 31) + ((int) (m8170a ^ (m8170a >>> 32)));
        }
        return c1256Ss.f14176e.hashCode() + (hashCode * 31);
    }

    /* renamed from: e */
    public static C1256Ss m34270e(int i, DataInputStream dataInputStream) {
        C0287EN m8320o;
        int readInt = dataInputStream.readInt();
        String readUTF = dataInputStream.readUTF();
        if (i < 2) {
            long readLong = dataInputStream.readLong();
            C10251bA2 c10251bA2 = new C10251bA2(9);
            c10251bA2.m10595E(Long.valueOf(readLong), "exo_len");
            m8320o = C0287EN.f3316c.m1873b(c10251bA2);
        } else {
            m8320o = Xx2.m8320o(dataInputStream);
        }
        return new C1256Ss(readInt, readUTF, m8320o);
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: A */
    public void mo7107A(C1256Ss c1256Ss, boolean z) {
        this.f57087a = true;
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: K */
    public void mo7111K(HashMap hashMap, SparseArray sparseArray) {
        Assertions.checkState(!this.f57087a);
        Cipher cipher = (Cipher) this.f57088b;
        AtomicFile atomicFile = (AtomicFile) this.f57090d;
        if (atomicFile.exists()) {
            DataInputStream dataInputStream = null;
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(atomicFile.openRead());
                DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
                try {
                    int readInt = dataInputStream2.readInt();
                    if (readInt >= 0 && readInt <= 2) {
                        if ((dataInputStream2.readInt() & 1) != 0) {
                            if (cipher != null) {
                                byte[] bArr = new byte[16];
                                dataInputStream2.readFully(bArr);
                                try {
                                    cipher.init(2, (Key) Util.castNonNull((SecretKeySpec) this.f57089c), new IvParameterSpec(bArr));
                                    dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                                } catch (InvalidAlgorithmParameterException e) {
                                    e = e;
                                    throw new IllegalStateException(e);
                                } catch (InvalidKeyException e2) {
                                    e = e2;
                                    throw new IllegalStateException(e);
                                }
                            }
                        }
                        int readInt2 = dataInputStream2.readInt();
                        int i = 0;
                        for (int i2 = 0; i2 < readInt2; i2++) {
                            C1256Ss m34270e = m34270e(readInt, dataInputStream2);
                            String str = m34270e.f14173b;
                            hashMap.put(str, m34270e);
                            sparseArray.put(m34270e.f14172a, str);
                            i += m34269c(m34270e, readInt);
                        }
                        int readInt3 = dataInputStream2.readInt();
                        boolean z = dataInputStream2.read() == -1;
                        if (readInt3 == i && z) {
                            Util.closeQuietly(dataInputStream2);
                            return;
                        }
                    }
                    Util.closeQuietly(dataInputStream2);
                } catch (IOException unused) {
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.closeQuietly(dataInputStream);
                    }
                    hashMap.clear();
                    sparseArray.clear();
                    atomicFile.delete();
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = dataInputStream2;
                    if (dataInputStream != null) {
                        Util.closeQuietly(dataInputStream);
                    }
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
            hashMap.clear();
            sparseArray.clear();
            atomicFile.delete();
        }
    }

    /* renamed from: a */
    public void m34271a(C13697wJ0 c13697wJ0, float f, long j) {
        C8333vu c8333vu = c13697wJ0.f59631a;
        float floatValue = ((Number) ((C0844Mb) this.f57089c).m4754d()).floatValue();
        if (floatValue > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            long m36408b = C8604zz.m36408b(floatValue, j);
            if (!this.f57087a) {
                InterfaceC0562IW.m3584g(c13697wJ0, m36408b, f, 0L, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                return;
            }
            float m33005d = C12417oV1.m33005d(c8333vu.mo3592b());
            float m33003b = C12417oV1.m33003b(c8333vu.mo3592b());
            C0495HS c0495hs = c8333vu.f59386b;
            long m3158G = c0495hs.m3158G();
            c0495hs.m3155B().mo28761n();
            try {
                ((C0495HS) ((Q71) c0495hs.f5793a).f12243a).m3155B().mo28752e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m33005d, m33003b, 1);
                InterfaceC0562IW.m3584g(c13697wJ0, m36408b, f, 0L, 0, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
            } finally {
                c0495hs.m3155B().mo28755h();
                c0495hs.m3172V(m3158G);
            }
        }
    }

    /* renamed from: b */
    public void m34272b(InterfaceC9618Rx0 interfaceC9618Rx0, InterfaceC1218SG interfaceC1218SG) {
        ArrayList arrayList = (ArrayList) this.f57090d;
        if (interfaceC9618Rx0 instanceof C11479il0) {
            arrayList.add(interfaceC9618Rx0);
        } else if (interfaceC9618Rx0 instanceof C11642jl0) {
            arrayList.remove(((C11642jl0) interfaceC9618Rx0).f50318a);
        } else if (interfaceC9618Rx0 instanceof C9300Ma0) {
            arrayList.add(interfaceC9618Rx0);
        } else if (interfaceC9618Rx0 instanceof C9354Na0) {
            arrayList.remove(((C9354Na0) interfaceC9618Rx0).f10268a);
        } else if (interfaceC9618Rx0 instanceof C7895pW) {
            arrayList.add(interfaceC9618Rx0);
        } else if (interfaceC9618Rx0 instanceof C7963qW) {
            arrayList.remove(((C7963qW) interfaceC9618Rx0).f55628a);
        } else if (!(interfaceC9618Rx0 instanceof C7814oW)) {
            return;
        } else {
            arrayList.remove(((C7814oW) interfaceC9618Rx0).f54033a);
        }
        InterfaceC9618Rx0 interfaceC9618Rx02 = (InterfaceC9618Rx0) AbstractC8207tz.m34806b1(arrayList);
        if (AbstractC10379bz0.m10859k((InterfaceC9618Rx0) this.f57091e, interfaceC9618Rx02)) {
            return;
        }
        if (interfaceC9618Rx02 != null) {
            C10434cJ1 c10434cJ1 = (C10434cJ1) ((InterfaceC13254te0) this.f57088b).invoke();
            boolean z = interfaceC9618Rx02 instanceof C11479il0;
            float f = z ? c10434cJ1.f22380c : interfaceC9618Rx02 instanceof C9300Ma0 ? c10434cJ1.f22379b : interfaceC9618Rx02 instanceof C7895pW ? c10434cJ1.f22378a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            C11952lf2 c11952lf2 = AbstractC11739kJ1.f50757a;
            if (!z) {
                if (interfaceC9618Rx02 instanceof C9300Ma0) {
                    c11952lf2 = new C11952lf2(45, AbstractC1037PY.f11648b, 2);
                } else if (interfaceC9618Rx02 instanceof C7895pW) {
                    c11952lf2 = new C11952lf2(45, AbstractC1037PY.f11648b, 2);
                }
            }
            AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C11363i02(this, f, c11952lf2, null), 3);
        } else {
            InterfaceC9618Rx0 interfaceC9618Rx03 = (InterfaceC9618Rx0) this.f57091e;
            C11952lf2 c11952lf22 = AbstractC11739kJ1.f50757a;
            if (!(interfaceC9618Rx03 instanceof C11479il0) && !(interfaceC9618Rx03 instanceof C9300Ma0) && (interfaceC9618Rx03 instanceof C7895pW)) {
                c11952lf22 = new C11952lf2(FTPReply.FILE_STATUS_OK, AbstractC1037PY.f11648b, 2);
            }
            AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C11526j02(this, c11952lf22, null), 3);
        }
        this.f57091e = interfaceC9618Rx02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public int m34273d(C9076Hw0 c9076Hw0, AndroidComposeView androidComposeView, boolean z) {
        Object[] objArr;
        int i;
        int i2;
        C11313hk0 c11313hk0 = (C11313hk0) this.f57089c;
        C11802kk0 c11802kk0 = (C11802kk0) this.f57091e;
        if (this.f57087a) {
            return 0;
        }
        try {
            this.f57087a = true;
            C11437iV1 m34443T = ((C13132sr2) this.f57090d).m34443T(c9076Hw0, androidComposeView);
            ST0 st0 = (ST0) m34443T.f47148c;
            int m6725g = st0.m6725g();
            for (int i3 = 0; i3 < m6725g; i3++) {
                C9765Up1 c9765Up1 = (C9765Up1) st0.m6726h(i3);
                if (!c9765Up1.f15747d && !c9765Up1.f15751h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int m6725g2 = st0.m6725g();
            for (int i4 = 0; i4 < m6725g2; i4++) {
                C9765Up1 c9765Up12 = (C9765Up1) st0.m6726h(i4);
                if (objArr != false || AbstractC12586pY0.m33279g(c9765Up12)) {
                    ((LayoutNode) this.f57088b).m9462C(c9765Up12.f15746c, (C11802kk0) this.f57091e, c9765Up12.f15752i, true);
                    if (!c11802kk0.f51093a.m1775h()) {
                        c11313hk0.m30118a(c9765Up12.f15744a, c11802kk0, AbstractC12586pY0.m33279g(c9765Up12));
                        c11802kk0.clear();
                    }
                }
            }
            boolean m30119b = c11313hk0.m30119b(m34443T, z);
            if (!m34443T.f47147b) {
                int m6725g3 = st0.m6725g();
                for (int i5 = 0; i5 < m6725g3; i5++) {
                    C9765Up1 c9765Up13 = (C9765Up1) st0.m6726h(i5);
                    if (!C13089sd1.m34277b(AbstractC12586pY0.m33259B(c9765Up13, true), 0L) && c9765Up13.m7424b()) {
                        i = 1;
                        break;
                    }
                }
            }
            i = 0;
            int m6725g4 = st0.m6725g();
            int i6 = 0;
            while (true) {
                if (i6 >= m6725g4) {
                    i2 = 0;
                    break;
                }
                if (((C9765Up1) st0.m6726h(i6)).m7424b()) {
                    i2 = 1;
                    break;
                }
                i6++;
            }
            int i7 = (m30119b ? 1 : 0) | (i << 1) | (i2 << 2);
            this.f57087a = false;
            return i7;
        } catch (Throwable th) {
            this.f57087a = false;
            throw th;
        }
    }

    @Override // p000.InterfaceC1383Us
    public void delete() {
        ((AtomicFile) this.f57090d).delete();
    }

    /* renamed from: f */
    public boolean m34274f(int i, Bitmap bitmap) {
        try {
            ((C12273ne0) this.f57090d).m32788r(i, bitmap);
            return true;
        } catch (IllegalStateException e) {
            if (!AbstractC13498v50.f58836a.m7861m(6)) {
                return false;
            }
            W81.m7859o(C8112sc.class.getSimpleName(), 6, "Rendering of frame unsuccessful. Frame number: " + i, e);
            return false;
        }
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: g */
    public void mo7134g(C1256Ss c1256Ss) {
        this.f57087a = true;
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: h */
    public boolean mo7136h() {
        return ((AtomicFile) this.f57090d).exists();
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: k */
    public void mo7142k(HashMap hashMap) {
        if (this.f57087a) {
            mo7149y(hashMap);
        }
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: n */
    public void mo7145n(long j) {
    }

    @Override // p000.InterfaceC1383Us
    /* renamed from: y */
    public void mo7149y(HashMap hashMap) {
        DataOutputStream dataOutputStream;
        AtomicFile atomicFile = (AtomicFile) this.f57090d;
        DataOutputStream dataOutputStream2 = null;
        try {
            OutputStream startWrite = atomicFile.startWrite();
            AI1 ai1 = (AI1) this.f57091e;
            if (ai1 == null) {
                this.f57091e = new AI1(startWrite);
            } else {
                ai1.m135c(startWrite);
            }
            dataOutputStream = new DataOutputStream((AI1) this.f57091e);
        } catch (Throwable th) {
            th = th;
        }
        try {
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(hashMap.size());
            int i = 0;
            for (C1256Ss c1256Ss : hashMap.values()) {
                dataOutputStream.writeInt(c1256Ss.f14172a);
                dataOutputStream.writeUTF(c1256Ss.f14173b);
                Xx2.m8321r(c1256Ss.f14176e, dataOutputStream);
                i += m34269c(c1256Ss, 2);
            }
            dataOutputStream.writeInt(i);
            atomicFile.endWrite(dataOutputStream);
            Util.closeQuietly(null);
            this.f57087a = false;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            Util.closeQuietly(dataOutputStream2);
            throw th;
        }
    }

    public C8112sc(boolean z, InterfaceC13254te0 interfaceC13254te0) {
        this.f57087a = z;
        this.f57088b = interfaceC13254te0;
        this.f57089c = AbstractC12937rh0.m33907a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f57090d = new ArrayList();
    }
}
