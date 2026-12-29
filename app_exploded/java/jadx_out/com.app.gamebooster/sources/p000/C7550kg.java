package p000;

import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.ironsource.C5266r2;
import com.speedchecker.android.sdk.Room.AppDatabase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* renamed from: kg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7550kg extends AbstractC1506Wi {

    /* renamed from: c */
    public final /* synthetic */ int f51054c = 1;

    /* renamed from: d */
    public final /* synthetic */ AbstractC13372uJ1 f51055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7550kg(AppDatabase_Impl appDatabase_Impl) {
        super(4, 3);
        this.f51055d = appDatabase_Impl;
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: f */
    public final void mo7986f(C10479ce0 c10479ce0) {
        switch (this.f51054c) {
            case 0:
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `BackupData` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `type` TEXT, `data` TEXT)");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `MLSData` (`key` TEXT NOT NULL, `loc` TEXT, PRIMARY KEY(`key`))");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c10479ce0.mo11082m("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4c2a18065399a83b24d31fcc5875bf51')");
                break;
            default:
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c10479ce0.mo11082m("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                c10479ce0.mo11082m("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                c10479ce0.mo11082m("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7d73d21f1bd82c9e5268b6dcf9fde2cb')");
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: g */
    public final void mo7987g(C10479ce0 c10479ce0) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        switch (this.f51054c) {
            case 0:
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `BackupData`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `MLSData`");
                AppDatabase_Impl appDatabase_Impl = (AppDatabase_Impl) this.f51055d;
                list = appDatabase_Impl.mCallbacks;
                if (list != null) {
                    list2 = appDatabase_Impl.mCallbacks;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        list3 = appDatabase_Impl.mCallbacks;
                        ((C0260Dx) list3.get(i)).getClass();
                    }
                    break;
                }
                break;
            default:
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `Dependency`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `WorkSpec`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `WorkTag`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `SystemIdInfo`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `WorkName`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `WorkProgress`");
                c10479ce0.mo11082m("DROP TABLE IF EXISTS `Preference`");
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f51055d;
                list4 = workDatabase_Impl.mCallbacks;
                if (list4 != null) {
                    list5 = workDatabase_Impl.mCallbacks;
                    int size2 = list5.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        list6 = workDatabase_Impl.mCallbacks;
                        ((C0260Dx) list6.get(i2)).getClass();
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: o */
    public final void mo7989o(C10479ce0 c10479ce0) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        switch (this.f51054c) {
            case 0:
                AppDatabase_Impl appDatabase_Impl = (AppDatabase_Impl) this.f51055d;
                list = appDatabase_Impl.mCallbacks;
                if (list != null) {
                    list2 = appDatabase_Impl.mCallbacks;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        list3 = appDatabase_Impl.mCallbacks;
                        ((C0260Dx) list3.get(i)).getClass();
                    }
                    break;
                }
                break;
            default:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f51055d;
                list4 = workDatabase_Impl.mCallbacks;
                if (list4 != null) {
                    list5 = workDatabase_Impl.mCallbacks;
                    int size2 = list5.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        list6 = workDatabase_Impl.mCallbacks;
                        ((C0260Dx) list6.get(i2)).getClass();
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: p */
    public final void mo7990p(C10479ce0 c10479ce0) {
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        List list6;
        switch (this.f51054c) {
            case 0:
                AppDatabase_Impl appDatabase_Impl = (AppDatabase_Impl) this.f51055d;
                appDatabase_Impl.mDatabase = c10479ce0;
                appDatabase_Impl.internalInitInvalidationTracker(c10479ce0);
                list = appDatabase_Impl.mCallbacks;
                if (list != null) {
                    list2 = appDatabase_Impl.mCallbacks;
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        list3 = appDatabase_Impl.mCallbacks;
                        ((C0260Dx) list3.get(i)).m1677a(c10479ce0);
                    }
                    break;
                }
                break;
            default:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f51055d;
                workDatabase_Impl.mDatabase = c10479ce0;
                c10479ce0.mo11082m("PRAGMA foreign_keys = ON");
                workDatabase_Impl.internalInitInvalidationTracker(c10479ce0);
                list4 = workDatabase_Impl.mCallbacks;
                if (list4 != null) {
                    list5 = workDatabase_Impl.mCallbacks;
                    int size2 = list5.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        list6 = workDatabase_Impl.mCallbacks;
                        ((C0260Dx) list6.get(i2)).m1677a(c10479ce0);
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: q */
    public final void mo7991q(C10479ce0 c10479ce0) {
        switch (this.f51054c) {
            case 0:
                AbstractC13263th0.m34723o(c10479ce0);
                break;
            default:
                AbstractC13263th0.m34723o(c10479ce0);
                break;
        }
    }

    @Override // p000.AbstractC1506Wi
    /* renamed from: r */
    public final C13535vJ1 mo7992r(C10479ce0 c10479ce0) {
        switch (this.f51054c) {
            case 0:
                HashMap hashMap = new HashMap(4);
                hashMap.put("id", new C10236b52(1, "id", "INTEGER", null, true, 1));
                hashMap.put("timestamp", new C10236b52(0, "timestamp", "INTEGER", null, true, 1));
                hashMap.put("type", new C10236b52(0, "type", "TEXT", null, false, 1));
                hashMap.put("data", new C10236b52(0, "data", "TEXT", null, false, 1));
                C10889f52 c10889f52 = new C10889f52("BackupData", hashMap, new HashSet(0), new HashSet(0));
                C10889f52 m29304a = C10889f52.m29304a(c10479ce0, "BackupData");
                if (!c10889f52.equals(m29304a)) {
                    break;
                } else {
                    HashMap hashMap2 = new HashMap(2);
                    hashMap2.put("key", new C10236b52(1, "key", "TEXT", null, true, 1));
                    hashMap2.put("loc", new C10236b52(0, "loc", "TEXT", null, false, 1));
                    C10889f52 c10889f522 = new C10889f52("MLSData", hashMap2, new HashSet(0), new HashSet(0));
                    C10889f52 m29304a2 = C10889f52.m29304a(c10479ce0, "MLSData");
                    if (!c10889f522.equals(m29304a2)) {
                        break;
                    } else {
                        break;
                    }
                }
            default:
                HashMap hashMap3 = new HashMap(2);
                hashMap3.put("work_spec_id", new C10236b52(1, "work_spec_id", "TEXT", null, true, 1));
                hashMap3.put("prerequisite_id", new C10236b52(2, "prerequisite_id", "TEXT", null, true, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                hashSet.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new C10726e52("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                hashSet2.add(new C10726e52("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
                C10889f52 c10889f523 = new C10889f52("Dependency", hashMap3, hashSet, hashSet2);
                C10889f52 m29304a3 = C10889f52.m29304a(c10479ce0, "Dependency");
                if (!c10889f523.equals(m29304a3)) {
                    break;
                } else {
                    HashMap hashMap4 = new HashMap(30);
                    hashMap4.put("id", new C10236b52(1, "id", "TEXT", null, true, 1));
                    hashMap4.put("state", new C10236b52(0, "state", "INTEGER", null, true, 1));
                    hashMap4.put("worker_class_name", new C10236b52(0, "worker_class_name", "TEXT", null, true, 1));
                    hashMap4.put("input_merger_class_name", new C10236b52(0, "input_merger_class_name", "TEXT", null, true, 1));
                    hashMap4.put("input", new C10236b52(0, "input", "BLOB", null, true, 1));
                    hashMap4.put("output", new C10236b52(0, "output", "BLOB", null, true, 1));
                    hashMap4.put("initial_delay", new C10236b52(0, "initial_delay", "INTEGER", null, true, 1));
                    hashMap4.put("interval_duration", new C10236b52(0, "interval_duration", "INTEGER", null, true, 1));
                    hashMap4.put("flex_duration", new C10236b52(0, "flex_duration", "INTEGER", null, true, 1));
                    hashMap4.put("run_attempt_count", new C10236b52(0, "run_attempt_count", "INTEGER", null, true, 1));
                    hashMap4.put("backoff_policy", new C10236b52(0, "backoff_policy", "INTEGER", null, true, 1));
                    hashMap4.put("backoff_delay_duration", new C10236b52(0, "backoff_delay_duration", "INTEGER", null, true, 1));
                    hashMap4.put("last_enqueue_time", new C10236b52(0, "last_enqueue_time", "INTEGER", C5266r2.f37148f, true, 1));
                    hashMap4.put("minimum_retention_duration", new C10236b52(0, "minimum_retention_duration", "INTEGER", null, true, 1));
                    hashMap4.put("schedule_requested_at", new C10236b52(0, "schedule_requested_at", "INTEGER", null, true, 1));
                    hashMap4.put("run_in_foreground", new C10236b52(0, "run_in_foreground", "INTEGER", null, true, 1));
                    hashMap4.put("out_of_quota_policy", new C10236b52(0, "out_of_quota_policy", "INTEGER", null, true, 1));
                    hashMap4.put("period_count", new C10236b52(0, "period_count", "INTEGER", "0", true, 1));
                    hashMap4.put("generation", new C10236b52(0, "generation", "INTEGER", "0", true, 1));
                    hashMap4.put("next_schedule_time_override", new C10236b52(0, "next_schedule_time_override", "INTEGER", "9223372036854775807", true, 1));
                    hashMap4.put("next_schedule_time_override_generation", new C10236b52(0, "next_schedule_time_override_generation", "INTEGER", "0", true, 1));
                    hashMap4.put("stop_reason", new C10236b52(0, "stop_reason", "INTEGER", "-256", true, 1));
                    hashMap4.put("required_network_type", new C10236b52(0, "required_network_type", "INTEGER", null, true, 1));
                    hashMap4.put("requires_charging", new C10236b52(0, "requires_charging", "INTEGER", null, true, 1));
                    hashMap4.put("requires_device_idle", new C10236b52(0, "requires_device_idle", "INTEGER", null, true, 1));
                    hashMap4.put("requires_battery_not_low", new C10236b52(0, "requires_battery_not_low", "INTEGER", null, true, 1));
                    hashMap4.put("requires_storage_not_low", new C10236b52(0, "requires_storage_not_low", "INTEGER", null, true, 1));
                    hashMap4.put("trigger_content_update_delay", new C10236b52(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
                    hashMap4.put("trigger_max_content_delay", new C10236b52(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
                    hashMap4.put("content_uri_triggers", new C10236b52(0, "content_uri_triggers", "BLOB", null, true, 1));
                    HashSet hashSet3 = new HashSet(0);
                    HashSet hashSet4 = new HashSet(2);
                    hashSet4.add(new C10726e52("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
                    hashSet4.add(new C10726e52("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
                    C10889f52 c10889f524 = new C10889f52("WorkSpec", hashMap4, hashSet3, hashSet4);
                    C10889f52 m29304a4 = C10889f52.m29304a(c10479ce0, "WorkSpec");
                    if (!c10889f524.equals(m29304a4)) {
                        break;
                    } else {
                        HashMap hashMap5 = new HashMap(2);
                        hashMap5.put("tag", new C10236b52(1, "tag", "TEXT", null, true, 1));
                        hashMap5.put("work_spec_id", new C10236b52(2, "work_spec_id", "TEXT", null, true, 1));
                        HashSet hashSet5 = new HashSet(1);
                        hashSet5.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                        HashSet hashSet6 = new HashSet(1);
                        hashSet6.add(new C10726e52("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                        C10889f52 c10889f525 = new C10889f52("WorkTag", hashMap5, hashSet5, hashSet6);
                        C10889f52 m29304a5 = C10889f52.m29304a(c10479ce0, "WorkTag");
                        if (!c10889f525.equals(m29304a5)) {
                            break;
                        } else {
                            HashMap hashMap6 = new HashMap(3);
                            hashMap6.put("work_spec_id", new C10236b52(1, "work_spec_id", "TEXT", null, true, 1));
                            hashMap6.put("generation", new C10236b52(2, "generation", "INTEGER", "0", true, 1));
                            hashMap6.put("system_id", new C10236b52(0, "system_id", "INTEGER", null, true, 1));
                            HashSet hashSet7 = new HashSet(1);
                            hashSet7.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                            C10889f52 c10889f526 = new C10889f52("SystemIdInfo", hashMap6, hashSet7, new HashSet(0));
                            C10889f52 m29304a6 = C10889f52.m29304a(c10479ce0, "SystemIdInfo");
                            if (!c10889f526.equals(m29304a6)) {
                                break;
                            } else {
                                HashMap hashMap7 = new HashMap(2);
                                hashMap7.put("name", new C10236b52(1, "name", "TEXT", null, true, 1));
                                hashMap7.put("work_spec_id", new C10236b52(2, "work_spec_id", "TEXT", null, true, 1));
                                HashSet hashSet8 = new HashSet(1);
                                hashSet8.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                                HashSet hashSet9 = new HashSet(1);
                                hashSet9.add(new C10726e52("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
                                C10889f52 c10889f527 = new C10889f52("WorkName", hashMap7, hashSet8, hashSet9);
                                C10889f52 m29304a7 = C10889f52.m29304a(c10479ce0, "WorkName");
                                if (!c10889f527.equals(m29304a7)) {
                                    break;
                                } else {
                                    HashMap hashMap8 = new HashMap(2);
                                    hashMap8.put("work_spec_id", new C10236b52(1, "work_spec_id", "TEXT", null, true, 1));
                                    hashMap8.put(ReactProgressBarViewManager.PROP_PROGRESS, new C10236b52(0, ReactProgressBarViewManager.PROP_PROGRESS, "BLOB", null, true, 1));
                                    HashSet hashSet10 = new HashSet(1);
                                    hashSet10.add(new C10399c52("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
                                    C10889f52 c10889f528 = new C10889f52("WorkProgress", hashMap8, hashSet10, new HashSet(0));
                                    C10889f52 m29304a8 = C10889f52.m29304a(c10479ce0, "WorkProgress");
                                    if (!c10889f528.equals(m29304a8)) {
                                        break;
                                    } else {
                                        HashMap hashMap9 = new HashMap(2);
                                        hashMap9.put("key", new C10236b52(1, "key", "TEXT", null, true, 1));
                                        hashMap9.put("long_value", new C10236b52(0, "long_value", "INTEGER", null, false, 1));
                                        C10889f52 c10889f529 = new C10889f52("Preference", hashMap9, new HashSet(0), new HashSet(0));
                                        C10889f52 m29304a9 = C10889f52.m29304a(c10479ce0, "Preference");
                                        if (!c10889f529.equals(m29304a9)) {
                                            break;
                                        } else {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
        }
        return new C13535vJ1(true, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7550kg(WorkDatabase_Impl workDatabase_Impl) {
        super(20, 3);
        this.f51055d = workDatabase_Impl;
    }
}
