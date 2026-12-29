package p000;

/* renamed from: rv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12981rv2 extends AbstractC12508p10 {

    /* renamed from: e */
    public final /* synthetic */ int f56557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12981rv2(AbstractC13372uJ1 abstractC13372uJ1, int i) {
        super(abstractC13372uJ1, 0);
        this.f56557e = i;
    }

    @Override // p000.AbstractC0392G
    /* renamed from: i */
    public final String mo2471i() {
        switch (this.f56557e) {
            case 0:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            case 1:
                return "DELETE FROM `BackupData` WHERE `id` = ?";
            default:
                return "DELETE FROM `MLSData` WHERE `key` = ?";
        }
    }

    @Override // p000.AbstractC12508p10
    /* renamed from: p */
    public void mo30290p(A32 a32, Object obj) {
        a32.mo30085R(1, ((Gw2) obj).f5373a);
    }
}
