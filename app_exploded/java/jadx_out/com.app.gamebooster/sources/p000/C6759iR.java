package p000;

import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: iR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6759iR extends AbstractC12508p10 {

    /* renamed from: e */
    public final /* synthetic */ int f47103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6759iR(AbstractC13372uJ1 abstractC13372uJ1) {
        super(abstractC13372uJ1, 1);
        this.f47103e = 7;
    }

    @Override // p000.AbstractC0392G
    /* renamed from: i */
    public final String mo2471i() {
        switch (this.f47103e) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            case 7:
                return "INSERT OR REPLACE INTO `BackupData` (`id`,`timestamp`,`type`,`data`) VALUES (nullif(?, 0),?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `MLSData` (`key`,`loc`) VALUES (?,?)";
        }
    }

    @Override // p000.AbstractC12508p10
    /* renamed from: p */
    public final void mo30290p(A32 a32, Object obj) {
        int i;
        int i2;
        byte[] byteArray;
        switch (this.f47103e) {
            case 0:
                C6563fR c6563fR = (C6563fR) obj;
                a32.mo30084J(1, c6563fR.f44971a);
                String str = c6563fR.f44972b;
                if (str == null) {
                    a32.mo30087a0(2);
                    return;
                } else {
                    a32.mo30084J(2, str);
                    return;
                }
            case 1:
                C9713Tq1 c9713Tq1 = (C9713Tq1) obj;
                a32.mo30084J(1, c9713Tq1.f15015a);
                a32.mo30085R(2, c9713Tq1.f15016b.longValue());
                return;
            case 2:
                String str2 = ((I42) obj).f6177a;
                if (str2 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str2);
                }
                a32.mo30085R(2, r13.f6178b);
                a32.mo30085R(3, r13.f6179c);
                return;
            case 3:
                C11022fv2 c11022fv2 = (C11022fv2) obj;
                String str3 = c11022fv2.f45308a;
                if (str3 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str3);
                }
                a32.mo30084J(2, c11022fv2.f45309b);
                return;
            case 4:
                C11348hv2 c11348hv2 = (C11348hv2) obj;
                String str4 = c11348hv2.f46707a;
                if (str4 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str4);
                }
                byte[] m34212e = C8093sJ.m34212e(c11348hv2.f46708b);
                if (m34212e == null) {
                    a32.mo30087a0(2);
                    return;
                } else {
                    a32.mo30086T(2, m34212e);
                    return;
                }
            case 5:
                C12655pv2 c12655pv2 = (C12655pv2) obj;
                String str5 = c12655pv2.f55187a;
                int i3 = 1;
                if (str5 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str5);
                }
                a32.mo30085R(2, Yo2.m8701h(c12655pv2.f55188b));
                String str6 = c12655pv2.f55189c;
                if (str6 == null) {
                    a32.mo30087a0(3);
                } else {
                    a32.mo30084J(3, str6);
                }
                String str7 = c12655pv2.f55190d;
                if (str7 == null) {
                    a32.mo30087a0(4);
                } else {
                    a32.mo30084J(4, str7);
                }
                byte[] m34212e2 = C8093sJ.m34212e(c12655pv2.f55191e);
                if (m34212e2 == null) {
                    a32.mo30087a0(5);
                } else {
                    a32.mo30086T(5, m34212e2);
                }
                byte[] m34212e3 = C8093sJ.m34212e(c12655pv2.f55192f);
                if (m34212e3 == null) {
                    a32.mo30087a0(6);
                } else {
                    a32.mo30086T(6, m34212e3);
                }
                a32.mo30085R(7, c12655pv2.f55193g);
                a32.mo30085R(8, c12655pv2.f55194h);
                a32.mo30085R(9, c12655pv2.f55195i);
                a32.mo30085R(10, c12655pv2.f55197k);
                int i4 = c12655pv2.f55198l;
                AbstractC8432xM.m35732r(i4, "backoffPolicy");
                int m4582A = AbstractC0804Lz.m4582A(i4);
                if (m4582A == 0) {
                    i = 0;
                } else {
                    if (m4582A != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 1;
                }
                a32.mo30085R(11, i);
                a32.mo30085R(12, c12655pv2.f55199m);
                a32.mo30085R(13, c12655pv2.f55200n);
                a32.mo30085R(14, c12655pv2.f55201o);
                a32.mo30085R(15, c12655pv2.f55202p);
                a32.mo30085R(16, c12655pv2.f55203q ? 1L : 0L);
                int i5 = c12655pv2.f55204r;
                AbstractC8432xM.m35732r(i5, "policy");
                int m4582A2 = AbstractC0804Lz.m4582A(i5);
                if (m4582A2 == 0) {
                    i3 = 0;
                } else if (m4582A2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                a32.mo30085R(17, i3);
                a32.mo30085R(18, c12655pv2.f55205s);
                a32.mo30085R(19, c12655pv2.f55206t);
                a32.mo30085R(20, c12655pv2.f55207u);
                a32.mo30085R(21, c12655pv2.f55208v);
                a32.mo30085R(22, c12655pv2.f55209w);
                C7876pE c7876pE = c12655pv2.f55196j;
                if (c7876pE == null) {
                    a32.mo30087a0(23);
                    a32.mo30087a0(24);
                    a32.mo30087a0(25);
                    a32.mo30087a0(26);
                    a32.mo30087a0(27);
                    a32.mo30087a0(28);
                    a32.mo30087a0(29);
                    a32.mo30087a0(30);
                    return;
                }
                int i6 = c7876pE.f54647a;
                AbstractC8432xM.m35732r(i6, "networkType");
                int m4582A3 = AbstractC0804Lz.m4582A(i6);
                if (m4582A3 != 0) {
                    i2 = 1;
                    if (m4582A3 != 1) {
                        i2 = 2;
                        if (m4582A3 != 2) {
                            i2 = 3;
                            if (m4582A3 != 3) {
                                i2 = 4;
                                if (m4582A3 != 4) {
                                    if (Build.VERSION.SDK_INT < 30 || i6 != 6) {
                                        throw new IllegalArgumentException("Could not convert " + GD0.m2543y(i6) + " to int");
                                    }
                                    i2 = 5;
                                }
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                a32.mo30085R(23, i2);
                a32.mo30085R(24, c7876pE.f54648b ? 1L : 0L);
                a32.mo30085R(25, c7876pE.f54649c ? 1L : 0L);
                a32.mo30085R(26, c7876pE.f54650d ? 1L : 0L);
                a32.mo30085R(27, c7876pE.f54651e ? 1L : 0L);
                a32.mo30085R(28, c7876pE.f54652f);
                a32.mo30085R(29, c7876pE.f54653g);
                Set<C7792oE> set = c7876pE.f54654h;
                AbstractC10379bz0.m10865q(set, "triggers");
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (C7792oE c7792oE : set) {
                                objectOutputStream.writeUTF(c7792oE.f53871a.toString());
                                objectOutputStream.writeBoolean(c7792oE.f53872b);
                            }
                            objectOutputStream.close();
                            byteArrayOutputStream.close();
                            byteArray = byteArrayOutputStream.toByteArray();
                            AbstractC10379bz0.m10864p(byteArray, "outputStream.toByteArray()");
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC8978Ga2.m2713q(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                }
                a32.mo30086T(30, byteArray);
                return;
            case 6:
                C13307tv2 c13307tv2 = (C13307tv2) obj;
                String str8 = c13307tv2.f58079a;
                if (str8 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str8);
                }
                String str9 = c13307tv2.f58080b;
                if (str9 == null) {
                    a32.mo30087a0(2);
                    return;
                } else {
                    a32.mo30084J(2, str9);
                    return;
                }
            case 7:
                Gw2 gw2 = (Gw2) obj;
                a32.mo30085R(1, gw2.f5373a);
                a32.mo30085R(2, gw2.f5374b);
                String str10 = gw2.f5375c;
                if (str10 == null) {
                    a32.mo30087a0(3);
                } else {
                    a32.mo30084J(3, str10);
                }
                String str11 = gw2.f5376d;
                if (str11 == null) {
                    a32.mo30087a0(4);
                    return;
                } else {
                    a32.mo30084J(4, str11);
                    return;
                }
            default:
                Dy2 dy2 = (Dy2) obj;
                String str12 = dy2.f3044a;
                if (str12 == null) {
                    a32.mo30087a0(1);
                } else {
                    a32.mo30084J(1, str12);
                }
                String str13 = dy2.f3045b;
                if (str13 == null) {
                    a32.mo30087a0(2);
                    return;
                } else {
                    a32.mo30084J(2, str13);
                    return;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6759iR(AbstractC13372uJ1 abstractC13372uJ1, boolean z, int i) {
        super(abstractC13372uJ1);
        this.f47103e = i;
    }
}
