.class public final Lva1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LFn0;
.implements Lun0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lva1$a;
    }
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:Lkp0;

.field public final c:LpD;

.field public final d:LMm0;

.field public final e:Lip0;

.field public final f:Lnm0;

.field public final g:Lvn0;

.field public final h:LSo0;

.field public final i:LUl0;

.field public final j:Ltt;

.field public final k:Ltt;

.field public final l:LF20;

.field public final m:LF20;

.field public final n:LRh;

.field public final o:Ljava/util/LinkedHashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lva1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lva1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;Lkp0;LpD;LMm0;Lip0;Lnm0;Lvn0;LSo0;LUl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_influenceManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_subscriptionManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_deviceService"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_backend"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_receiveReceiptWorkManager"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_analyticsTracker"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lva1;->a:LWl0;

    iput-object p2, p0, Lva1;->b:Lkp0;

    iput-object p3, p0, Lva1;->c:LpD;

    iput-object p4, p0, Lva1;->d:LMm0;

    iput-object p5, p0, Lva1;->e:Lip0;

    iput-object p6, p0, Lva1;->f:Lnm0;

    iput-object p7, p0, Lva1;->g:Lvn0;

    iput-object p8, p0, Lva1;->h:LSo0;

    iput-object p9, p0, Lva1;->i:LUl0;

    new-instance p2, Ltt;

    invoke-direct {p2}, Ltt;-><init>()V

    iput-object p2, p0, Lva1;->j:Ltt;

    new-instance p2, Ltt;

    invoke-direct {p2}, Ltt;-><init>()V

    iput-object p2, p0, Lva1;->k:Ltt;

    new-instance p2, LF20;

    invoke-direct {p2}, LF20;-><init>()V

    iput-object p2, p0, Lva1;->l:LF20;

    new-instance p2, LF20;

    invoke-direct {p2}, LF20;-><init>()V

    iput-object p2, p0, Lva1;->m:LF20;

    new-instance p2, LRh;

    invoke-direct {p2}, LRh;-><init>()V

    iput-object p2, p0, Lva1;->n:LRh;

    new-instance p2, Ljava/util/LinkedHashSet;

    invoke-direct {p2}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p2, p0, Lva1;->o:Ljava/util/LinkedHashSet;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p1, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object p2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lcom/onesignal/common/AndroidUtils;->c(Landroid/content/Context;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    const-string p2, "com.onesignal.NotificationServiceExtension"

    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_1

    const-string p1, "No class found, not setting up OSRemoteNotificationReceivedHandler"

    invoke-static {p1}, LPS0;->f(Ljava/lang/String;)V

    return-void

    :cond_1
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Found class: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ", attempting to call constructor"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LPS0;->f(Ljava/lang/String;)V

    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :catch_2
    move-exception p1

    goto :goto_3

    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_4

    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_4

    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_4
    return-void
.end method

.method public static final a(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p5

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, v0, LBa1;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LBa1;

    iget v2, v1, LBa1;->o:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LBa1;->o:I

    move-object/from16 v2, p0

    goto :goto_0

    :cond_0
    new-instance v1, LBa1;

    move-object/from16 v2, p0

    invoke-direct {v1, v2, v0}, LBa1;-><init>(Lva1;LyF;)V

    :goto_0
    iget-object v0, v1, LBa1;->m:Ljava/lang/Object;

    sget-object v3, LTG;->a:LTG;

    iget v4, v1, LBa1;->o:I

    sget-object v5, LTi2;->a:LTi2;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v4, :cond_4

    if-eq v4, v7, :cond_3

    if-ne v4, v6, :cond_2

    iget v2, v1, LBa1;->l:I

    iget v4, v1, LBa1;->k:I

    iget-object v8, v1, LBa1;->j:Llm0;

    iget-object v9, v1, LBa1;->i:Ljava/lang/String;

    iget-object v10, v1, LBa1;->h:Ljava/lang/String;

    iget-object v11, v1, LBa1;->g:Ljava/lang/String;

    iget-object v12, v1, LBa1;->f:Lva1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    move v13, v6

    :cond_1
    move-object v0, v11

    move-object v11, v1

    move-object v1, v0

    move-object v0, v9

    move-object v9, v8

    move-object v8, v0

    move v0, v2

    move-object v2, v12

    goto/16 :goto_6

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    iget v2, v1, LBa1;->l:I

    iget v4, v1, LBa1;->k:I

    iget-object v8, v1, LBa1;->j:Llm0;

    iget-object v9, v1, LBa1;->i:Ljava/lang/String;

    iget-object v10, v1, LBa1;->h:Ljava/lang/String;

    iget-object v11, v1, LBa1;->g:Ljava/lang/String;

    iget-object v12, v1, LBa1;->f:Lva1;

    :try_start_0
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto/16 :goto_4

    :cond_4
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    sget-object v0, Lt81;->a:Lt81;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v0, Lt81;->b:I

    if-gt v7, v0, :cond_5

    move-object/from16 v4, p2

    move-object/from16 v8, p3

    move-object/from16 v9, p4

    move-object v11, v1

    move v12, v7

    move-object/from16 v1, p1

    :goto_1
    move v10, v0

    :try_start_1
    iget-object v0, v2, Lva1;->g:Lvn0;

    iput-object v2, v11, LBa1;->f:Lva1;

    iput-object v1, v11, LBa1;->g:Ljava/lang/String;

    iput-object v4, v11, LBa1;->h:Ljava/lang/String;

    iput-object v8, v11, LBa1;->i:Ljava/lang/String;

    iput-object v9, v11, LBa1;->j:Llm0;

    iput v12, v11, LBa1;->k:I

    iput v10, v11, LBa1;->l:I

    iput v7, v11, LBa1;->o:I

    check-cast v0, LK91;
    :try_end_1
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_1 .. :try_end_1} :catch_2

    move-object/from16 p0, v0

    move-object/from16 p1, v1

    move-object/from16 p2, v4

    move-object/from16 p3, v8

    move-object/from16 p4, v9

    move-object/from16 p5, v11

    :try_start_2
    invoke-virtual/range {p0 .. p5}, LK91;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LAF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/onesignal/common/exceptions/BackendException; {:try_start_2 .. :try_end_2} :catch_1

    if-ne v0, v3, :cond_5

    goto/16 :goto_7

    :cond_5
    :goto_2
    move-object v3, v5

    goto/16 :goto_7

    :catch_1
    move-exception v0

    move-object/from16 v11, p1

    move-object/from16 v4, p2

    move-object/from16 v9, p3

    move-object/from16 v8, p4

    move-object/from16 v1, p5

    :goto_3
    move/from16 v18, v12

    move-object v12, v2

    move v2, v10

    move-object v10, v4

    move/from16 v4, v18

    goto :goto_4

    :catch_2
    move-exception v0

    move-object/from16 v18, v11

    move-object v11, v1

    move-object/from16 v1, v18

    move-object/from16 v18, v9

    move-object v9, v8

    move-object/from16 v8, v18

    goto :goto_3

    :goto_4
    sget-object v13, Lt81;->a:Lt81;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v13, v0, Lcom/onesignal/common/exceptions/BackendException;->a:I

    invoke-static {v13}, Lt81;->a(I)Lt81$a;

    move-result-object v14

    sget-object v15, Lt81$a;->RETRYABLE:Lt81$a;

    if-ne v14, v15, :cond_7

    sget v14, Lt81;->b:I

    if-ge v4, v14, :cond_7

    iget-object v0, v0, Lcom/onesignal/common/exceptions/BackendException;->c:Ljava/lang/Integer;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    int-to-long v14, v0

    const-wide/16 v16, 0x3e8

    mul-long v14, v14, v16

    goto :goto_5

    :cond_6
    const-wide/16 v14, 0x0

    :goto_5
    mul-int/lit16 v0, v4, 0x3a98

    int-to-long v6, v0

    invoke-static {v14, v15, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    const-string v0, " failed (statusCode: "

    const-string v14, "), retrying in "

    const-string v15, "Notification opened confirmation attempt "

    invoke-static {v4, v15, v13, v0, v14}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v13, "ms"

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v13, 0x0

    invoke-static {v0, v13}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object v12, v1, LBa1;->f:Lva1;

    iput-object v11, v1, LBa1;->g:Ljava/lang/String;

    iput-object v10, v1, LBa1;->h:Ljava/lang/String;

    iput-object v9, v1, LBa1;->i:Ljava/lang/String;

    iput-object v8, v1, LBa1;->j:Llm0;

    iput v4, v1, LBa1;->k:I

    iput v2, v1, LBa1;->l:I

    const/4 v13, 0x2

    iput v13, v1, LBa1;->o:I

    invoke-static {v6, v7, v1}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_1

    goto :goto_7

    :goto_6
    if-eq v4, v0, :cond_5

    add-int/lit8 v12, v4, 0x1

    move-object v4, v10

    move v6, v13

    const/4 v7, 0x1

    goto/16 :goto_1

    :cond_7
    throw v0

    :goto_7
    return-object v3
.end method


# virtual methods
.method public final b(Landroid/app/Activity;Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p3, Lxa1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lxa1;

    iget v1, v0, Lxa1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lxa1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lxa1;

    invoke-direct {v0, p0, p3}, Lxa1;-><init>(Lva1;LyF;)V

    :goto_0
    iget-object p3, v0, Lxa1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lxa1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lxa1;->f:LTE1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p3, LTE1;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-boolean v3, p3, LTE1;->a:Z

    new-instance v2, Lya1;

    const/4 v4, 0x0

    invoke-direct {v2, p3, p1, p2, v4}, Lya1;-><init>(LTE1;Landroid/app/Activity;Lorg/json/JSONObject;LyF;)V

    iput-object p3, v0, Lxa1;->f:LTE1;

    iput v3, v0, Lxa1;->i:I

    iget-object p1, p0, Lva1;->j:Ltt;

    iget-object p1, p1, Ltt;->a:Lkt0;

    if-eqz p1, :cond_3

    invoke-virtual {v2, p1, v0}, Lya1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object p1, p3

    :goto_2
    iget-boolean p1, p1, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lorg/json/JSONObject;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lza1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lza1;

    iget v1, v0, Lza1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lza1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lza1;

    invoke-direct {v0, p0, p2}, Lza1;-><init>(Lva1;LyF;)V

    :goto_0
    iget-object p2, v0, Lza1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lza1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lza1;->f:LTE1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LTE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-boolean v3, p2, LTE1;->a:Z

    new-instance v2, LAa1;

    const/4 v4, 0x0

    invoke-direct {v2, p2, p1, v4}, LAa1;-><init>(LTE1;Lorg/json/JSONObject;LyF;)V

    iput-object p2, v0, Lza1;->f:LTE1;

    iput v3, v0, Lza1;->i:I

    iget-object p1, p0, Lva1;->j:Ltt;

    iget-object p1, p1, Ltt;->a:Lkt0;

    if-eqz p1, :cond_3

    invoke-virtual {v2, p1, v0}, LAa1;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_1

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    :goto_1
    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object p1, p2

    :goto_2
    iget-boolean p1, p1, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public final d(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v7, p2

    move-object/from16 v0, p3

    instance-of v2, v0, LEa1;

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, LEa1;

    iget v3, v2, LEa1;->j:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, LEa1;->j:I

    :goto_0
    move-object v8, v2

    goto :goto_1

    :cond_0
    new-instance v2, LEa1;

    invoke-direct {v2, v1, v0}, LEa1;-><init>(Lva1;LyF;)V

    goto :goto_0

    :goto_1
    iget-object v0, v8, LEa1;->h:Ljava/lang/Object;

    sget-object v9, LTG;->a:LTG;

    iget v2, v8, LEa1;->j:I

    const/4 v10, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v10, :cond_1

    iget-object v2, v8, LEa1;->g:Lorg/json/JSONArray;

    iget-object v3, v8, LEa1;->f:Lva1;

    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v0}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, Lva1;->c:LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    invoke-virtual {v0}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    const-string v0, ""

    :cond_3
    move-object v2, v0

    iget-object v0, v1, Lva1;->e:Lip0;

    check-cast v0, Lw22;

    iget-object v0, v0, Lw22;->e:Lq22;

    invoke-virtual {v0}, Lq22;->a()LGo0;

    move-result-object v0

    check-cast v0, Li22;

    invoke-virtual {v0}, Li22;->a()Ljava/lang/String;

    move-result-object v4

    iget-object v0, v1, Lva1;->f:Lnm0;

    check-cast v0, LgT;

    invoke-virtual {v0}, LgT;->a()Llm0;

    move-result-object v5

    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    move-result v11

    const/4 v12, 0x0

    move v13, v12

    :goto_2
    const-string v0, "custom"

    const/4 v14, 0x0

    if-ge v13, v11, :cond_7

    sget-object v3, Lca1;->a:Lca1;

    invoke-virtual {v7, v13}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lorg/json/JSONObject;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v6, :cond_4

    move-object v3, v14

    goto :goto_3

    :cond_4
    invoke-virtual {v6, v0, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lca1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object v3, v0

    :goto_3
    if-nez v3, :cond_5

    goto :goto_4

    :cond_5
    iget-object v0, v1, Lva1;->o:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    goto :goto_4

    :cond_6
    invoke-interface {v0, v3}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    new-instance v0, LFa1;

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, LFa1;-><init>(Lva1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llm0;LyF;)V

    new-instance v3, Lla2;

    sget-object v6, LAe1;->a:LAe1;

    invoke-direct {v3, v6}, Lla2;-><init>(Ljava/lang/Object;)V

    new-instance v6, Lka2;

    sget-object v15, LGa1;->i:LGa1;

    invoke-direct {v6, v0, v14, v15, v14}, Lka2;-><init>(Lkotlin/jvm/functions/Function1;Lte0;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-virtual {v3, v6}, Lla2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_4
    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_7
    sget-object v2, Lta1;->a:Lta1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v1, Lva1;->b:Lkp0;

    invoke-static {v7, v2}, Lta1;->b(Lorg/json/JSONArray;Lkp0;)LN91;

    move-result-object v2

    iget-object v2, v2, LN91;->a:LH91;

    iget-object v3, v2, LH91;->d:Ljava/lang/String;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2}, Lta1;->d(LH91;)Ljava/lang/String;

    move-result-object v2

    iget-object v4, v1, Lva1;->i:LUl0;

    invoke-interface {v4, v3, v2}, LUl0;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v7}, Lorg/json/JSONArray;->length()I

    move-result v2

    if-lez v2, :cond_8

    invoke-virtual {v7, v12}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type org.json.JSONObject"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lorg/json/JSONObject;

    goto :goto_5

    :cond_8
    move-object v2, v14

    :goto_5
    sget-object v3, Lca1;->a:Lca1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez v2, :cond_9

    move-object v2, v14

    goto :goto_6

    :cond_9
    invoke-virtual {v2, v0, v14}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lca1;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object v2, v0

    :goto_6
    iget-object v0, v1, Lva1;->a:LWl0;

    move-object v3, v0

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v3}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_7

    :cond_a
    :try_start_0
    sget-object v0, LHc1;->a:LHc1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static/range {p1 .. p1}, LHc1;->a(Landroid/content/Context;)Z

    move-result v12
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_7

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    move v12, v10

    :goto_7
    if-eqz v12, :cond_c

    sget-object v0, Lmg;->NOTIFICATION_CLICK:Lmg;

    invoke-virtual {v3, v0}, Lcom/onesignal/core/internal/application/impl/a;->h(Lmg;)V

    if-eqz v2, :cond_c

    iget-object v3, v1, Lva1;->d:LMm0;

    check-cast v3, Lnv0;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "InfluenceManager.onDirectInfluenceFromNotification(notificationId: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v5, 0x29

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v14}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v3, v0, v2}, Lnv0;->a(Lmg;Ljava/lang/String;)V

    :cond_c
    :goto_8
    iput-object v1, v8, LEa1;->f:Lva1;

    iput-object v7, v8, LEa1;->g:Lorg/json/JSONArray;

    iput v10, v8, LEa1;->j:I

    move-object/from16 v2, p1

    invoke-virtual {v1, v2, v7, v8}, Lva1;->e(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_d

    return-object v9

    :cond_d
    move-object v3, v1

    move-object v2, v7

    :goto_9
    iget-object v0, v3, Lva1;->m:LF20;

    invoke-virtual {v0}, LF20;->c()Z

    move-result v0

    if-eqz v0, :cond_e

    sget-object v0, Lta1;->a:Lta1;

    iget-object v4, v3, Lva1;->b:Lkp0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v4}, Lta1;->b(Lorg/json/JSONArray;Lkp0;)LN91;

    move-result-object v0

    iget-object v2, v3, Lva1;->m:LF20;

    new-instance v3, LHa1;

    invoke-direct {v3, v0}, LHa1;-><init>(LN91;)V

    invoke-virtual {v2, v3}, LF20;->b(Lkotlin/jvm/functions/Function1;)V

    goto :goto_a

    :cond_e
    iget-object v0, v3, Lva1;->n:LRh;

    invoke-virtual {v0, v2}, LRh;->addLast(Ljava/lang/Object;)V

    :goto_a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final e(Landroid/app/Activity;Lorg/json/JSONArray;LAF;)Ljava/lang/Object;
    .locals 5

    const-string v0, "SDK running startActivity with Intent: "

    instance-of v1, p3, LIa1;

    if-eqz v1, :cond_0

    move-object v1, p3

    check-cast v1, LIa1;

    iget v2, v1, LIa1;->h:I

    const/high16 v3, -0x80000000

    and-int v4, v2, v3

    if-eqz v4, :cond_0

    sub-int/2addr v2, v3

    iput v2, v1, LIa1;->h:I

    goto :goto_0

    :cond_0
    new-instance v1, LIa1;

    invoke-direct {v1, p0, p3}, LIa1;-><init>(Lva1;LyF;)V

    :goto_0
    iget-object p3, v1, LIa1;->f:Ljava/lang/Object;

    sget-object v2, LTG;->a:LTG;

    iget v3, v1, LIa1;->h:I

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    if-ne v3, v4, :cond_1

    :try_start_0
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :catch_2
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    const/4 p3, 0x0

    :try_start_1
    invoke-virtual {p2, p3}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object p2

    sget-object p3, Lzf0;->a:Lzf0;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, p2}, Lzf0;->a(Landroid/app/Activity;Lorg/json/JSONObject;)Lyf0;

    move-result-object p2

    invoke-virtual {p2}, Lyf0;->a()Landroid/content/Intent;

    move-result-object p2

    const/4 p3, 0x0

    if-eqz p2, :cond_3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, LlV0;->a:Lqj0;

    new-instance v3, LJa1;

    invoke-direct {v3, p1, p2, p3}, LJa1;-><init>(Landroid/app/Activity;Landroid/content/Intent;LyF;)V

    iput v4, v1, LIa1;->h:I

    invoke-static {v0, v3, v1}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_4

    return-object v2

    :cond_3
    const-string p1, "SDK not showing an Activity automatically due to it\'s settings."

    invoke-static {p1, p3}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Landroid/content/ActivityNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :goto_1
    const-string p2, "Could not open notification activity."

    invoke-static {p2, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :goto_2
    const-string p2, "No activity found to handle notification open intent."

    invoke-static {p2, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :goto_3
    const-string p2, "Could not parse JSON to open notification activity."

    invoke-static {p2, p1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
