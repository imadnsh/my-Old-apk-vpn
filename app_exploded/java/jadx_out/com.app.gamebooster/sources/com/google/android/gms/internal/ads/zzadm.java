package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzadm {
    public static void zza(ByteBuffer byteBuffer) {
        zzc(byteBuffer, true);
    }

    public static void zzb(ByteBuffer byteBuffer) {
        zzc(byteBuffer, false);
    }

    private static void zzc(ByteBuffer byteBuffer, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        if (limit - position >= 4) {
            while (position < limit) {
                int zzd = zzd(byteBuffer, position, limit);
                if (zzd == limit || (i = zzd + 3) >= limit || (i2 = (byteBuffer.get(i) & 126) >> 1) <= 31) {
                    return;
                }
                if (i2 == 39) {
                    int i5 = zzd + 5;
                    i = zzd(byteBuffer, i5, limit);
                    int i6 = 0;
                    while (true) {
                        if (i5 < i) {
                            int i7 = 0;
                            while (true) {
                                if (i5 >= i) {
                                    i3 = i6;
                                    i4 = -1;
                                    break;
                                }
                                int i8 = i5 + 1;
                                int i9 = byteBuffer.get(i5) & 255;
                                if (i9 == 3) {
                                    if (i6 >= 2) {
                                        i6 = 0;
                                        i5 = i8;
                                    } else {
                                        i9 = 3;
                                    }
                                }
                                i6 = i9 == 0 ? i6 + 1 : 0;
                                i7 += i9;
                                if (i9 != 255) {
                                    if (i7 == 4) {
                                        i3 = i6;
                                        i4 = i5;
                                    } else {
                                        i3 = i6;
                                        i4 = -1;
                                    }
                                    i5 = i8;
                                } else {
                                    i5 = i8;
                                }
                            }
                            if (i5 < i) {
                                int i10 = 0;
                                while (true) {
                                    if (i5 >= i) {
                                        break;
                                    }
                                    int i11 = i5 + 1;
                                    int i12 = byteBuffer.get(i5) & 255;
                                    if (i12 == 3) {
                                        if (i3 >= 2) {
                                            i3 = 0;
                                            i5 = i11;
                                        } else {
                                            i12 = 3;
                                        }
                                    }
                                    i3 = i12 == 0 ? i3 + 1 : 0;
                                    i10 += i12;
                                    if (i12 != 255) {
                                        i5 = i11;
                                        break;
                                    }
                                    i5 = i11;
                                }
                                if (i4 != -1 && (!z || !zzdr.zzi(byteBuffer, i5, Math.min(i5 + i10, i)))) {
                                    byteBuffer.put(i4, (byte) -2);
                                }
                                i6 = i3;
                                int i13 = 0;
                                while (i13 < i10 && i5 < i) {
                                    int i14 = i5 + 1;
                                    int i15 = byteBuffer.get(i5) & 255;
                                    if (i15 == 3) {
                                        if (i6 >= 2) {
                                            i13--;
                                        }
                                    } else if (i15 == 0) {
                                        i6++;
                                        i13++;
                                        i5 = i14;
                                    }
                                    i6 = 0;
                                    i13++;
                                    i5 = i14;
                                }
                            } else if (i4 != -1) {
                                byteBuffer.put(i4, (byte) -2);
                            }
                        }
                    }
                }
                position = i;
            }
        }
    }

    private static int zzd(ByteBuffer byteBuffer, int i, int i2) {
        int i3 = 0;
        while (i < i2) {
            int i4 = byteBuffer.get(i) & 255;
            if (i3 >= 2 && i4 == 1) {
                return i - 2;
            }
            i3 = i4 == 0 ? i3 + 1 : 0;
            i++;
        }
        return i2;
    }
}
