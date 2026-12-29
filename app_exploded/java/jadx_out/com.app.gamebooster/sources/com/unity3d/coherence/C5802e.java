package com.unity3d.coherence;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000.AbstractC8432xM;
import p000.InterfaceC7709mz;

/* renamed from: com.unity3d.coherence.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5802e implements InterfaceC7709mz {

    /* renamed from: a */
    public final long f41383a;

    /* renamed from: b */
    public final ReentrantReadWriteLock f41384b = new ReentrantReadWriteLock();

    /* renamed from: c */
    public final AtomicInteger f41385c = new AtomicInteger();

    /* renamed from: d */
    public byte[] f41386d;

    /* renamed from: e */
    public long[] f41387e;

    /* renamed from: f */
    public boolean f41388f;

    public C5802e(long j, byte[] bArr) {
        if (bArr.length == 0) {
            throw new CoherenceException("wasmBytes is null or empty");
        }
        this.f41383a = j;
        this.f41386d = (byte[]) bArr.clone();
        this.f41387e = new long[1];
        try {
            long j2 = this.f41383a;
            for (int i = 0; i < this.f41387e.length; i++) {
                long vmCreate = CoherenceBridge.vmCreate(j2, this.f41386d);
                if (vmCreate == 0) {
                    throw new CoherenceException(AbstractC8432xM.m35717c(i, "create_vm failed on slot ", ": ", CoherenceBridge.vmLastError(j2)));
                }
                this.f41387e[i] = vmCreate;
            }
        } catch (CoherenceException e) {
            long[] jArr = this.f41387e;
            if (jArr != null) {
                for (int i2 = 0; i2 < jArr.length; i2++) {
                    long j3 = jArr[i2];
                    if (j3 != 0) {
                        CoherenceBridge.vmDrop(this.f41383a, j3);
                        jArr[i2] = 0;
                    }
                }
            }
            throw e;
        }
    }

    /* renamed from: c */
    public final byte[] m27283c(byte[] bArr) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f41384b;
        reentrantReadWriteLock.readLock().lock();
        try {
            if (this.f41388f) {
                throw new CoherenceException("pipeline closed");
            }
            if (this.f41387e.length == 0) {
                throw new CoherenceException("no VMs");
            }
            int floorMod = Math.floorMod(this.f41385c.getAndIncrement(), this.f41387e.length);
            long j = this.f41387e[floorMod];
            if (j == 0) {
                throw new CoherenceException("slot " + floorMod + " has no VM");
            }
            try {
                VmInvokeResult vmInvokeMain = CoherenceBridge.vmInvokeMain(this.f41383a, j, bArr);
                if (vmInvokeMain.status == 0) {
                    byte[] bArr2 = vmInvokeMain.bytes;
                    if (bArr2 == null) {
                        bArr2 = new byte[0];
                    }
                    return bArr2;
                }
                String str = vmInvokeMain.errorMessage;
                if (str == null) {
                    str = "";
                }
                throw new CoherenceException(str);
            } catch (Throwable th) {
                throw new CoherenceException(th.toString());
            }
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f41384b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!this.f41388f) {
                this.f41388f = true;
                long[] jArr = this.f41387e;
                if (jArr != null) {
                    for (int i = 0; i < jArr.length; i++) {
                        long j = jArr[i];
                        if (j != 0) {
                            CoherenceBridge.vmDrop(this.f41383a, j);
                            jArr[i] = 0;
                        }
                    }
                }
                this.f41387e = new long[0];
            }
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
    }

    /* renamed from: e */
    public final void m27284e(byte[] bArr) {
        if (bArr.length == 0) {
            throw new CoherenceException("wasmBytes is null or empty");
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f41384b;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (this.f41388f) {
                throw new CoherenceException("pipeline closed");
            }
            this.f41386d = (byte[]) bArr.clone();
            String str = null;
            int i = -1;
            int i2 = 0;
            while (true) {
                long[] jArr = this.f41387e;
                if (i2 >= jArr.length) {
                    break;
                }
                long j = jArr[i2];
                long j2 = this.f41383a;
                if (j != 0) {
                    CoherenceBridge.vmDrop(j2, j);
                    this.f41387e[i2] = 0;
                }
                long vmCreate = CoherenceBridge.vmCreate(j2, this.f41386d);
                if (vmCreate == 0 && str == null) {
                    str = CoherenceBridge.vmLastError(j2);
                    i = i2;
                }
                this.f41387e[i2] = vmCreate;
                i2++;
            }
            if (str == null) {
                reentrantReadWriteLock.writeLock().unlock();
                return;
            }
            throw new CoherenceException("create_vm failed on slot " + i + ": " + str);
        } catch (Throwable th) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th;
        }
    }
}
