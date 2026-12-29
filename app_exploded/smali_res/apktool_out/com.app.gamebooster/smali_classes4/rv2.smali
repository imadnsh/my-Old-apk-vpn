.class public final Lrv2;
.super Lp10;
.source "SourceFile"


# instance fields
.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LuJ1;I)V
    .locals 0

    iput p2, p0, Lrv2;->e:I

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lp10;-><init>(LuJ1;I)V

    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lrv2;->e:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "DELETE FROM `MLSData` WHERE `key` = ?"

    return-object v0

    :pswitch_0
    const-string v0, "DELETE FROM `BackupData` WHERE `id` = ?"

    return-object v0

    :pswitch_1
    const-string v0, "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public p(LA32;Ljava/lang/Object;)V
    .locals 3

    check-cast p2, LGw2;

    const/4 v0, 0x1

    iget-wide v1, p2, LGw2;->a:J

    invoke-interface {p1, v0, v1, v2}, Ly32;->R(IJ)V

    return-void
.end method
