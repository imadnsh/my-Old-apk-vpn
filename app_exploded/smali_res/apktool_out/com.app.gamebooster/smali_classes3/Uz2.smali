.class public final synthetic LUz2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LUz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUz2;->c:Ljava/lang/Object;

    iput-wide p2, p0, LUz2;->b:J

    iput-object p4, p0, LUz2;->d:Ljava/lang/Object;

    iput-object p5, p0, LUz2;->e:Ljava/lang/Object;

    iput-object p6, p0, LUz2;->f:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lio/sentry/android/replay/capture/m;JLio/sentry/protocol/w;Lio/sentry/android/replay/y;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LUz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUz2;->c:Ljava/lang/Object;

    iput-wide p2, p0, LUz2;->b:J

    iput-object p4, p0, LUz2;->d:Ljava/lang/Object;

    iput-object p5, p0, LUz2;->e:Ljava/lang/Object;

    check-cast p6, LEI0;

    iput-object p6, p0, LUz2;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget v0, p0, LUz2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LUz2;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/replay/capture/m;

    iget-object v0, p0, LUz2;->d:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lio/sentry/protocol/w;

    iget-object v0, p0, LUz2;->e:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/y;

    iget-object v2, p0, LUz2;->f:Ljava/lang/Object;

    move-object v11, v2

    check-cast v11, LEI0;

    iget-object v2, v1, Lio/sentry/android/replay/capture/c;->j:Lio/sentry/android/replay/capture/b;

    sget-object v3, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v4, 0x1

    aget-object v3, v3, v4

    invoke-virtual {v2, v1, v3}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Ljava/util/Date;

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    iget-wide v6, p0, LUz2;->b:J

    sub-long v2, v6, v2

    invoke-virtual {v1}, Lio/sentry/android/replay/capture/c;->i()I

    move-result v6

    iget v7, v0, Lio/sentry/android/replay/y;->b:I

    iget v8, v0, Lio/sentry/android/replay/y;->a:I

    iget v9, v0, Lio/sentry/android/replay/y;->e:I

    iget v10, v0, Lio/sentry/android/replay/y;->f:I

    invoke-static/range {v1 .. v10}, Lio/sentry/android/replay/capture/c;->g(Lio/sentry/android/replay/capture/c;JLjava/util/Date;Lio/sentry/protocol/w;IIIII)Lio/sentry/android/replay/capture/j;

    move-result-object v0

    invoke-interface {v11, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, LUz2;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/ironsource/i2;

    iget-object v0, p0, LUz2;->d:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/util/List;

    iget-object v0, p0, LUz2;->e:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/util/List;

    iget-object v0, p0, LUz2;->f:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lcom/ironsource/i2$d;

    iget-wide v2, p0, LUz2;->b:J

    invoke-static/range {v1 .. v6}, Lcom/ironsource/i2$c;->b(Lcom/ironsource/i2;JLjava/util/List;Ljava/util/List;Lcom/ironsource/i2$d;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
