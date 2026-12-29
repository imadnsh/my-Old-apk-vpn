.class public final synthetic LNN0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;I)V
    .locals 0

    iput p4, p0, LNN0;->a:I

    iput-object p1, p0, LNN0;->b:Ljava/lang/Object;

    iput-object p2, p0, LNN0;->c:Ljava/io/Serializable;

    iput-object p3, p0, LNN0;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 9

    iget p1, p0, LNN0;->a:I

    packed-switch p1, :pswitch_data_0

    iget-object p1, p0, LNN0;->b:Ljava/lang/Object;

    check-cast p1, LtZ0;

    iget-object v0, p0, LNN0;->c:Ljava/io/Serializable;

    check-cast v0, LFN0;

    iget-object v1, p0, LNN0;->d:Ljava/lang/Object;

    check-cast v1, LJZ0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, p1, LtZ0;->a:Ljava/lang/Runnable;

    iget-object v3, p1, LtZ0;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    sget-object v4, LEN0;->Companion:LCN0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    const/4 v5, 0x0

    const/4 v6, 0x4

    const/4 v7, 0x3

    const/4 v8, 0x2

    if-eq v4, v8, :cond_2

    if-eq v4, v7, :cond_1

    if-eq v4, v6, :cond_0

    move-object v4, v5

    goto :goto_0

    :cond_0
    sget-object v4, LEN0;->ON_RESUME:LEN0;

    goto :goto_0

    :cond_1
    sget-object v4, LEN0;->ON_START:LEN0;

    goto :goto_0

    :cond_2
    sget-object v4, LEN0;->ON_CREATE:LEN0;

    :goto_0
    if-ne p2, v4, :cond_3

    invoke-virtual {v3, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    goto :goto_2

    :cond_3
    sget-object v4, LEN0;->ON_DESTROY:LEN0;

    if-ne p2, v4, :cond_4

    invoke-virtual {p1, v1}, LtZ0;->b(LJZ0;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    if-eq p1, v8, :cond_7

    if-eq p1, v7, :cond_6

    if-eq p1, v6, :cond_5

    goto :goto_1

    :cond_5
    sget-object v5, LEN0;->ON_PAUSE:LEN0;

    goto :goto_1

    :cond_6
    sget-object v5, LEN0;->ON_STOP:LEN0;

    goto :goto_1

    :cond_7
    move-object v5, v4

    :goto_1
    if-ne p2, v5, :cond_8

    invoke-virtual {v3, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    :cond_8
    :goto_2
    return-void

    :pswitch_0
    iget-object p1, p0, LNN0;->b:Ljava/lang/Object;

    check-cast p1, LfO0;

    iget-object v0, p0, LNN0;->c:Ljava/io/Serializable;

    check-cast v0, LYE1;

    iget-object v1, p0, LNN0;->d:Ljava/lang/Object;

    check-cast v1, Lkotlin/jvm/functions/Function1;

    sget-object v2, LON0;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v2, p2

    const/4 v2, 0x1

    if-eq p2, v2, :cond_b

    const/4 p1, 0x2

    if-eq p2, p1, :cond_9

    goto :goto_3

    :cond_9
    iget-object p1, v0, LYE1;->a:Ljava/lang/Object;

    check-cast p1, LgO0;

    if-eqz p1, :cond_a

    invoke-interface {p1}, LgO0;->runStopOrDisposeEffect()V

    :cond_a
    const/4 p1, 0x0

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    goto :goto_3

    :cond_b
    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, v0, LYE1;->a:Ljava/lang/Object;

    :goto_3
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
