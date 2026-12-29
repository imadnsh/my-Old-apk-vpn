.class public final synthetic LX5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/tasks/OnCompleteListener;
.implements Lexpo/modules/kotlin/jni/JNIAsyncFunctionBody;
.implements Lcom/google/android/gms/tasks/Continuation;
.implements Lt42;
.implements Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;
.implements Lcom/applovin/impl/x4$a;
.implements LvA1;
.implements Lcom/google/android/gms/tasks/OnSuccessListener;
.implements LyK1;
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;
.implements LPj2;
.implements Lcom/google/android/ump/ConsentInformation$OnConsentInfoUpdateSuccessListener;
.implements Lcom/google/android/ump/UserMessagingPlatform$OnConsentFormLoadFailureListener;
.implements Lio/sentry/E1;
.implements Lio/sentry/i3;
.implements Lio/sentry/F1;
.implements Lcom/applovin/impl/w2$a;
.implements Lcom/applovin/impl/x4$b;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/applovin/impl/privacy/cmp/a;Landroid/app/Activity;Lcom/applovin/impl/privacy/cmp/a$a;)V
    .locals 1

    .line 1
    const/16 v0, 0x12

    iput v0, p0, LX5;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LX5;->b:Ljava/lang/Object;

    iput-object p2, p0, LX5;->d:Ljava/lang/Object;

    iput-object p3, p0, LX5;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, LX5;->a:I

    iput-object p1, p0, LX5;->b:Ljava/lang/Object;

    iput-object p2, p0, LX5;->c:Ljava/lang/Object;

    iput-object p3, p0, LX5;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/ref/WeakReference;Ljava/lang/String;Lem;Lhg;I)V
    .locals 0

    .line 3
    iput p5, p0, LX5;->a:I

    iput-object p2, p0, LX5;->b:Ljava/lang/Object;

    iput-object p3, p0, LX5;->c:Ljava/lang/Object;

    iput-object p4, p0, LX5;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/reflect/Method;

    iget-object v1, p0, LX5;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Class;

    .line 4
    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, LX5;->c:Ljava/lang/Object;

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public a(Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V
    .locals 3

    .line 1
    iget v0, p0, LX5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/sdk/l;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/applovin/impl/q;->a(Lcom/applovin/impl/q;Ljava/util/List;Lcom/applovin/impl/sdk/l;Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/p;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/sdk/l;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/n;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/applovin/impl/p;->a(Lcom/applovin/impl/p;Lcom/applovin/impl/sdk/l;Lcom/applovin/impl/n;Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method

.method public a(Ljava/lang/Object;)V
    .locals 3

    .line 2
    iget v0, p0, LX5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/MediationServiceImpl;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/mediation/h;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/x4;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, v2, p1}, Lcom/applovin/impl/mediation/MediationServiceImpl;->a(Lcom/applovin/impl/mediation/MediationServiceImpl;Lcom/applovin/impl/mediation/h;Lcom/applovin/impl/x4;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/MediationServiceImpl;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/c3;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/mediation/ads/a$a;

    check-cast p1, Ljava/lang/String;

    invoke-static {v0, v1, v2, p1}, Lcom/applovin/impl/mediation/MediationServiceImpl;->i(Lcom/applovin/impl/mediation/MediationServiceImpl;Lcom/applovin/impl/c3;Lcom/applovin/impl/mediation/ads/a$a;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_0
    .end packed-switch
.end method

.method public a(ZLjava/lang/Object;Ljava/lang/Object;)V
    .locals 7

    .line 3
    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/q8;

    iget-object v0, p0, LX5;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/sdk/AppLovinPostbackListener;

    iget-object v0, p0, LX5;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    move-object v5, p2

    check-cast v5, Ljava/lang/String;

    move-object v6, p3

    check-cast v6, Ljava/lang/String;

    move v4, p1

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/q8;->a(Lcom/applovin/impl/q8;Lcom/applovin/sdk/AppLovinPostbackListener;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v1, p0

    iget v0, v1, LX5;->a:I

    const-string v3, "bytes"

    const-string v4, "PRAGMA page_size"

    const-string v5, "PRAGMA page_count"

    const/4 v6, 0x6

    const/4 v7, 0x5

    const/4 v8, 0x4

    const/4 v9, 0x3

    sget-object v10, LVR0;->d:LVR0;

    const/4 v11, 0x2

    const/4 v12, 0x1

    iget-object v13, v1, LX5;->d:Ljava/lang/Object;

    iget-object v14, v1, LX5;->c:Ljava/lang/Object;

    iget-object v15, v1, LX5;->b:Ljava/lang/Object;

    const/16 v16, 0x0

    const/4 v2, 0x0

    check-cast v15, LAK1;

    packed-switch v0, :pswitch_data_0

    check-cast v14, Ljava/util/HashMap;

    check-cast v13, LTs;

    move-object/from16 v0, p1

    check-cast v0, Landroid/database/Cursor;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v12}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    sget-object v16, LVR0;->b:LVR0;

    if-nez v2, :cond_0

    :goto_1
    move-object/from16 v2, v16

    goto :goto_2

    :cond_0
    if-ne v2, v12, :cond_1

    sget-object v16, LVR0;->c:LVR0;

    goto :goto_1

    :cond_1
    if-ne v2, v11, :cond_2

    move-object v2, v10

    goto :goto_2

    :cond_2
    if-ne v2, v9, :cond_3

    sget-object v16, LVR0;->e:LVR0;

    goto :goto_1

    :cond_3
    if-ne v2, v8, :cond_4

    sget-object v16, LVR0;->f:LVR0;

    goto :goto_1

    :cond_4
    if-ne v2, v7, :cond_5

    sget-object v16, LVR0;->g:LVR0;

    goto :goto_1

    :cond_5
    if-ne v2, v6, :cond_6

    sget-object v16, LVR0;->h:LVR0;

    goto :goto_1

    :cond_6
    const-string v6, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v7, "SQLiteEventStore"

    invoke-static {v2, v7, v6}, Ls81;->w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :goto_2
    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v6

    invoke-virtual {v14, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_7

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v14, v3, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    invoke-virtual {v14, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    new-instance v8, LWR0;

    invoke-direct {v8, v6, v7, v2}, LWR0;-><init>(JLVR0;)V

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x0

    const/4 v6, 0x6

    const/4 v7, 0x5

    const/4 v8, 0x4

    goto :goto_0

    :cond_8
    invoke-virtual {v14}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    sget v3, LlS0;->c:I

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    new-instance v6, LlS0;

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    invoke-direct {v6, v3, v2}, LlS0;-><init>(Ljava/lang/String;Ljava/util/List;)V

    iget-object v2, v13, LTs;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_9
    iget-object v0, v15, LAK1;->b:LBy;

    invoke-interface {v0}, LBy;->b()J

    move-result-wide v2

    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v6

    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->beginTransaction()V

    :try_start_0
    const-string v0, "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"

    const/4 v7, 0x0

    new-array v8, v7, [Ljava/lang/String;

    invoke-virtual {v6, v0, v8}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v8}, Landroid/database/Cursor;->moveToNext()Z

    invoke-interface {v8, v7}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v9

    new-instance v0, LGb2;

    invoke-direct {v0, v9, v10, v2, v3}, LGb2;-><init>(JJ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->setTransactionSuccessful()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    iput-object v0, v13, LTs;->b:Ljava/lang/Object;

    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    move-result-wide v2

    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    move-result-wide v4

    mul-long/2addr v4, v2

    sget-object v0, LNk;->f:LNk;

    iget-wide v2, v0, LNk;->a:J

    new-instance v0, LW02;

    invoke-direct {v0, v4, v5, v2, v3}, LW02;-><init>(JJ)V

    new-instance v2, LEh0;

    invoke-direct {v2, v0}, LEh0;-><init>(LW02;)V

    iput-object v2, v13, LTs;->e:Ljava/lang/Object;

    iget-object v0, v15, LAK1;->e:Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, v13, LTs;->d:Ljava/lang/Object;

    new-instance v0, LWx;

    iget-object v2, v13, LTs;->b:Ljava/lang/Object;

    check-cast v2, LGb2;

    iget-object v3, v13, LTs;->c:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v3

    iget-object v4, v13, LTs;->e:Ljava/lang/Object;

    check-cast v4, LEh0;

    iget-object v5, v13, LTs;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-direct {v0, v2, v3, v4, v5}, LWx;-><init>(LGb2;Ljava/util/List;LEh0;Ljava/lang/String;)V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_4

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-interface {v8}, Landroid/database/Cursor;->close()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteDatabase;->endTransaction()V

    throw v0

    :pswitch_0
    check-cast v14, Ljava/util/ArrayList;

    check-cast v13, LXk;

    move-object/from16 v0, p1

    check-cast v0, Landroid/database/Cursor;

    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_12

    const/4 v7, 0x0

    invoke-interface {v0, v7}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v4

    const/4 v2, 0x7

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    if-eqz v2, :cond_a

    move v2, v12

    goto :goto_6

    :cond_a
    const/4 v2, 0x0

    :goto_6
    new-instance v6, LXx2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    iput-object v7, v6, LXx2;->f:Ljava/lang/Object;

    invoke-interface {v0, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_11

    iput-object v7, v6, LXx2;->a:Ljava/lang/Object;

    invoke-interface {v0, v11}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    iput-object v7, v6, LXx2;->d:Ljava/lang/Object;

    invoke-interface {v0, v9}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    iput-object v7, v6, LXx2;->e:Ljava/lang/Object;

    if-eqz v2, :cond_c

    new-instance v2, LH00;

    const/4 v7, 0x4

    invoke-interface {v0, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_b

    sget-object v7, LAK1;->f:LL00;

    :goto_7
    const/4 v8, 0x5

    goto :goto_8

    :cond_b
    new-instance v7, LL00;

    invoke-direct {v7, v8}, LL00;-><init>(Ljava/lang/String;)V

    goto :goto_7

    :goto_8
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v10

    invoke-direct {v2, v7, v10}, LH00;-><init>(LL00;[B)V

    iput-object v2, v6, LXx2;->c:Ljava/lang/Object;

    :goto_9
    const/4 v1, 0x6

    goto/16 :goto_d

    :cond_c
    const/4 v8, 0x5

    new-instance v2, LH00;

    const/4 v7, 0x4

    invoke-interface {v0, v7}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_d

    sget-object v10, LAK1;->f:LL00;

    goto :goto_a

    :cond_d
    new-instance v7, LL00;

    invoke-direct {v7, v10}, LL00;-><init>(Ljava/lang/String;)V

    move-object v10, v7

    :goto_a
    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v18

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v20

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/String;

    move-result-object v22

    const/16 v24, 0x0

    const-string v25, "sequence_num"

    const-string v19, "event_payloads"

    const-string v21, "event_id = ?"

    const/16 v23, 0x0

    invoke-virtual/range {v18 .. v25}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v7

    :try_start_4
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    const/4 v9, 0x0

    :goto_b
    invoke-interface {v7}, Landroid/database/Cursor;->moveToNext()Z

    move-result v19

    if-eqz v19, :cond_e

    const/4 v11, 0x0

    invoke-interface {v7, v11}, Landroid/database/Cursor;->getBlob(I)[B

    move-result-object v12

    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    array-length v11, v12

    add-int/2addr v9, v11

    const/4 v11, 0x2

    const/4 v12, 0x1

    goto :goto_b

    :cond_e
    new-array v9, v9, [B

    const/4 v11, 0x0

    const/4 v12, 0x0

    :goto_c
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v11, v1, :cond_f

    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [B
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    move-object/from16 p1, v7

    :try_start_5
    array-length v7, v1

    move-object/from16 v21, v8

    const/4 v8, 0x0

    invoke-static {v1, v8, v9, v12, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v1, v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    add-int/2addr v12, v1

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v7, p1

    move-object/from16 v8, v21

    goto :goto_c

    :catchall_2
    move-exception v0

    goto :goto_e

    :cond_f
    move-object/from16 p1, v7

    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    invoke-direct {v2, v10, v9}, LH00;-><init>(LL00;[B)V

    iput-object v2, v6, LXx2;->c:Ljava/lang/Object;

    goto :goto_9

    :goto_d
    invoke-interface {v0, v1}, Landroid/database/Cursor;->isNull(I)Z

    move-result v2

    if-nez v2, :cond_10

    invoke-interface {v0, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v6, LXx2;->b:Ljava/lang/Object;

    :cond_10
    invoke-virtual {v6}, LXx2;->C()LMk;

    move-result-object v2

    new-instance v6, LTk;

    invoke-direct {v6, v4, v5, v13, v2}, LTk;-><init>(JLXk;LMk;)V

    invoke-virtual {v14, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, p0

    const/4 v9, 0x3

    const/4 v11, 0x2

    const/4 v12, 0x1

    goto/16 :goto_5

    :catchall_3
    move-exception v0

    move-object/from16 p1, v7

    :goto_e
    invoke-interface/range {p1 .. p1}, Landroid/database/Cursor;->close()V

    throw v0

    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Null transportName"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_12
    return-object v16

    :pswitch_1
    check-cast v14, LMk;

    iget-object v0, v14, LMk;->c:LH00;

    iget-object v1, v14, LMk;->a:Ljava/lang/String;

    check-cast v13, LXk;

    move-object/from16 v2, p1

    check-cast v2, Landroid/database/sqlite/SQLiteDatabase;

    const/16 v17, 0x0

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v7

    invoke-virtual {v7, v5}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v5

    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    move-result-wide v7

    invoke-virtual {v15}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v5

    invoke-virtual {v5, v4}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v4

    invoke-virtual {v4}, Landroid/database/sqlite/SQLiteStatement;->simpleQueryForLong()J

    move-result-wide v4

    mul-long/2addr v4, v7

    iget-object v7, v15, LAK1;->d:LNk;

    iget-wide v8, v7, LNk;->a:J

    cmp-long v4, v4, v8

    if-ltz v4, :cond_13

    const-wide/16 v2, 0x1

    invoke-virtual {v15, v2, v3, v10, v1}, LAK1;->i(JLVR0;Ljava/lang/String;)V

    const-wide/16 v0, -0x1

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    goto/16 :goto_14

    :cond_13
    invoke-static {v2, v13}, LAK1;->e(Landroid/database/sqlite/SQLiteDatabase;LXk;)Ljava/lang/Long;

    move-result-object v4

    if-eqz v4, :cond_14

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    goto :goto_f

    :cond_14
    new-instance v4, Landroid/content/ContentValues;

    invoke-direct {v4}, Landroid/content/ContentValues;-><init>()V

    const-string v5, "backend_name"

    iget-object v8, v13, LXk;->a:Ljava/lang/String;

    invoke-virtual {v4, v5, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v5, v13, LXk;->c:Las1;

    invoke-static {v5}, Lds1;->a(Las1;)I

    move-result v5

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const-string v8, "priority"

    invoke-virtual {v4, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v5, "next_request_ms"

    invoke-virtual {v4, v5, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    iget-object v5, v13, LXk;->b:[B

    if-eqz v5, :cond_15

    const-string v8, "extras"

    const/4 v11, 0x0

    invoke-static {v5, v11}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    :cond_15
    const-string v5, "transport_contexts"

    move-object/from16 v8, v16

    invoke-virtual {v2, v5, v8, v4}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    move-result-wide v4

    :goto_f
    iget v7, v7, LNk;->e:I

    iget-object v8, v0, LH00;->b:[B

    array-length v9, v8

    if-gt v9, v7, :cond_16

    const/4 v9, 0x1

    goto :goto_10

    :cond_16
    const/4 v9, 0x0

    :goto_10
    new-instance v10, Landroid/content/ContentValues;

    invoke-direct {v10}, Landroid/content/ContentValues;-><init>()V

    const-string v11, "context_id"

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v10, v11, v4}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    const-string v4, "transport_name"

    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v4, v14, LMk;->d:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v4, "timestamp_ms"

    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-wide v4, v14, LMk;->e:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v4, "uptime_ms"

    invoke-virtual {v10, v4, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    iget-object v0, v0, LH00;->a:LL00;

    iget-object v0, v0, LL00;->a:Ljava/lang/String;

    const-string v1, "payload_encoding"

    invoke-virtual {v10, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "code"

    iget-object v1, v14, LMk;->b:Ljava/lang/Integer;

    invoke-virtual {v10, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v0, "num_attempts"

    invoke-virtual {v10, v0, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    const-string v0, "inline"

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v10, v0, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V

    if-eqz v9, :cond_17

    move-object v0, v8

    goto :goto_11

    :cond_17
    const/4 v11, 0x0

    new-array v0, v11, [B

    :goto_11
    const-string v1, "payload"

    invoke-virtual {v10, v1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    const-string v0, "events"

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1, v10}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    move-result-wide v4

    const-string v0, "event_id"

    if-nez v9, :cond_18

    array-length v1, v8

    int-to-double v9, v1

    int-to-double v11, v7

    div-double/2addr v9, v11

    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v9

    double-to-int v1, v9

    const/4 v12, 0x1

    :goto_12
    if-gt v12, v1, :cond_18

    add-int/lit8 v6, v12, -0x1

    mul-int/2addr v6, v7

    mul-int v9, v12, v7

    array-length v10, v8

    invoke-static {v9, v10}, Ljava/lang/Math;->min(II)I

    move-result v9

    invoke-static {v8, v6, v9}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v6

    new-instance v9, Landroid/content/ContentValues;

    invoke-direct {v9}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    invoke-virtual {v9, v0, v10}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    const-string v10, "sequence_num"

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-virtual {v9, v10, v11}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    invoke-virtual {v9, v3, v6}, Landroid/content/ContentValues;->put(Ljava/lang/String;[B)V

    const-string v6, "event_payloads"

    const/4 v10, 0x0

    invoke-virtual {v2, v6, v10, v9}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    add-int/lit8 v12, v12, 0x1

    goto :goto_12

    :cond_18
    iget-object v1, v14, LMk;->f:Ljava/util/Map;

    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_13
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_19

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    new-instance v6, Landroid/content/ContentValues;

    invoke-direct {v6}, Landroid/content/ContentValues;-><init>()V

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v6, v0, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    const-string v8, "name"

    invoke-virtual {v6, v8, v7}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v7, "value"

    invoke-virtual {v6, v7, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string v3, "event_metadata"

    const/4 v8, 0x0

    invoke-virtual {v2, v3, v8, v6}, Landroid/database/sqlite/SQLiteDatabase;->insert(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    goto :goto_13

    :cond_19
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :goto_14
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public b(Lio/sentry/f3;)V
    .locals 7

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, LjG0;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/k2;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/L;

    const/4 v3, 0x0

    if-eqz p1, :cond_6

    invoke-virtual {v1}, Lio/sentry/k2;->f()Lio/sentry/protocol/v;

    move-result-object v0

    const/4 v4, 0x0

    if-eqz v0, :cond_0

    sget-object v0, Lio/sentry/e3;->Crashed:Lio/sentry/e3;

    goto :goto_0

    :cond_0
    move-object v0, v4

    :goto_0
    sget-object v5, Lio/sentry/e3;->Crashed:Lio/sentry/e3;

    if-eq v5, v0, :cond_1

    invoke-virtual {v1}, Lio/sentry/k2;->g()Z

    move-result v5

    if-eqz v5, :cond_2

    :cond_1
    const/4 v3, 0x1

    :cond_2
    iget-object v5, v1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    if-eqz v5, :cond_3

    iget-object v5, v5, Lio/sentry/protocol/r;->f:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v5, :cond_3

    const-string v6, "user-agent"

    invoke-virtual {v5, v6}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    iget-object v1, v1, Lio/sentry/Y1;->d:Lio/sentry/protocol/r;

    iget-object v1, v1, Lio/sentry/protocol/r;->f:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v6}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    goto :goto_1

    :cond_3
    move-object v1, v4

    :goto_1
    const-string v5, "sentry:typeCheckHint"

    invoke-virtual {v2, v5}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    instance-of v5, v2, Lio/sentry/hints/a;

    if-eqz v5, :cond_4

    check-cast v2, Lio/sentry/hints/a;

    invoke-interface {v2}, Lio/sentry/hints/a;->e()Ljava/lang/String;

    move-result-object v4

    sget-object v0, Lio/sentry/e3;->Abnormal:Lio/sentry/e3;

    :cond_4
    invoke-virtual {p1, v0, v1, v3, v4}, Lio/sentry/f3;->c(Lio/sentry/e3;Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, Lio/sentry/f3;->g:Lio/sentry/e3;

    sget-object v1, Lio/sentry/e3;->Ok:Lio/sentry/e3;

    if-eq v0, v1, :cond_5

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-virtual {p1, v0}, Lio/sentry/f3;->b(Ljava/util/Date;)V

    :cond_5
    return-void

    :cond_6
    iget-object p1, v0, LjG0;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v1, "Session is null on scope.withSession"

    new-array v2, v3, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public c(Lio/sentry/g3;)V
    .locals 10

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/d3;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/i3;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Lio/sentry/i3;->c(Lio/sentry/g3;)V

    :cond_0
    iget-object p1, v0, Lio/sentry/d3;->r:Lio/sentry/q3;

    iget-object p1, p1, Lio/sentry/q3;->i:Lio/sentry/android/core/d;

    if-eqz p1, :cond_7

    iget-object v1, p1, Lio/sentry/android/core/d;->a:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/ActivityLifecycleIntegration;

    iget-object v3, p1, Lio/sentry/android/core/d;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/ref/WeakReference;

    iget-object p1, p1, Lio/sentry/android/core/d;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    sget v4, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/Activity;

    if-eqz v3, :cond_6

    iget-object p1, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->r:LOk;

    invoke-interface {v0}, Lio/sentry/r0;->getEventId()Lio/sentry/protocol/w;

    move-result-object v1

    const-string v4, "none"

    iget-object v5, p1, LOk;->f:Ljava/lang/Object;

    check-cast v5, Lio/sentry/util/a;

    invoke-virtual {v5}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {p1}, LOk;->e()Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v6, :cond_2

    :cond_1
    :goto_0
    invoke-virtual {v5}, Lio/sentry/util/a;->close()V

    goto/16 :goto_3

    :cond_2
    :try_start_1
    new-instance v6, Lio/sentry/android/core/b;

    const/4 v7, 0x1

    invoke-direct {v6, p1, v3, v7}, Lio/sentry/android/core/b;-><init>(LOk;Landroid/app/Activity;I)V

    const/4 v7, 0x0

    invoke-virtual {p1, v6, v7}, LOk;->f(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object v6, p1, LOk;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/WeakHashMap;

    invoke-virtual {v6, v3}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/android/core/c;

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, LOk;->c()Lio/sentry/android/core/c;

    move-result-object v6

    if-nez v6, :cond_4

    goto :goto_1

    :cond_4
    iget v7, v6, Lio/sentry/android/core/c;->a:I

    iget v8, v3, Lio/sentry/android/core/c;->a:I

    sub-int/2addr v7, v8

    iget v8, v6, Lio/sentry/android/core/c;->b:I

    iget v9, v3, Lio/sentry/android/core/c;->b:I

    sub-int/2addr v8, v9

    iget v6, v6, Lio/sentry/android/core/c;->c:I

    iget v3, v3, Lio/sentry/android/core/c;->c:I

    sub-int/2addr v6, v3

    new-instance v3, Lio/sentry/android/core/c;

    invoke-direct {v3, v7, v8, v6}, Lio/sentry/android/core/c;-><init>(III)V

    move-object v7, v3

    :goto_1
    if-eqz v7, :cond_1

    iget v3, v7, Lio/sentry/android/core/c;->c:I

    iget v6, v7, Lio/sentry/android/core/c;->b:I

    iget v7, v7, Lio/sentry/android/core/c;->a:I

    if-nez v7, :cond_5

    if-nez v6, :cond_5

    if-nez v3, :cond_5

    goto :goto_0

    :cond_5
    new-instance v8, Lio/sentry/protocol/n;

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-direct {v8, v7, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    new-instance v7, Lio/sentry/protocol/n;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-direct {v7, v6, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    new-instance v6, Lio/sentry/protocol/n;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-direct {v6, v3, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/Number;Ljava/lang/String;)V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    const-string v4, "frames_total"

    invoke-virtual {v3, v4, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "frames_slow"

    invoke-virtual {v3, v4, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "frames_frozen"

    invoke-virtual {v3, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p1, LOk;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {p1, v1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_2
    invoke-virtual {v5}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1

    :cond_6
    iget-object v1, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Unable to track activity frames as the Activity %s has been destroyed."

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v1, v3, v4, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    :goto_3
    iget-object p1, v0, Lio/sentry/d3;->q:Lio/sentry/o;

    if-eqz p1, :cond_8

    invoke-interface {p1, v0}, Lio/sentry/o;->e(Lio/sentry/r0;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_8
    return-void
.end method

.method public execute()Ljava/lang/Object;
    .locals 10

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, LBP;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, LXk;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, LMk;

    iget-object v3, v0, LBP;->d:LH20;

    check-cast v3, LAK1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v1, LXk;->c:Las1;

    iget-object v5, v2, LMk;->a:Ljava/lang/String;

    iget-object v6, v1, LXk;->a:Ljava/lang/String;

    const-string v7, "TRuntime."

    const-string v8, "SQLiteEventStore"

    invoke-virtual {v7, v8}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x3

    invoke-static {v7, v8}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v8

    if-eqz v8, :cond_0

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "Storing event with priority="

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, ", name="

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " for destination "

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v7, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    new-instance v4, LX5;

    const/16 v5, 0xb

    invoke-direct {v4, v3, v2, v1, v5}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v3, v4}, LAK1;->g(LyK1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LBP;->a:LbB0;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v3, v2}, LbB0;->a(LXk;IZ)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public f(Lio/sentry/r0;)V
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/internal/gestures/g;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/f0;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/r0;

    if-nez p1, :cond_0

    invoke-interface {v1, v2}, Lio/sentry/f0;->A(Lio/sentry/r0;)V

    return-void

    :cond_0
    iget-object p1, v0, Lio/sentry/android/core/internal/gestures/g;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v2}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Transaction \'%s\' won\'t be bound to the Scope since there\'s one already in there."

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lr42;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lhg;

    .line 1
    const-string v3, "args"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    :try_start_0
    iget-object v3, v0, Lr42;->h:Lkotlin/jvm/functions/Function1;

    invoke-static {v0, p1, v2}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 3
    iget-object v2, v0, Lr42;->g:LuI1;

    .line 4
    iget-object v2, v2, LuI1;->a:Lt40;

    .line 5
    invoke-interface {v2, p1}, Lt40;->q(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    move-exception p1

    .line 6
    instance-of v2, p1, Lexpo/modules/kotlin/exception/CodedException;

    if-nez v2, :cond_1

    .line 7
    instance-of v2, p1, Lexpo/modules/core/errors/CodedException;

    if-eqz v2, :cond_0

    new-instance v2, Lexpo/modules/kotlin/exception/CodedException;

    check-cast p1, Lexpo/modules/core/errors/CodedException;

    invoke-virtual {p1}, Lexpo/modules/core/errors/CodedException;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v2, v3, v4, p1}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    .line 8
    :cond_0
    new-instance v2, Lexpo/modules/kotlin/exception/UnexpectedException;

    invoke-direct {v2, p1}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    goto :goto_0

    .line 9
    :cond_1
    move-object v2, p1

    check-cast v2, Lexpo/modules/kotlin/exception/CodedException;

    .line 10
    :goto_0
    new-instance p1, Lexpo/modules/kotlin/exception/FunctionCallException;

    .line 11
    iget-object v0, v0, Lhe;->a:Ljava/lang/String;

    .line 12
    invoke-direct {p1, v0, v1, v2}, Lexpo/modules/kotlin/exception/FunctionCallException;-><init>(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/kotlin/exception/CodedException;)V

    .line 13
    throw p1
.end method

.method public invoke([Ljava/lang/Object;Lexpo/modules/kotlin/jni/PromiseImpl;)V
    .locals 8

    iget v0, p0, LX5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p0, LX5;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LM32;

    iget-object v0, p0, LX5;->d:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lhg;

    .line 14
    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promiseImpl"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    iget-object v0, v3, Lem;->g:LNv1;

    .line 16
    sget-object v1, LNv1;->a:LNv1;

    if-ne v0, v1, :cond_0

    .line 17
    iget-object v0, v6, Lhg;->g:LuF;

    goto :goto_0

    .line 18
    :cond_0
    sget-object v1, LNv1;->b:LNv1;

    if-ne v0, v1, :cond_1

    .line 19
    iget-object v0, v6, Lhg;->f:LuF;

    .line 20
    :goto_0
    new-instance v1, LL32;

    const/4 v7, 0x0

    move-object v5, p1

    move-object v2, p2

    invoke-direct/range {v1 .. v7}, LL32;-><init>(Lexpo/modules/kotlin/jni/PromiseImpl;LM32;Ljava/lang/String;[Ljava/lang/Object;Lhg;LyF;)V

    const/4 p1, 0x3

    const/4 p2, 0x0

    invoke-static {v0, p2, p2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    .line 21
    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    move-object v4, p1

    move-object v1, p2

    .line 22
    iget-object p1, p0, LX5;->b:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Ljava/lang/String;

    iget-object p1, p0, LX5;->c:Ljava/lang/Object;

    move-object v2, p1

    check-cast v2, LIi;

    iget-object p1, p0, LX5;->d:Ljava/lang/Object;

    move-object v5, p1

    check-cast v5, Lhg;

    .line 23
    const-string p1, "args"

    invoke-static {v4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "promiseImpl"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    new-instance v0, LFi;

    invoke-direct/range {v0 .. v5}, LFi;-><init>(Lexpo/modules/kotlin/jni/PromiseImpl;LIi;Ljava/lang/String;[Ljava/lang/Object;Lhg;)V

    .line 25
    iget-object p1, v2, Lem;->g:LNv1;

    .line 26
    sget-object p2, LNv1;->b:LNv1;

    const/4 v1, 0x3

    const/4 v2, 0x0

    if-ne p1, p2, :cond_2

    .line 27
    iget-object p1, v5, Lhg;->f:LuF;

    .line 28
    new-instance p2, LGi;

    invoke-direct {p2, v0, v2}, LGi;-><init>(LFi;LyF;)V

    invoke-static {p1, v2, v2, p2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    goto :goto_1

    .line 29
    :cond_2
    sget-object p2, LNv1;->a:LNv1;

    if-ne p1, p2, :cond_3

    .line 30
    iget-object p1, v5, Lhg;->g:LuF;

    .line 31
    new-instance p2, LHi;

    invoke-direct {p2, v0, v2}, LHi;-><init>(LFi;LyF;)V

    invoke-static {p1, v2, v2, p2, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :goto_1
    return-void

    .line 32
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 4

    iget v0, p0, LX5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lkt1;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, LHU1;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, LZ02;

    const-string v3, "task"

    invoke-static {p1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {p1}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LII1;

    if-eqz p1, :cond_0

    invoke-virtual {v2}, Ln11;->b()Lhg;

    move-result-object v2

    invoke-virtual {v2}, Lhg;->c()Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {v1, v2, p1}, LHU1;->m(Landroid/app/Activity;LII1;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    const-string v1, "launchReviewFlow(...)"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LWX0;

    const/16 v2, 0x14

    invoke-direct {v1, v0, v2}, LWX0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, v1}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    if-nez p1, :cond_2

    :cond_0
    new-instance p1, Lexpo/modules/storereview/RMTaskException;

    invoke-direct {p1}, Lexpo/modules/storereview/RMTaskException;-><init>()V

    invoke-interface {v0, p1}, Lkt1;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    goto :goto_0

    :cond_1
    new-instance p1, Lexpo/modules/storereview/RMUnsuccessfulTaskException;

    invoke-direct {p1}, Lexpo/modules/storereview/RMUnsuccessfulTaskException;-><init>()V

    invoke-interface {v0, p1}, Lkt1;->f(Lexpo/modules/kotlin/exception/CodedException;)V

    :cond_2
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, LHU1;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    invoke-static {v0, v1, v2, p1}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;->a(Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;LHU1;Landroid/app/Activity;Lcom/google/android/gms/tasks/Task;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onConsentFormLoadFailure(Lcom/google/android/ump/FormError;)V
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/privacy/cmp/a;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/privacy/cmp/a$a;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/ump/FormError;

    invoke-static {v0, v1, v2, p1}, Lcom/applovin/impl/privacy/cmp/a;->c(Lcom/applovin/impl/privacy/cmp/a;Lcom/applovin/impl/privacy/cmp/a$a;Lcom/google/android/ump/FormError;Lcom/google/android/ump/FormError;)V

    return-void
.end method

.method public onConsentInfoUpdateSuccess()V
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/privacy/cmp/a;

    iget-object v1, p0, LX5;->d:Ljava/lang/Object;

    check-cast v1, Landroid/app/Activity;

    iget-object v2, p0, LX5;->c:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/privacy/cmp/a$a;

    invoke-static {v0, v1, v2}, Lcom/applovin/impl/privacy/cmp/a;->b(Lcom/applovin/impl/privacy/cmp/a;Landroid/app/Activity;Lcom/applovin/impl/privacy/cmp/a$a;)V

    return-void
.end method

.method public onRestoreInitiated(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-static {v0, v1, v2, p1, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->a(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/tasks/Task;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;

    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;->a(Lcom/google/firebase/remoteconfig/internal/rollouts/RolloutsStateSubscriptionsHandler;Lcom/google/android/gms/tasks/Task;Lcom/google/firebase/remoteconfig/interop/rollouts/RolloutsStateSubscriber;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)V

    return-void
.end method

.method public then(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LX5;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/tasks/Task;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/tasks/Task;

    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->i(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LX5;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;

    iget-object v1, p0, LX5;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/tasks/Task;

    iget-object v2, p0, LX5;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/gms/tasks/Task;

    invoke-static {v0, v1, v2, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;->b(Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
