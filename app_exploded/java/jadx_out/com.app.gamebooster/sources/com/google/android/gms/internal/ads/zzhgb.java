package com.google.android.gms.internal.ads;

import com.adjust.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhgb implements zzhgp {
    private static final Charset zza = Charset.forName(Constants.ENCODING);
    private final InputStream zzb;

    private zzhgb(InputStream inputStream) {
        this.zzb = inputStream;
    }

    public static zzhgb zza(String str) {
        return new zzhgb(new ByteArrayInputStream(str.getBytes(zza)));
    }

    private static int zzc(zziee zzieeVar) throws IOException {
        if (!(zzieeVar instanceof zziei)) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!zzieeVar.zzg().zzc()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long zzc = zzhoi.zzc(zzieeVar.zzg().zzh());
            if (zzc > 4294967295L || zzc < -2147483648L) {
                throw new IOException("invalid key id");
            }
            return (int) zzc;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.zzhgp
    public final zzhvp zzb() throws IOException {
        char c;
        int i;
        char c2;
        int i2;
        char c3;
        int i3;
        String str = "status";
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.zzb;
                int i4 = zzhhk.zza;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                    inputStream = inputStream2;
                }
                zzieg zze = zzhoi.zzb(new String(byteArrayOutputStream.toByteArray(), zza)).zze();
                if (!zze.zzc("key")) {
                    throw new zzieh("invalid keyset: no key");
                }
                zziee zzh = zze.zzh("key");
                if (!(zzh instanceof zzied)) {
                    throw new zzieh("invalid keyset: key must be an array");
                }
                zzied zzf = zzh.zzf();
                if (zzf.zzb() == 0) {
                    throw new zzieh("invalid keyset: key is empty");
                }
                zzhvm zzg = zzhvp.zzg();
                if (zze.zzc("primaryKeyId")) {
                    zzg.zza(zzc(zze.zzh("primaryKeyId")));
                }
                int i5 = 0;
                while (i5 < zzf.zzb()) {
                    zzieg zze2 = zzf.zzc(i5).zze();
                    if (!zze2.zzc(str2) || !zze2.zzc(str) || !zze2.zzc("keyId") || !zze2.zzc("outputPrefixType")) {
                        throw new zzieh("invalid key");
                    }
                    zziee zzh2 = zze2.zzh(str2);
                    if (!(zzh2 instanceof zzieg)) {
                        throw new zzieh("invalid key: keyData must be an object");
                    }
                    zzhvn zzc = zzhvo.zzc();
                    String zzd = zze2.zzh(str).zzd();
                    String str3 = str;
                    int hashCode = zzd.hashCode();
                    String str4 = str2;
                    int i6 = i5;
                    if (hashCode == -891611359) {
                        if (zzd.equals("ENABLED")) {
                            c = 0;
                        }
                        c = 65535;
                    } else if (hashCode != 478389753) {
                        if (hashCode == 1053567612 && zzd.equals("DISABLED")) {
                            c = 1;
                        }
                        c = 65535;
                    } else {
                        if (zzd.equals("DESTROYED")) {
                            c = 2;
                        }
                        c = 65535;
                    }
                    if (c == 0) {
                        i = 3;
                    } else if (c == 1) {
                        i = 4;
                    } else {
                        if (c != 2) {
                            throw new zzieh("unknown status: ".concat(zzd));
                        }
                        i = 5;
                    }
                    zzc.zzd(i);
                    zzc.zzc(zzc(zze2.zzh("keyId")));
                    String zzd2 = zze2.zzh("outputPrefixType").zzd();
                    switch (zzd2.hashCode()) {
                        case -2053249079:
                            if (zzd2.equals("LEGACY")) {
                                c2 = 2;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 80904:
                            if (zzd2.equals("RAW")) {
                                c2 = 1;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 2575090:
                            if (zzd2.equals("TINK")) {
                                c2 = 0;
                                break;
                            }
                            c2 = 65535;
                            break;
                        case 1761684556:
                            if (zzd2.equals("CRUNCHY")) {
                                c2 = 3;
                                break;
                            }
                            c2 = 65535;
                            break;
                        default:
                            c2 = 65535;
                            break;
                    }
                    if (c2 == 0) {
                        i2 = 3;
                    } else if (c2 == 1) {
                        i2 = 5;
                    } else if (c2 == 2) {
                        i2 = 4;
                    } else {
                        if (c2 != 3) {
                            throw new zzieh("unknown output prefix type: ".concat(zzd2));
                        }
                        i2 = 6;
                    }
                    zzc.zze(i2);
                    zzieg zze3 = zzh2.zze();
                    if (!zze3.zzc("typeUrl") || !zze3.zzc("value") || !zze3.zzc("keyMaterialType")) {
                        throw new zzieh("invalid keyData");
                    }
                    byte[] zza2 = zzici.zza(zze3.zzh("value").zzd(), 2);
                    zzhvf zzc2 = zzhvg.zzc();
                    zzc2.zza(zze3.zzh("typeUrl").zzd());
                    zzifx zzifxVar = zzifx.zza;
                    zzc2.zzb(zzifx.zzt(zza2, 0, zza2.length));
                    String zzd3 = zze3.zzh("keyMaterialType").zzd();
                    switch (zzd3.hashCode()) {
                        case -1881281466:
                            if (zzd3.equals("REMOTE")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1609477353:
                            if (zzd3.equals("SYMMETRIC")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 249237018:
                            if (zzd3.equals("ASYMMETRIC_PRIVATE")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1534613202:
                            if (zzd3.equals("ASYMMETRIC_PUBLIC")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    if (c3 == 0) {
                        i3 = 3;
                    } else if (c3 == 1) {
                        i3 = 4;
                    } else if (c3 == 2) {
                        i3 = 5;
                    } else {
                        if (c3 != 3) {
                            throw new zzieh("unknown key material type: ".concat(zzd3));
                        }
                        i3 = 6;
                    }
                    zzc2.zzc(i3);
                    zzc.zza((zzhvg) zzc2.zzbu());
                    zzg.zzb((zzhvo) zzc.zzbu());
                    i5 = i6 + 1;
                    str = str3;
                    str2 = str4;
                }
                zzhvp zzhvpVar = (zzhvp) zzg.zzbu();
                this.zzb.close();
                return zzhvpVar;
            } catch (Throwable th) {
                this.zzb.close();
                throw th;
            }
        } catch (zzieh e) {
            e = e;
            throw new IOException(e);
        } catch (IllegalStateException e2) {
            e = e2;
            throw new IOException(e);
        } catch (UnsupportedOperationException e3) {
            e = e3;
            throw new IOException(e);
        }
    }
}
