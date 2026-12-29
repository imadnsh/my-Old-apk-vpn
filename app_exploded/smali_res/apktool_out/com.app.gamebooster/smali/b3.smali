.class public final Lb3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LXN0;LNN0;LYE1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lb3;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lb3;->c:Ljava/lang/Object;

    iput-object p2, p0, Lb3;->b:Ljava/lang/Object;

    iput-object p3, p0, Lb3;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Lb3;->a:I

    iput-object p1, p0, Lb3;->b:Ljava/lang/Object;

    iput-object p2, p0, Lb3;->c:Ljava/lang/Object;

    iput-object p3, p0, Lb3;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 4

    iget v0, p0, Lb3;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lb3;->b:Ljava/lang/Object;

    check-cast v0, LrL1;

    iget-object v1, v0, LrL1;->b:LO31;

    iget-object v2, p0, Lb3;->c:Ljava/lang/Object;

    invoke-virtual {v1, v2}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Lb3;->d:Ljava/lang/Object;

    check-cast v3, LwL1;

    if-ne v1, v3, :cond_1

    iget-object v0, v0, LrL1;->a:Ljava/util/Map;

    invoke-virtual {v3}, LwL1;->d()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lb3;->c:Ljava/lang/Object;

    check-cast v0, LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    iget-object v1, p0, Lb3;->b:Ljava/lang/Object;

    check-cast v1, LNN0;

    invoke-virtual {v0, v1}, LHN0;->b(LWN0;)V

    iget-object v0, p0, Lb3;->d:Ljava/lang/Object;

    check-cast v0, LYE1;

    iget-object v0, v0, LYE1;->a:Ljava/lang/Object;

    check-cast v0, LgO0;

    if-eqz v0, :cond_2

    invoke-interface {v0}, LgO0;->runStopOrDisposeEffect()V

    :cond_2
    return-void

    :pswitch_1
    iget-object v0, p0, Lb3;->b:Ljava/lang/Object;

    check-cast v0, LlX1;

    iget-object v1, p0, Lb3;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, LlX1;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lb3;->d:Ljava/lang/Object;

    check-cast v0, Lqc;

    iget-object v0, v0, Lqc;->c:LO31;

    invoke-virtual {v0, v1}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :pswitch_2
    iget-object v0, p0, Lb3;->b:Ljava/lang/Object;

    check-cast v0, Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    iget-object v0, p0, Lb3;->c:Ljava/lang/Object;

    check-cast v0, LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    iget-object v1, p0, Lb3;->d:Ljava/lang/Object;

    check-cast v1, La3;

    invoke-virtual {v0, v1}, LHN0;->b(LWN0;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
