.class public final LMa1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHn0;


# instance fields
.field public final a:LPn0;

.field public final b:LWl0;

.field public final c:LSn0;


# direct methods
.method public constructor <init>(LPn0;LWl0;LSn0;)V
    .locals 1

    const-string v0, "_dataController"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationSummaryManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LMa1;->a:LPn0;

    iput-object p2, p0, LMa1;->b:LWl0;

    iput-object p3, p0, LMa1;->c:LSn0;

    return-void
.end method


# virtual methods
.method public final a(ILAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, LKa1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LKa1;

    iget v1, v0, LKa1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LKa1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LKa1;

    invoke-direct {v0, p0, p2}, LKa1;-><init>(LMa1;LyF;)V

    :goto_0
    iget-object p2, v0, LKa1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LKa1;->j:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x3

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    const/4 p1, 0x2

    if-eq v2, p1, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget p1, v0, LKa1;->g:I

    iget-object v2, v0, LKa1;->f:LMa1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_3

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iput-object p0, v0, LKa1;->f:LMa1;

    iput p1, v0, LKa1;->g:I

    iput v5, v0, LKa1;->j:I

    invoke-virtual {p0, p1, v0}, LMa1;->b(ILAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v1, :cond_5

    goto :goto_2

    :catchall_0
    move-object v2, p0

    :catchall_1
    iget-object p2, v2, LMa1;->a:LPn0;

    sget-object v2, LGn0;->a:LGn0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v2, LGn0;->b:I

    const/4 v5, 0x0

    iput-object v5, v0, LKa1;->f:LMa1;

    iput v4, v0, LKa1;->j:I

    check-cast p2, Lrb1;

    sget-object v4, LJU;->a:LAP;

    sget-object v4, LIO;->b:LIO;

    new-instance v6, Ltb1;

    invoke-direct {v6, v2, p2, p1, v5}, Ltb1;-><init>(ILrb1;ILyF;)V

    invoke-static {v4, v6, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v3

    :goto_1
    if-ne p1, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    :goto_3
    return-object v3
.end method

.method public final b(ILAF;)Ljava/lang/Object;
    .locals 12

    instance-of v0, p2, LLa1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LLa1;

    iget v1, v0, LLa1;->l:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LLa1;->l:I

    goto :goto_0

    :cond_0
    new-instance v0, LLa1;

    invoke-direct {v0, p0, p2}, LLa1;-><init>(LMa1;LyF;)V

    :goto_0
    iget-object p2, v0, LLa1;->j:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LLa1;->l:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget p1, v0, LLa1;->i:I

    iget-object v2, v0, LLa1;->g:Ljava/util/Iterator;

    iget-object v5, v0, LLa1;->f:LMa1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget p1, v0, LLa1;->i:I

    iget-object v2, v0, LLa1;->h:Ljava/lang/Integer;

    iget-object v5, v0, LLa1;->g:Ljava/util/Iterator;

    iget-object v6, v0, LLa1;->f:LMa1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, Lta1;->a:Lta1;

    iget-object v2, p0, LMa1;->b:LWl0;

    check-cast v2, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v2, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object p2

    array-length v2, p2

    sget-object v5, LGn0;->a:LGn0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v5, LGn0;->b:I

    sub-int/2addr v2, v5

    add-int/2addr v2, p1

    if-ge v2, v4, :cond_4

    goto/16 :goto_7

    :cond_4
    new-instance p1, Ljava/util/TreeMap;

    invoke-direct {p1}, Ljava/util/TreeMap;-><init>()V

    array-length v5, p2

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_6

    aget-object v7, p2, v6

    sget-object v8, Lta1;->a:Lta1;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v7}, Lta1;->g(Landroid/service/notification/StatusBarNotification;)Z

    move-result v8

    if-nez v8, :cond_5

    invoke-virtual {v7}, Landroid/service/notification/StatusBarNotification;->getNotification()Landroid/app/Notification;

    move-result-object v8

    iget-wide v8, v8, Landroid/app/Notification;->when:J

    new-instance v10, Ljava/lang/Long;

    invoke-direct {v10, v8, v9}, Ljava/lang/Long;-><init>(J)V

    invoke-virtual {v7}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v7

    new-instance v8, Ljava/lang/Integer;

    invoke-direct {v8, v7}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {p1, v10, v8}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_6
    invoke-virtual {p1}, Ljava/util/TreeMap;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object p2, p0

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    iget-object v6, p2, LMa1;->a:LPn0;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v7

    iput-object p2, v0, LLa1;->f:LMa1;

    iput-object p1, v0, LLa1;->g:Ljava/util/Iterator;

    iput-object v5, v0, LLa1;->h:Ljava/lang/Integer;

    iput v2, v0, LLa1;->i:I

    iput v4, v0, LLa1;->l:I

    check-cast v6, Lrb1;

    invoke-virtual {v6, v7, v4, v0}, Lrb1;->h(IZLAF;)Ljava/lang/Object;

    move-result-object v6

    if-ne v6, v1, :cond_7

    goto :goto_4

    :cond_7
    move-object v11, v5

    move-object v5, p1

    move p1, v2

    move-object v2, v11

    move-object v11, v6

    move-object v6, p2

    move-object p2, v11

    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    if-eqz p2, :cond_9

    iget-object p2, v6, LMa1;->c:LSn0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput-object v6, v0, LLa1;->f:LMa1;

    iput-object v5, v0, LLa1;->g:Ljava/util/Iterator;

    const/4 v7, 0x0

    iput-object v7, v0, LLa1;->h:Ljava/lang/Integer;

    iput p1, v0, LLa1;->i:I

    iput v3, v0, LLa1;->l:I

    check-cast p2, Ldc1;

    invoke-virtual {p2, v2, v0}, Ldc1;->d(ILAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_8

    :goto_4
    return-object v1

    :cond_8
    move-object v2, v5

    move-object v5, v6

    :goto_5
    move-object p2, v5

    goto :goto_6

    :cond_9
    move-object v2, v5

    move-object p2, v6

    :goto_6
    add-int/lit8 p1, p1, -0x1

    if-gtz p1, :cond_a

    goto :goto_7

    :cond_a
    move-object v11, v2

    move v2, p1

    move-object p1, v11

    goto :goto_2

    :cond_b
    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
