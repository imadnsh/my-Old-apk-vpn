.class public final LM8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, LM8;->a:I

    iput-object p2, p0, LM8;->b:Ljava/lang/Object;

    iput-object p3, p0, LM8;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 5

    iget v0, p0, LM8;->a:I

    const/4 v1, 0x0

    iget-object v2, p0, LM8;->c:Ljava/lang/Object;

    iget-object v3, p0, LM8;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v3, LXt2;

    check-cast v2, Landroid/view/View;

    iget v0, v3, LXt2;->u:I

    add-int/lit8 v0, v0, -0x1

    iput v0, v3, LXt2;->u:I

    if-nez v0, :cond_0

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-static {v2, v1}, Lpn2;->m(Landroid/view/View;LLd1;)V

    invoke-static {v2, v1}, Lxn2;->s(Landroid/view/View;Lnt2;)V

    iget-object v0, v3, LXt2;->v:LXw0;

    invoke-virtual {v2, v0}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    :cond_0
    return-void

    :pswitch_0
    check-cast v3, Lde2;

    check-cast v2, LZd2;

    iget-object v0, v3, Lde2;->i:LlX1;

    invoke-virtual {v0, v2}, LlX1;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_1
    check-cast v3, Lde2;

    check-cast v2, LVd2;

    iget-object v0, v2, LVd2;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUd2;

    if-eqz v0, :cond_1

    iget-object v0, v0, LUd2;->a:LZd2;

    iget-object v1, v3, Lde2;->i:LlX1;

    invoke-virtual {v1, v0}, LlX1;->remove(Ljava/lang/Object;)Z

    :cond_1
    return-void

    :pswitch_2
    check-cast v3, Lde2;

    check-cast v2, Lde2;

    iget-object v0, v3, Lde2;->j:LlX1;

    invoke-virtual {v0, v2}, LlX1;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_3
    check-cast v3, Lk92;

    iget-object v0, v3, Lk92;->c:LlX1;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v2}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void

    :pswitch_4
    check-cast v3, LV31;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LFr1;

    if-eqz v0, :cond_3

    new-instance v4, LEr1;

    invoke-direct {v4, v0}, LEr1;-><init>(LFr1;)V

    check-cast v2, Ls31;

    if-eqz v2, :cond_2

    check-cast v2, Lt31;

    invoke-virtual {v2, v4}, Lt31;->b(LRx0;)Z

    :cond_2
    invoke-interface {v3, v1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_3
    return-void

    :pswitch_5
    check-cast v3, LCM0;

    iget-object v0, v3, LCM0;->c:LP31;

    invoke-virtual {v0, v2}, LP31;->k(Ljava/lang/Object;)V

    return-void

    :pswitch_6
    check-cast v3, Lgv0;

    check-cast v2, Ldv0;

    iget-object v0, v3, Lgv0;->a:LX31;

    invoke-virtual {v0, v2}, LX31;->k(Ljava/lang/Object;)Z

    return-void

    :pswitch_7
    check-cast v3, Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v2, LO8;

    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    return-void

    :pswitch_8
    check-cast v3, Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    check-cast v2, LN8;

    invoke-virtual {v0, v2}, Landroid/content/Context;->unregisterComponentCallbacks(Landroid/content/ComponentCallbacks;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
