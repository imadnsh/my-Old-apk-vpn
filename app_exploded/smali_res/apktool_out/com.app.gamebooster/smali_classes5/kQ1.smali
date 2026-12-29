.class public final synthetic LkQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/I1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LX51;


# direct methods
.method public synthetic constructor <init>(LX51;I)V
    .locals 0

    iput p2, p0, LkQ1;->a:I

    iput-object p1, p0, LkQ1;->b:LX51;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final h(Lio/sentry/f0;)V
    .locals 3

    iget v0, p0, LkQ1;->a:I

    packed-switch v0, :pswitch_data_0

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LkQ1;->b:LX51;

    check-cast v0, LW51;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "async"

    const-string v2, "native_init.mode"

    invoke-interface {p1, v2, v1}, Lio/sentry/f0;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v0, LW51;->a:Ljava/lang/Throwable;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "native-init-failed"

    filled-new-array {v1, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/sentry/f0;->i(Ljava/util/List;)V

    return-void

    :pswitch_0
    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LkQ1;->b:LX51;

    check-cast v0, LV51;

    iget-object v1, v0, LV51;->a:Ljava/lang/String;

    const-string v2, "native_init.caller"

    invoke-interface {p1, v2, v1}, Lio/sentry/f0;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-boolean v1, v0, LV51;->c:Z

    invoke-static {v1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v1

    const-string v2, "native_init.main_thread"

    invoke-interface {p1, v2, v1}, Lio/sentry/f0;->m(Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v0, v0, LV51;->b:J

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    const-string v1, "native_init.waited_ms"

    invoke-interface {p1, v1, v0}, Lio/sentry/f0;->q(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "native-init-gate-timeout"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v0}, Lio/sentry/f0;->i(Ljava/util/List;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
