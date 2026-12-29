.class public final synthetic LWX0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZX0;
.implements Lcom/google/android/gms/tasks/OnSuccessListener;
.implements LGh2;
.implements Lwt;
.implements Lcom/ironsource/e3;
.implements Ldn1;
.implements Lcom/google/android/gms/tasks/OnCompleteListener;
.implements Lcom/qmdeve/blurview/widget/BlurSwitchButtonView$OnCheckedChangeListener;
.implements LBh2;
.implements LCO1;
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Landroidx/media3/common/util/ListenerSet$IterationFinishedEvent;
.implements Llw;
.implements Landroidx/media3/common/util/Consumer;
.implements Lm71;
.implements LPj2;
.implements Lt42;
.implements Lokhttp3/EventListener$Factory;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LWX0;->a:I

    iput-object p1, p0, LWX0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Z)Lcom/ironsource/c3;
    .locals 1

    .line 1
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Qa;

    invoke-static {v0, p1}, Lcom/ironsource/Qa;->b(Lcom/ironsource/Qa;Z)Lcom/ironsource/c3;

    move-result-object p1

    return-object p1
.end method

.method public a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Class;

    .line 2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Cannot allocate "

    .line 3
    invoke-static {v0, v2}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 7

    iget v0, p0, LWX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lis0;

    check-cast p1, LUH;

    invoke-virtual {v0, p1}, Les0;->a(Ljava/lang/Object;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LT22;

    check-cast p1, LUH;

    new-instance v1, LS22;

    iget-wide v2, p1, LUH;->b:J

    iget-object v4, p1, LUH;->a:Lns0;

    iget-wide v5, p1, LUH;->c:J

    invoke-static {v4, v5, v6}, LZ81;->v(Lns0;J)[B

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, LS22;-><init>(J[B)V

    iget-object v2, v0, LT22;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-wide v2, v0, LT22;->j:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v2, v4

    if-eqz v4, :cond_0

    iget-wide v4, p1, LUH;->b:J

    cmp-long p1, v4, v2

    if-ltz p1, :cond_1

    :cond_0
    invoke-virtual {v0, v1}, LT22;->d(LS22;)V

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public attachCompleter(Lut;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    new-instance v1, Lvc0;

    invoke-virtual {v0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LHs2;->b(Landroid/content/Context;)Landroid/app/Notification;

    move-result-object v0

    const/4 v2, 0x0

    const/16 v3, 0x65

    invoke-direct {v1, v3, v0, v2}, Lvc0;-><init>(ILandroid/app/Notification;I)V

    invoke-virtual {p1, v1}, Lut;->a(Ljava/lang/Object;)V

    const-string p1, "Completer"

    return-object p1
.end method

.method public b(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/UIManager;

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/UIManager;->resolveCustomDirectEventName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public c()Z
    .locals 1

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LvO1;

    invoke-static {v0}, LvO1;->k(LvO1;)V

    const/4 v0, 0x0

    return v0
.end method

.method public create(Lokhttp3/Call;)Lokhttp3/EventListener;
    .locals 1

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lokhttp3/EventListener;

    invoke-static {v0, p1}, Lokhttp3/internal/Util;->b(Lokhttp3/EventListener;Lokhttp3/Call;)Lokhttp3/EventListener;

    move-result-object p1

    return-object p1
.end method

.method public d(LN61;)V
    .locals 1

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LoN1;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget v0, v0, LfC1;->a:I

    invoke-virtual {p1, v0}, LN61;->resolveView(I)Landroid/view/View;

    move-result-object p1

    instance-of v0, p1, LHM1;

    if-eqz v0, :cond_1

    check-cast p1, LHM1;

    invoke-virtual {p1}, LHM1;->g()V

    :cond_1
    :goto_0
    return-void
.end method

.method public e()V
    .locals 2

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LLZ1;

    iget-object v0, v0, LLZ1;->d:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v0, v1}, LyB2;->b0(Lcom/google/android/material/internal/CheckableImageButton;Ljava/lang/CharSequence;)V

    return-void
.end method

.method public execute()Ljava/lang/Object;
    .locals 9

    iget v0, p0, LWX0;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    iget-object v3, p0, LWX0;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v3, Lzk2;

    iget-object v0, v3, Lzk2;->i:LOx;

    check-cast v0, LAK1;

    invoke-virtual {v0}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v1

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    :try_start_0
    const-string v3, "DELETE FROM log_event_dropped"

    invoke-virtual {v1, v3}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v3

    invoke-virtual {v3}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "UPDATE global_log_event_state SET last_metrics_upload_ms="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, LAK1;->b:LBy;

    invoke-interface {v0}, LBy;->b()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    return-object v2

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v0

    :pswitch_0
    check-cast v3, LH20;

    check-cast v3, LAK1;

    iget-object v0, v3, LAK1;->b:LBy;

    invoke-interface {v0}, LBy;->b()J

    move-result-wide v4

    iget-object v0, v3, LAK1;->d:LNk;

    iget-wide v6, v0, LNk;->d:J

    sub-long/2addr v4, v6

    invoke-virtual {v3}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    :try_start_1
    const-string v2, "SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name"

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    :try_start_2
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v2, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v5

    const/4 v6, 0x1

    invoke-interface {v2, v6}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v6

    int-to-long v7, v5

    sget-object v5, LVR0;->c:LVR0;

    invoke-virtual {v3, v7, v8, v5, v6}, LAK1;->i(JLVR0;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_0

    :cond_0
    :try_start_3
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    const-string v1, "events"

    const-string v2, "timestamp_ms < ?"

    invoke-virtual {v0, v1, v2, v4}, Landroid/database/sqlite/SQLiteDatabase;->delete(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :catchall_1
    move-exception v1

    goto :goto_1

    :catchall_2
    move-exception v1

    :try_start_4
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_1
    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v1

    :pswitch_1
    check-cast v3, LOx;

    check-cast v3, LAK1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, LWx;->e:I

    new-instance v0, LTs;

    const/16 v4, 0xb

    invoke-direct {v0, v4}, LTs;-><init>(I)V

    iput-object v2, v0, LTs;->b:Ljava/lang/Object;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, v0, LTs;->c:Ljava/lang/Object;

    iput-object v2, v0, LTs;->e:Ljava/lang/Object;

    const-string v2, ""

    iput-object v2, v0, LTs;->d:Ljava/lang/Object;

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    const-string v4, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped"

    invoke-virtual {v3}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v5

    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    :try_start_5
    new-array v1, v1, [Ljava/lang/String;

    invoke-virtual {v5, v4, v1}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    new-instance v4, LX5;

    const/16 v6, 0xd

    invoke-direct {v4, v3, v2, v0, v6}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v1, v4}, LAK1;->C(Landroid/database/Cursor;LyK1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LWx;

    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    return-object v0

    :catchall_3
    move-exception v0

    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x1a
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Ljava/lang/Object;)I
    .locals 4

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Format;

    check-cast p1, LNX0;

    iget-object v1, p1, LNX0;->b:Ljava/lang/String;

    iget-object v2, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    invoke-static {v0}, LaY0;->b(Landroidx/media3/common/Format;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    return v3

    :cond_1
    :goto_0
    invoke-virtual {p1, v0, v3}, LNX0;->c(Landroidx/media3/common/Format;Z)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v3
.end method

.method public g()V
    .locals 3

    iget v0, p0, LWX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/jvm/functions/Function2;

    sget-object v1, LVW1;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    sget-object v2, LVW1;->h:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v0}, Ltz;->c1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    sput-object v0, LVW1;->h:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :pswitch_0
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Le3;

    sget-object v1, LVW1;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    sget-object v2, LVW1;->i:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v0}, Ltz;->c1(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    sput-object v0, LVW1;->i:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v1

    invoke-static {}, LVW1;->a()V

    return-void

    :catchall_1
    move-exception v0

    monitor-exit v1

    throw v0

    :pswitch_data_0
    .packed-switch 0x11
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LWX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/MediaMetadata;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1}, Landroidx/media3/common/SimpleBasePlayer;->F(Landroidx/media3/common/MediaMetadata;Landroidx/media3/common/Player$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Tracks;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1}, Landroidx/media3/common/SimpleBasePlayer;->d(Landroidx/media3/common/Tracks;Landroidx/media3/common/Player$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;Landroidx/media3/common/FlagSet;)V
    .locals 1

    .line 2
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/SimpleBasePlayer;

    check-cast p1, Landroidx/media3/common/Player$Listener;

    invoke-static {v0, p1, p2}, Landroidx/media3/common/SimpleBasePlayer;->s(Landroidx/media3/common/SimpleBasePlayer;Landroidx/media3/common/Player$Listener;Landroidx/media3/common/FlagSet;)V

    return-void
.end method

.method public onCheckedChanged(Z)V
    .locals 2

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LzA1;

    iget-boolean v1, v0, LzA1;->c:Z

    if-eqz v1, :cond_0

    iget-boolean p1, v0, LzA1;->b:Z

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lcom/qmdeve/blurview/widget/BlurSwitchButtonView;->setChecked(ZZ)V

    return-void

    :cond_0
    iget-boolean v1, v0, LzA1;->b:Z

    if-eq v1, p1, :cond_1

    iput-boolean p1, v0, LzA1;->b:Z

    iget-object v0, v0, LzA1;->a:Lkotlin/jvm/functions/Function1;

    if-eqz v0, :cond_1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    iget v0, p0, LWX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lkt1;

    const-string v1, "result"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    invoke-interface {v0, p1}, Lkt1;->resolve(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lexpo/modules/storereview/RMTaskException;

    invoke-direct {p1}, Lexpo/modules/storereview/RMTaskException;-><init>()V

    invoke-interface {v0, p1}, Lkt1;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/reactnativegooglesignin/RNGoogleSigninModule;

    invoke-static {v0, p1}, Lcom/reactnativegooglesignin/RNGoogleSigninModule;->c(Lcom/reactnativegooglesignin/RNGoogleSigninModule;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)Z
    .locals 10

    iget-object p1, p0, LWX0;->b:Ljava/lang/Object;

    check-cast p1, Llw1;

    iget-object v0, p1, Llw1;->i:Ljava/util/ArrayList;

    const/4 v1, 0x0

    iput-boolean v1, p1, Llw1;->h:Z

    move v2, v1

    move v3, v2

    :goto_0
    array-length v4, p2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-ge v2, v4, :cond_9

    aget-object v4, p2, v2

    aget v7, p3, v2

    if-nez v7, :cond_0

    move v7, v6

    goto :goto_1

    :cond_0
    move v7, v1

    :goto_1
    const-string v8, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    iget-object v8, p1, Llw1;->f:Landroid/webkit/GeolocationPermissions$Callback;

    if-eqz v8, :cond_2

    iget-object v9, p1, Llw1;->g:Ljava/lang/String;

    if-eqz v9, :cond_2

    if-eqz v7, :cond_1

    invoke-interface {v8, v9, v6, v1}, Landroid/webkit/GeolocationPermissions$Callback;->invoke(Ljava/lang/String;ZZ)V

    goto :goto_2

    :cond_1
    invoke-interface {v8, v9, v1, v1}, Landroid/webkit/GeolocationPermissions$Callback;->invoke(Ljava/lang/String;ZZ)V

    :goto_2
    iput-object v5, p1, Llw1;->f:Landroid/webkit/GeolocationPermissions$Callback;

    iput-object v5, p1, Llw1;->g:Ljava/lang/String;

    :cond_2
    const-string v5, "android.permission.RECORD_AUDIO"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    if-eqz v7, :cond_3

    iget-object v3, p1, Llw1;->e:Ljava/util/ArrayList;

    if-eqz v3, :cond_3

    const-string v5, "android.webkit.resource.AUDIO_CAPTURE"

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    move v3, v6

    :cond_4
    const-string v5, "android.permission.CAMERA"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6

    if-eqz v7, :cond_5

    iget-object v3, p1, Llw1;->e:Ljava/util/ArrayList;

    if-eqz v3, :cond_5

    const-string v5, "android.webkit.resource.VIDEO_CAPTURE"

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    move v3, v6

    :cond_6
    const-string v5, "android.webkit.resource.PROTECTED_MEDIA_ID"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    if-eqz v7, :cond_7

    iget-object v3, p1, Llw1;->e:Ljava/util/ArrayList;

    if-eqz v3, :cond_7

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    move v3, v6

    :cond_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_9
    if-eqz v3, :cond_a

    iget-object p2, p1, Llw1;->d:Landroid/webkit/PermissionRequest;

    if-eqz p2, :cond_a

    iget-object p3, p1, Llw1;->e:Ljava/util/ArrayList;

    if-eqz p3, :cond_a

    new-array v2, v1, [Ljava/lang/String;

    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p3

    check-cast p3, [Ljava/lang/String;

    invoke-virtual {p2, p3}, Landroid/webkit/PermissionRequest;->grant([Ljava/lang/String;)V

    iput-object v5, p1, Llw1;->d:Landroid/webkit/PermissionRequest;

    iput-object v5, p1, Llw1;->e:Ljava/util/ArrayList;

    :cond_a
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_b

    invoke-virtual {p1, v0}, Llw1;->a(Ljava/util/List;)V

    return v1

    :cond_b
    return v6
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LWX0;->b:Ljava/lang/Object;

    check-cast v0, LQ51;

    invoke-static {v0, p1}, Lcom/app/gamebooster/turbomodule/platform/NativePlatformModule;->h(LQ51;Ljava/lang/Object;)V

    return-void
.end method
