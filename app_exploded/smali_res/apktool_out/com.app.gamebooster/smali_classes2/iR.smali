.class public final LiR;
.super Lp10;
.source "SourceFile"


# instance fields
.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(LuJ1;)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    iput v0, p0, LiR;->e:I

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Lp10;-><init>(LuJ1;I)V

    return-void
.end method

.method public synthetic constructor <init>(LuJ1;ZI)V
    .locals 0

    .line 2
    iput p3, p0, LiR;->e:I

    invoke-direct {p0, p1}, LG;-><init>(LuJ1;)V

    return-void
.end method


# virtual methods
.method public final i()Ljava/lang/String;
    .locals 1

    iget v0, p0, LiR;->e:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "INSERT OR REPLACE INTO `MLSData` (`key`,`loc`) VALUES (?,?)"

    return-object v0

    :pswitch_0
    const-string v0, "INSERT OR REPLACE INTO `BackupData` (`id`,`timestamp`,`type`,`data`) VALUES (nullif(?, 0),?,?,?)"

    return-object v0

    :pswitch_1
    const-string v0, "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)"

    return-object v0

    :pswitch_2
    const-string v0, "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

    return-object v0

    :pswitch_3
    const-string v0, "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"

    return-object v0

    :pswitch_4
    const-string v0, "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)"

    return-object v0

    :pswitch_5
    const-string v0, "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)"

    return-object v0

    :pswitch_6
    const-string v0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

    return-object v0

    :pswitch_7
    const-string v0, "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)"

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final p(LA32;Ljava/lang/Object;)V
    .locals 11

    iget v0, p0, LiR;->e:I

    packed-switch v0, :pswitch_data_0

    check-cast p2, LDy2;

    iget-object v0, p2, LDy2;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_0
    iget-object p2, p2, LDy2;->b:Ljava/lang/String;

    const/4 v0, 0x2

    if-nez p2, :cond_1

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    return-void

    :pswitch_0
    check-cast p2, LGw2;

    const/4 v0, 0x1

    iget-wide v1, p2, LGw2;->a:J

    invoke-interface {p1, v0, v1, v2}, Ly32;->R(IJ)V

    const/4 v0, 0x2

    iget-wide v1, p2, LGw2;->b:J

    invoke-interface {p1, v0, v1, v2}, Ly32;->R(IJ)V

    iget-object v0, p2, LGw2;->c:Ljava/lang/String;

    const/4 v1, 0x3

    if-nez v0, :cond_2

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_2

    :cond_2
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_2
    iget-object p2, p2, LGw2;->d:Ljava/lang/String;

    const/4 v0, 0x4

    if-nez p2, :cond_3

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    goto :goto_3

    :cond_3
    invoke-interface {p1, v0, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_3
    return-void

    :pswitch_1
    check-cast p2, Ltv2;

    iget-object v0, p2, Ltv2;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_4

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_4

    :cond_4
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_4
    iget-object p2, p2, Ltv2;->b:Ljava/lang/String;

    const/4 v0, 0x2

    if-nez p2, :cond_5

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    goto :goto_5

    :cond_5
    invoke-interface {p1, v0, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_5
    return-void

    :pswitch_2
    check-cast p2, Lpv2;

    iget-object v0, p2, Lpv2;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_6

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_6

    :cond_6
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_6
    iget-object v0, p2, Lpv2;->b:LVu2;

    invoke-static {v0}, LYo2;->h(LVu2;)I

    move-result v0

    const/4 v2, 0x2

    int-to-long v3, v0

    invoke-interface {p1, v2, v3, v4}, Ly32;->R(IJ)V

    iget-object v0, p2, Lpv2;->c:Ljava/lang/String;

    const/4 v2, 0x3

    if-nez v0, :cond_7

    invoke-interface {p1, v2}, Ly32;->a0(I)V

    goto :goto_7

    :cond_7
    invoke-interface {p1, v2, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_7
    iget-object v0, p2, Lpv2;->d:Ljava/lang/String;

    const/4 v2, 0x4

    if-nez v0, :cond_8

    invoke-interface {p1, v2}, Ly32;->a0(I)V

    goto :goto_8

    :cond_8
    invoke-interface {p1, v2, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_8
    iget-object v0, p2, Lpv2;->e:LsJ;

    invoke-static {v0}, LsJ;->e(LsJ;)[B

    move-result-object v0

    const/4 v2, 0x5

    if-nez v0, :cond_9

    invoke-interface {p1, v2}, Ly32;->a0(I)V

    goto :goto_9

    :cond_9
    invoke-interface {p1, v2, v0}, Ly32;->T(I[B)V

    :goto_9
    iget-object v0, p2, Lpv2;->f:LsJ;

    invoke-static {v0}, LsJ;->e(LsJ;)[B

    move-result-object v0

    const/4 v2, 0x6

    if-nez v0, :cond_a

    invoke-interface {p1, v2}, Ly32;->a0(I)V

    goto :goto_a

    :cond_a
    invoke-interface {p1, v2, v0}, Ly32;->T(I[B)V

    :goto_a
    const/4 v0, 0x7

    iget-wide v2, p2, Lpv2;->g:J

    invoke-interface {p1, v0, v2, v3}, Ly32;->R(IJ)V

    const/16 v0, 0x8

    iget-wide v2, p2, Lpv2;->h:J

    invoke-interface {p1, v0, v2, v3}, Ly32;->R(IJ)V

    const/16 v0, 0x9

    iget-wide v2, p2, Lpv2;->i:J

    invoke-interface {p1, v0, v2, v3}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->k:I

    int-to-long v2, v0

    const/16 v0, 0xa

    invoke-interface {p1, v0, v2, v3}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->l:I

    const-string v2, "backoffPolicy"

    invoke-static {v0, v2}, LxM;->r(ILjava/lang/String;)V

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_c

    if-ne v0, v1, :cond_b

    move v0, v1

    goto :goto_b

    :cond_b
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_c
    move v0, v2

    :goto_b
    const/16 v3, 0xb

    int-to-long v4, v0

    invoke-interface {p1, v3, v4, v5}, Ly32;->R(IJ)V

    const/16 v0, 0xc

    iget-wide v3, p2, Lpv2;->m:J

    invoke-interface {p1, v0, v3, v4}, Ly32;->R(IJ)V

    const/16 v0, 0xd

    iget-wide v3, p2, Lpv2;->n:J

    invoke-interface {p1, v0, v3, v4}, Ly32;->R(IJ)V

    const/16 v0, 0xe

    iget-wide v3, p2, Lpv2;->o:J

    invoke-interface {p1, v0, v3, v4}, Ly32;->R(IJ)V

    const/16 v0, 0xf

    iget-wide v3, p2, Lpv2;->p:J

    invoke-interface {p1, v0, v3, v4}, Ly32;->R(IJ)V

    iget-boolean v0, p2, Lpv2;->q:Z

    const/16 v3, 0x10

    int-to-long v4, v0

    invoke-interface {p1, v3, v4, v5}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->r:I

    const-string v3, "policy"

    invoke-static {v0, v3}, LxM;->r(ILjava/lang/String;)V

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    if-eqz v0, :cond_e

    if-ne v0, v1, :cond_d

    goto :goto_c

    :cond_d
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_e
    move v1, v2

    :goto_c
    const/16 v0, 0x11

    int-to-long v1, v1

    invoke-interface {p1, v0, v1, v2}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->s:I

    int-to-long v0, v0

    const/16 v2, 0x12

    invoke-interface {p1, v2, v0, v1}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->t:I

    int-to-long v0, v0

    const/16 v2, 0x13

    invoke-interface {p1, v2, v0, v1}, Ly32;->R(IJ)V

    const/16 v0, 0x14

    iget-wide v1, p2, Lpv2;->u:J

    invoke-interface {p1, v0, v1, v2}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->v:I

    int-to-long v0, v0

    const/16 v2, 0x15

    invoke-interface {p1, v2, v0, v1}, Ly32;->R(IJ)V

    iget v0, p2, Lpv2;->w:I

    int-to-long v0, v0

    const/16 v2, 0x16

    invoke-interface {p1, v2, v0, v1}, Ly32;->R(IJ)V

    iget-object p2, p2, Lpv2;->j:LpE;

    const/16 v0, 0x1e

    const/16 v1, 0x1d

    const/16 v2, 0x1c

    const/16 v3, 0x1b

    const/16 v4, 0x1a

    const/16 v5, 0x19

    const/16 v6, 0x18

    const/16 v7, 0x17

    if-eqz p2, :cond_14

    iget v8, p2, LpE;->a:I

    const-string v9, "networkType"

    invoke-static {v8, v9}, LxM;->r(ILjava/lang/String;)V

    invoke-static {v8}, LLz;->A(I)I

    move-result v9

    if-eqz v9, :cond_10

    const/4 v10, 0x1

    if-eq v9, v10, :cond_11

    const/4 v10, 0x2

    if-eq v9, v10, :cond_11

    const/4 v10, 0x3

    if-eq v9, v10, :cond_11

    const/4 v10, 0x4

    if-eq v9, v10, :cond_11

    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x1e

    if-lt v9, v10, :cond_f

    const/4 v9, 0x6

    if-ne v8, v9, :cond_f

    const/4 v10, 0x5

    goto :goto_d

    :cond_f
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "Could not convert "

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v8}, LGD0;->y(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " to int"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_10
    const/4 v10, 0x0

    :cond_11
    :goto_d
    int-to-long v8, v10

    invoke-interface {p1, v7, v8, v9}, Ly32;->R(IJ)V

    iget-boolean v7, p2, LpE;->b:Z

    int-to-long v7, v7

    invoke-interface {p1, v6, v7, v8}, Ly32;->R(IJ)V

    iget-boolean v6, p2, LpE;->c:Z

    int-to-long v6, v6

    invoke-interface {p1, v5, v6, v7}, Ly32;->R(IJ)V

    iget-boolean v5, p2, LpE;->d:Z

    int-to-long v5, v5

    invoke-interface {p1, v4, v5, v6}, Ly32;->R(IJ)V

    iget-boolean v4, p2, LpE;->e:Z

    int-to-long v4, v4

    invoke-interface {p1, v3, v4, v5}, Ly32;->R(IJ)V

    iget-wide v3, p2, LpE;->f:J

    invoke-interface {p1, v2, v3, v4}, Ly32;->R(IJ)V

    iget-wide v2, p2, LpE;->g:J

    invoke-interface {p1, v1, v2, v3}, Ly32;->R(IJ)V

    iget-object p2, p2, LpE;->h:Ljava/util/Set;

    const-string v1, "triggers"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_12

    const/4 p2, 0x0

    new-array p2, p2, [B

    goto :goto_f

    :cond_12
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_0
    new-instance v2, Ljava/io/ObjectOutputStream;

    invoke-direct {v2, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-interface {p2}, Ljava/util/Set;->size()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_e
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LoE;

    iget-object v4, v3, LoE;->a:Landroid/net/Uri;

    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/io/ObjectOutputStream;->writeUTF(Ljava/lang/String;)V

    iget-boolean v3, v3, LoE;->b:Z

    invoke-virtual {v2, v3}, Ljava/io/ObjectOutputStream;->writeBoolean(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_e

    :catchall_0
    move-exception p1

    goto :goto_10

    :cond_13
    :try_start_2
    invoke-interface {v2}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p2

    const-string v1, "outputStream.toByteArray()"

    invoke-static {p2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_f
    invoke-interface {p1, v0, p2}, Ly32;->T(I[B)V

    goto :goto_12

    :catchall_1
    move-exception p1

    goto :goto_11

    :goto_10
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception p2

    :try_start_4
    invoke-static {v2, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_11
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :catchall_3
    move-exception p2

    invoke-static {v1, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p2

    :cond_14
    invoke-interface {p1, v7}, Ly32;->a0(I)V

    invoke-interface {p1, v6}, Ly32;->a0(I)V

    invoke-interface {p1, v5}, Ly32;->a0(I)V

    invoke-interface {p1, v4}, Ly32;->a0(I)V

    invoke-interface {p1, v3}, Ly32;->a0(I)V

    invoke-interface {p1, v2}, Ly32;->a0(I)V

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    :goto_12
    return-void

    :pswitch_3
    check-cast p2, Lhv2;

    iget-object v0, p2, Lhv2;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_15

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_13

    :cond_15
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_13
    iget-object p2, p2, Lhv2;->b:LsJ;

    invoke-static {p2}, LsJ;->e(LsJ;)[B

    move-result-object p2

    const/4 v0, 0x2

    if-nez p2, :cond_16

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    goto :goto_14

    :cond_16
    invoke-interface {p1, v0, p2}, Ly32;->T(I[B)V

    :goto_14
    return-void

    :pswitch_4
    check-cast p2, Lfv2;

    iget-object v0, p2, Lfv2;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_17

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_15

    :cond_17
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_15
    iget-object p2, p2, Lfv2;->b:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-interface {p1, v0, p2}, Ly32;->J(ILjava/lang/String;)V

    return-void

    :pswitch_5
    check-cast p2, LI42;

    iget-object v0, p2, LI42;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_18

    invoke-interface {p1, v1}, Ly32;->a0(I)V

    goto :goto_16

    :cond_18
    invoke-interface {p1, v1, v0}, Ly32;->J(ILjava/lang/String;)V

    :goto_16
    iget v0, p2, LI42;->b:I

    int-to-long v0, v0

    const/4 v2, 0x2

    invoke-interface {p1, v2, v0, v1}, Ly32;->R(IJ)V

    iget p2, p2, LI42;->c:I

    int-to-long v0, p2

    const/4 p2, 0x3

    invoke-interface {p1, p2, v0, v1}, Ly32;->R(IJ)V

    return-void

    :pswitch_6
    check-cast p2, LTq1;

    const/4 v0, 0x1

    iget-object v1, p2, LTq1;->a:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Ly32;->J(ILjava/lang/String;)V

    iget-object p2, p2, LTq1;->b:Ljava/lang/Long;

    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const/4 p2, 0x2

    invoke-interface {p1, p2, v0, v1}, Ly32;->R(IJ)V

    return-void

    :pswitch_7
    check-cast p2, LfR;

    const/4 v0, 0x1

    iget-object v1, p2, LfR;->a:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Ly32;->J(ILjava/lang/String;)V

    iget-object p2, p2, LfR;->b:Ljava/lang/String;

    const/4 v0, 0x2

    if-nez p2, :cond_19

    invoke-interface {p1, v0}, Ly32;->a0(I)V

    goto :goto_17

    :cond_19
    invoke-interface {p1, v0, p2}, Ly32;->J(ILjava/lang/String;)V

    :goto_17
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
