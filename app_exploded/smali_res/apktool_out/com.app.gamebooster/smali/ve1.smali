.class public final Lve1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lep0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lve1$a;
    }
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:Lsm0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lve1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lve1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;Lsm0;)V
    .locals 1

    const-string v0, "applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "featureManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lve1;->a:LWl0;

    iput-object p2, p0, Lve1;->b:Lsm0;

    return-void
.end method

.method public static final a(Lve1;Ljava/lang/String;)V
    .locals 12

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object p0, p0, Lve1;->a:LWl0;

    check-cast p0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p0, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p0}, LY51;->C(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    new-instance p0, Ljava/io/File;

    invoke-direct {p0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p0

    const/4 v6, 0x0

    if-eqz p0, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v2, p0

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v2, :cond_1

    aget-object v7, p0, v5

    invoke-virtual {v7}, Ljava/io/File;->isFile()Z

    move-result v8

    if-eqz v8, :cond_0

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/io/File;

    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    const-string v7, "getName(...)"

    invoke-static {v5, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    const-wide/16 v10, 0x0

    cmp-long v7, v7, v10

    if-lez v7, :cond_2

    goto :goto_2

    :cond_2
    move-object v9, v6

    :goto_2
    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v7

    new-instance v2, LgH;

    invoke-direct {v2, v5, v9, v7, v8}, LgH;-><init>(Ljava/lang/String;Ljava/lang/Long;J)V

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    move-object p0, v6

    :cond_4
    if-nez p0, :cond_5

    sget-object p0, Ls00;->a:Ls00;

    :cond_5
    move-object v2, p0

    sget-object p0, LlH;->a:LlH;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LlH;->b:LmH;

    move-object v0, p1

    invoke-static/range {v0 .. v5}, LlH;->b(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JLmH;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v6}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "OneSignal: Crash storage inventory failed: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0, p1, p0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static final b(Lve1;LAF;)Ljava/lang/Object;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Lwe1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lwe1;

    iget v1, v0, Lwe1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lwe1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lwe1;

    invoke-direct {v0, p0, p1}, Lwe1;-><init>(Lve1;LyF;)V

    :goto_0
    iget-object p1, v0, Lwe1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lwe1;->j:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lwe1;->g:LoS0;

    iget-object v0, v0, Lwe1;->f:Lve1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, p0

    move-object p0, v0

    goto :goto_1

    :catchall_0
    move-exception p1

    move-object v4, p0

    move-object p0, v0

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lve1;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p1, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v2, Lye1;

    invoke-direct {v2, p0}, Lye1;-><init>(Lve1;)V

    invoke-static {p1, v2}, LY51;->m(Landroid/content/Context;Lte0;)LKS0;

    move-result-object p1

    new-instance v2, LU9;

    invoke-direct {v2}, LU9;-><init>()V

    new-instance v4, LYe1;

    new-instance v5, Lxe1;

    invoke-direct {v5, p1}, Lxe1;-><init>(LKS0;)V

    invoke-direct {v4, v2, v5}, LYe1;-><init>(Lkn0;Lte0;)V

    sget-object v5, LBS0;->a:LBS0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v4}, LBS0;->a(Lln0;Lgn0;)LoS0;

    move-result-object v4

    :try_start_1
    new-instance v5, Ld70;

    iget-object v6, p1, LKS0;->u:Lv42;

    invoke-virtual {v6}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-direct {v5, v6}, Ld70;-><init>(Ljava/lang/String;)V

    new-instance v6, LSR0;

    invoke-direct {v6, p1, v4, v5, v2}, LSR0;-><init>(Lln0;Ljn0;Lfn0;Lkn0;)V

    iput-object p0, v0, Lwe1;->f:Lve1;

    iput-object v4, v0, Lwe1;->g:LoS0;

    iput v3, v0, Lwe1;->j:I

    invoke-virtual {v6, v0}, LSR0;->d(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lve1;->c(Ljn0;)V

    sget-object p0, LTi2;->a:LTi2;

    return-object p0

    :catchall_1
    move-exception p1

    :goto_2
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lve1;->c(Ljn0;)V

    throw p1
.end method

.method public static c(Ljn0;)V
    .locals 2

    :try_start_0
    check-cast p0, LoS0;

    invoke-virtual {p0}, LoS0;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OneSignal: Crash uploader telemetry failed to shut down: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0, v0, p0}, LGD0;->u(Ljava/lang/Throwable;Ljava/lang/StringBuilder;Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public final start()V
    .locals 3

    sget-object v0, Lid1;->a:Lid1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-boolean v0, Lid1;->b:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    sget-object v0, LAe1;->a:LAe1;

    new-instance v1, Lze1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lze1;-><init>(Lve1;LyF;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LAe1;->b(Lkotlin/jvm/functions/Function1;)LzZ1;

    return-void
.end method
