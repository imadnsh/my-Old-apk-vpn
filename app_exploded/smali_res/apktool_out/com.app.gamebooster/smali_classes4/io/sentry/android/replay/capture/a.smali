.class public final Lio/sentry/android/replay/capture/a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Lio/sentry/android/replay/capture/c;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lio/sentry/android/replay/capture/c;I)V
    .locals 0

    iput p4, p0, Lio/sentry/android/replay/capture/a;->i:I

    iput-object p1, p0, Lio/sentry/android/replay/capture/a;->j:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    iget v0, p0, Lio/sentry/android/replay/capture/a;->i:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_0

    const-string v1, "replay.screen-at-start"

    iget-object v2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    check-cast v0, Ljava/util/Date;

    iget-object v1, p0, Lio/sentry/android/replay/capture/a;->j:Ljava/lang/Object;

    check-cast v1, Ljava/util/Date;

    iget-object v1, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v1, v1, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v1, :cond_2

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    invoke-static {v2, v3}, Lio/sentry/config/a;->E(J)Ljava/lang/String;

    move-result-object v0

    :goto_0
    const-string v2, "segment.timestamp"

    invoke-virtual {v1, v2, v0}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_1
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/y;

    iget-object v1, p0, Lio/sentry/android/replay/capture/a;->j:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/y;

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    iget-object v1, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v2, v1, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v2, :cond_4

    iget v3, v0, Lio/sentry/android/replay/y;->b:I

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "config.height"

    invoke-virtual {v2, v4, v3}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iget-object v2, v1, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v2, :cond_5

    iget v3, v0, Lio/sentry/android/replay/y;->a:I

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "config.width"

    invoke-virtual {v2, v4, v3}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    iget-object v2, v1, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v2, :cond_6

    iget v3, v0, Lio/sentry/android/replay/y;->e:I

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "config.frame-rate"

    invoke-virtual {v2, v4, v3}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    iget-object v1, v1, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v1, :cond_7

    iget v0, v0, Lio/sentry/android/replay/y;->f:I

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const-string v2, "config.bit-rate"

    invoke-virtual {v1, v2, v0}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_7
    :goto_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_2
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_8

    const-string v1, "replay.flushed"

    iget-object v2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_8
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_3
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_9

    const-string v1, "replay.type"

    iget-object v2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_9
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_4
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_a

    const-string v1, "segment.id"

    iget-object v2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_a
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_5
    iget-object v0, p0, Lio/sentry/android/replay/capture/a;->l:Lio/sentry/android/replay/capture/c;

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v0, :cond_b

    const-string v1, "replay.id"

    iget-object v2, p0, Lio/sentry/android/replay/capture/a;->k:Ljava/lang/Object;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lio/sentry/android/replay/i;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_b
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
