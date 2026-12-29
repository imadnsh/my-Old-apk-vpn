.class public final synthetic Ln40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    iput p2, p0, Ln40;->a:I

    iput-object p1, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Ln40;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, LTW1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOW1;

    sget-object v0, LVW1;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, LVW1;->d:LTW1;

    invoke-virtual {p1}, LOW1;->g()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LTW1;->j(J)LTW1;

    move-result-object v1

    sput-object v1, LVW1;->d:LTW1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1

    :pswitch_1
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, LPU;

    const-string v1, "$this$DisposableEffect"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LL8;

    const/16 v1, 0x9

    invoke-direct {p1, v0, v1}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :pswitch_2
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, Lcx0;

    const-string v1, "offset"

    iput-object v1, p1, Lcx0;->a:Ljava/lang/String;

    iget-object p1, p1, Lcx0;->c:Loi;

    invoke-virtual {p1, v0, v1}, Loi;->c(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    new-instance v1, LPi1;

    invoke-direct {v1, p1}, LPi1;-><init>(I)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    new-instance v1, LLi1;

    invoke-direct {v1, p1}, LLi1;-><init>(I)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    iget-object v0, p0, Ln40;->b:Lkotlin/jvm/functions/Function1;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    new-instance v1, LFi1;

    invoke-direct {v1, p1}, LFi1;-><init>(Z)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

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
