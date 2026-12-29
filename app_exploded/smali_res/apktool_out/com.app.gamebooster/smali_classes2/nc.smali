.class public final Lnc;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:J

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/Object;Ljava/io/Serializable;I)V
    .locals 0

    .line 1
    iput p5, p0, Lnc;->i:I

    iput-wide p1, p0, Lnc;->j:J

    iput-object p3, p0, Lnc;->k:Ljava/lang/Object;

    iput-object p4, p0, Lnc;->l:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lpc;Leo1;J)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lnc;->i:I

    .line 2
    iput-object p1, p0, Lnc;->k:Ljava/lang/Object;

    iput-object p2, p0, Lnc;->l:Ljava/lang/Object;

    iput-wide p3, p0, Lnc;->j:J

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lnc;->i:I

    const/4 v1, 0x1

    const-string v2, "it"

    iget-object v3, p0, Lnc;->l:Ljava/lang/Object;

    iget-wide v4, p0, Lnc;->j:J

    iget-object v6, p0, Lnc;->k:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast p1, Lio/sentry/android/replay/capture/h;

    check-cast v6, Lio/sentry/android/replay/capture/e;

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iget-object v0, p1, Lio/sentry/W2;->u:Ljava/util/Date;

    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    cmp-long v0, v7, v4

    if-gez v0, :cond_2

    invoke-virtual {v6}, Lio/sentry/android/replay/capture/c;->i()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {v6, v0}, Lio/sentry/android/replay/capture/c;->k(I)V

    iget-object p1, p1, Lio/sentry/W2;->p:Ljava/io/File;

    const-string v0, "Failed to delete replay segment: %s"

    iget-object v2, v6, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v4, v5, v0, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v4

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v2, v5, v4, v0, p1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    :goto_0
    check-cast v3, LTE1;

    iput-boolean v1, v3, LTE1;->a:Z

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_1

    :cond_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_1
    return-object p1

    :pswitch_0
    check-cast p1, Lio/sentry/android/replay/j;

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v0, p1, Lio/sentry/android/replay/j;->b:J

    cmp-long v0, v0, v4

    if-gez v0, :cond_3

    check-cast v6, Lio/sentry/android/replay/i;

    iget-object p1, p1, Lio/sentry/android/replay/j;->a:Ljava/io/File;

    invoke-virtual {v6, p1}, Lio/sentry/android/replay/i;->e(Ljava/io/File;)V

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_2

    :cond_3
    check-cast v3, LYE1;

    iget-object v0, v3, LYE1;->a:Ljava/lang/Object;

    if-nez v0, :cond_4

    iget-object p1, p1, Lio/sentry/android/replay/j;->c:Ljava/lang/String;

    iput-object p1, v3, LYE1;->a:Ljava/lang/Object;

    :cond_4
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :goto_2
    return-object p1

    :pswitch_1
    check-cast p1, Ldo1;

    check-cast v6, Lpc;

    iget-object v0, v6, Lpc;->d:Lqc;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v3, Leo1;

    iget v0, v3, Leo1;->a:I

    iget v2, v3, Leo1;->b:I

    int-to-long v6, v0

    const/16 v0, 0x20

    shl-long/2addr v6, v0

    int-to-long v8, v2

    const-wide v10, 0xffffffffL

    and-long/2addr v8, v10

    or-long/2addr v6, v8

    sget-object v2, LbJ0;->a:LbJ0;

    shr-long v8, v4, v0

    long-to-int v2, v8

    shr-long v8, v6, v0

    long-to-int v8, v8

    sub-int/2addr v2, v8

    int-to-float v2, v2

    const/high16 v8, 0x40000000    # 2.0f

    div-float/2addr v2, v8

    and-long/2addr v4, v10

    long-to-int v4, v4

    and-long v5, v6, v10

    long-to-int v5, v5

    sub-int/2addr v4, v5

    int-to-float v4, v4

    div-float/2addr v4, v8

    sget-object v5, LbJ0;->a:LbJ0;

    int-to-float v1, v1

    const/high16 v5, -0x40800000    # -1.0f

    add-float v6, v1, v5

    mul-float/2addr v6, v2

    add-float/2addr v1, v5

    mul-float/2addr v1, v4

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    int-to-long v4, v2

    shl-long/2addr v4, v0

    int-to-long v0, v1

    and-long/2addr v0, v10

    or-long/2addr v0, v4

    invoke-static {p1, v3, v0, v1}, Ldo1;->o(Ldo1;Leo1;J)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
