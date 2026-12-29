package p000;

import android.os.Build;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyDisplayInfo;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;

/* renamed from: Sj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9645Sj1 extends PhoneStateListener {

    /* renamed from: a */
    public final /* synthetic */ int f14094a;

    /* renamed from: b */
    public final /* synthetic */ Object f14095b;

    public /* synthetic */ C9645Sj1(Object obj, int i) {
        this.f14094a = i;
        this.f14095b = obj;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i, String str) {
        switch (this.f14094a) {
            case 0:
                super.onCallStateChanged(i, str);
                PState pState = (PState) this.f14095b;
                pState.callStateChangedTimestamp = System.currentTimeMillis();
                try {
                    pState.lCallState = i;
                    break;
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    return;
                }
            default:
                super.onCallStateChanged(i, str);
                break;
        }
    }

    @Override // android.telephony.PhoneStateListener
    public void onDataConnectionStateChanged(int i) {
        switch (this.f14094a) {
            case 0:
                super.onDataConnectionStateChanged(i);
                PState pState = (PState) this.f14095b;
                pState.dataConnectionStateChangedTimestamp = System.currentTimeMillis();
                try {
                    pState.lDataConnection = i;
                    break;
                } catch (Exception e) {
                    EDebug.m27040l(e);
                    return;
                }
            default:
                super.onDataConnectionStateChanged(i);
                break;
        }
    }

    @Override // android.telephony.PhoneStateListener
    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        boolean z;
        int overrideNetworkType;
        switch (this.f14094a) {
            case 1:
                RunnableC12821qw2 runnableC12821qw2 = (RunnableC12821qw2) this.f14095b;
                try {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            Integer[] numArr = runnableC12821qw2.f55861c;
                            overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                            numArr[0] = Integer.valueOf(overrideNetworkType);
                        }
                        runnableC12821qw2.f55860b.listen(this, 0);
                        z = Looper.getMainLooper().getThread() == Thread.currentThread();
                        if (Looper.myLooper() == null || z) {
                            return;
                        }
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                        z = Looper.getMainLooper().getThread() == Thread.currentThread();
                        if (Looper.myLooper() == null || z) {
                            return;
                        }
                    }
                    Looper.myLooper().quit();
                    return;
                } catch (Throwable th) {
                    z = Looper.getMainLooper().getThread() == Thread.currentThread();
                    if (Looper.myLooper() != null && !z) {
                        Looper.myLooper().quit();
                    }
                    throw th;
                }
            default:
                super.onDisplayInfoChanged(telephonyDisplayInfo);
                return;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:44|(2:45|46)|(10:55|56|(1:92)(1:60)|61|62|63|(4:65|66|(2:75|76)|71)|89|(1:81)(1:(1:85)(1:(1:87)(1:88)))|82)|93|56|(1:58)|92|61|62|63|(0)|89|(0)(0)|82) */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x015e, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0161 A[Catch: Exception -> 0x0191, TRY_ENTER, TryCatch #5 {Exception -> 0x0191, blocks: (B:46:0x00e5, B:48:0x00f5, B:50:0x00fd, B:52:0x0105, B:56:0x0111, B:58:0x0119, B:81:0x0161, B:85:0x016f, B:87:0x017d, B:88:0x018a), top: B:45:0x00e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    @Override // android.telephony.PhoneStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onServiceStateChanged(android.telephony.ServiceState r15) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9645Sj1.onServiceStateChanged(android.telephony.ServiceState):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x018c A[Catch: Exception -> 0x00fe, TryCatch #0 {Exception -> 0x00fe, blocks: (B:36:0x00ab, B:38:0x00c2, B:39:0x00d0, B:41:0x00d6, B:178:0x00e5, B:180:0x00f3, B:181:0x0101, B:183:0x010b, B:184:0x0115, B:186:0x011f, B:187:0x013e, B:189:0x0148, B:190:0x0152, B:192:0x015c, B:193:0x0166, B:195:0x0170, B:196:0x017a, B:201:0x0184, B:203:0x018c, B:207:0x012a, B:209:0x0134, B:45:0x0199, B:144:0x019f, B:146:0x01bf, B:147:0x01f4, B:149:0x01fe, B:150:0x0208, B:152:0x0214, B:153:0x022a, B:155:0x0234, B:156:0x023e, B:158:0x0248, B:159:0x0252, B:161:0x025c, B:162:0x0266, B:164:0x0270, B:167:0x01ca, B:170:0x01d5, B:172:0x01df, B:175:0x01ea, B:49:0x027d, B:128:0x0283, B:130:0x028b, B:131:0x0295, B:133:0x02a9, B:136:0x02b4, B:138:0x02be, B:141:0x02c9, B:53:0x02d6, B:103:0x02dc, B:105:0x02e8, B:106:0x031c, B:108:0x0326, B:109:0x0345, B:111:0x034f, B:112:0x0359, B:114:0x0363, B:117:0x0331, B:119:0x033b, B:120:0x02f3, B:122:0x02fd, B:123:0x0308, B:125:0x0312, B:57:0x0370, B:90:0x0378, B:92:0x0386, B:93:0x03a5, B:95:0x03af, B:98:0x0391, B:100:0x039b, B:61:0x03bc, B:66:0x03c2, B:68:0x03e2, B:69:0x040c, B:71:0x0416, B:72:0x0420, B:74:0x042a, B:75:0x0434, B:77:0x043e, B:81:0x03ed, B:83:0x03f7, B:86:0x0402, B:213:0x044b, B:216:0x0457, B:218:0x0463, B:221:0x048b, B:224:0x04a1, B:227:0x04b7, B:230:0x04cc, B:232:0x04c8, B:233:0x04b3, B:234:0x049d, B:235:0x0487, B:236:0x04d0, B:238:0x04dc, B:240:0x04f0, B:243:0x04fc, B:263:0x058e, B:246:0x0508, B:248:0x0528, B:249:0x0531, B:251:0x054d, B:252:0x0553, B:254:0x056b, B:255:0x0571, B:257:0x0587), top: B:35:0x00ab, inners: #3 }] */
    @Override // android.telephony.PhoneStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSignalStrengthsChanged(android.telephony.SignalStrength r12) {
        /*
            Method dump skipped, instructions count: 1444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9645Sj1.onSignalStrengthsChanged(android.telephony.SignalStrength):void");
    }

    @Override // android.telephony.PhoneStateListener
    public void onDataConnectionStateChanged(int i, int i2) {
        boolean z;
        switch (this.f14094a) {
            case 2:
                RunnableC12821qw2 runnableC12821qw2 = (RunnableC12821qw2) this.f14095b;
                super.onDataConnectionStateChanged(i, i2);
                try {
                    try {
                        runnableC12821qw2.f55861c[0] = Integer.valueOf(i2);
                        runnableC12821qw2.f55860b.listen(this, 0);
                        z = Looper.getMainLooper().getThread() == Thread.currentThread();
                        if (Looper.myLooper() == null || z) {
                            return;
                        }
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                        z = Looper.getMainLooper().getThread() == Thread.currentThread();
                        if (Looper.myLooper() == null || z) {
                            return;
                        }
                    }
                    Looper.myLooper().quit();
                    return;
                } catch (Throwable th) {
                    z = Looper.getMainLooper().getThread() == Thread.currentThread();
                    if (Looper.myLooper() != null && !z) {
                        Looper.myLooper().quit();
                    }
                    throw th;
                }
            default:
                super.onDataConnectionStateChanged(i, i2);
                return;
        }
    }
}
