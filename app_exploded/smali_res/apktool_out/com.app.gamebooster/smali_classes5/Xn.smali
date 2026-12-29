.class public final LXn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lld1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lfo;


# direct methods
.method public synthetic constructor <init>(Lfo;I)V
    .locals 0

    iput p2, p0, LXn;->a:I

    iput-object p1, p0, LXn;->b:Lfo;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 9

    iget v0, p0, LXn;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    iget-object v0, p0, LXn;->b:Lfo;

    invoke-virtual {v0, p1}, Lfo;->h(I)V

    invoke-virtual {v0}, Lfo;->dismiss()V

    iget-object p1, v0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->u:Lu31;

    if-nez v0, :cond_0

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->u:Lu31;

    :cond_0
    iget-object p1, p1, Lpo;->u:Lu31;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_1
    return-void

    :pswitch_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, p0, LXn;->b:Lfo;

    invoke-virtual {p1}, Lfo;->j()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lfo;->l()V

    goto :goto_2

    :cond_2
    iget-object v0, p1, Lfo;->b:Lpo;

    iget-object v1, v0, Lpo;->h:Ljava/lang/String;

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, v0, Lpo;->c:Llo;

    if-eqz v0, :cond_5

    iget-object v1, v0, Llo;->d:Ljava/lang/CharSequence;

    if-eqz v1, :cond_4

    goto :goto_0

    :cond_4
    const-string v1, ""

    goto :goto_0

    :cond_5
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_6

    goto :goto_1

    :cond_6
    const v0, 0x7f1300ba

    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v1

    :goto_1
    const/16 v0, 0xd

    invoke-virtual {p1, v0, v1}, Lfo;->m(ILjava/lang/CharSequence;)V

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lfo;->h(I)V

    :goto_2
    iget-object p1, p1, Lfo;->b:Lpo;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lpo;->e(Z)V

    :cond_7
    return-void

    :pswitch_1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_c

    iget-object p1, p0, LXn;->b:Lfo;

    invoke-virtual {p1}, Lfo;->k()Z

    move-result v0

    if-eqz v0, :cond_8

    const v0, 0x7f130109

    invoke-virtual {p1, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lfo;->p(Ljava/lang/CharSequence;)V

    :cond_8
    iget-object v0, p1, Lfo;->b:Lpo;

    iget-boolean v1, v0, Lpo;->k:Z

    if-nez v1, :cond_9

    const-string v0, "BiometricFragment"

    const-string v1, "Failure not sent to client. Client is not awaiting a result."

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_4

    :cond_9
    iget-object v0, v0, Lpo;->a:Ljava/util/concurrent/Executor;

    if-eqz v0, :cond_a

    goto :goto_3

    :cond_a
    new-instance v0, Lco;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lco;-><init>(I)V

    :goto_3
    new-instance v1, LWn;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LWn;-><init>(Lfo;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :goto_4
    iget-object p1, p1, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->r:Lu31;

    if-nez v0, :cond_b

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->r:Lu31;

    :cond_b
    iget-object p1, p1, Lpo;->r:Lu31;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_c
    return-void

    :pswitch_2
    check-cast p1, Ljava/lang/CharSequence;

    if-eqz p1, :cond_e

    iget-object v0, p0, LXn;->b:Lfo;

    invoke-virtual {v0}, Lfo;->k()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-virtual {v0, p1}, Lfo;->p(Ljava/lang/CharSequence;)V

    :cond_d
    iget-object p1, v0, Lfo;->b:Lpo;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lpo;->b(LUn;)V

    :cond_e
    return-void

    :pswitch_3
    check-cast p1, LUn;

    if-eqz p1, :cond_1e

    iget v0, p1, LUn;->a:I

    iget-object p1, p1, LUn;->b:Ljava/lang/CharSequence;

    packed-switch v0, :pswitch_data_1

    :pswitch_4
    const/16 v0, 0x8

    :pswitch_5
    iget-object v1, p0, LXn;->b:Lfo;

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v2

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1d

    const/4 v5, 0x0

    if-ge v3, v4, :cond_11

    const/4 v4, 0x7

    if-eq v0, v4, :cond_f

    const/16 v4, 0x9

    if-ne v0, v4, :cond_11

    :cond_f
    if-eqz v2, :cond_11

    invoke-static {v2}, LXG0;->a(Landroid/content/Context;)Landroid/app/KeyguardManager;

    move-result-object v2

    if-nez v2, :cond_10

    move v2, v5

    goto :goto_5

    :cond_10
    invoke-static {v2}, LXG0;->b(Landroid/app/KeyguardManager;)Z

    move-result v2

    :goto_5
    if-eqz v2, :cond_11

    iget-object v2, v1, Lfo;->b:Lpo;

    invoke-virtual {v2}, Lpo;->a()I

    move-result v2

    invoke-static {v2}, LFB1;->m0(I)Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-virtual {v1}, Lfo;->l()V

    goto/16 :goto_d

    :cond_11
    invoke-virtual {v1}, Lfo;->k()Z

    move-result v2

    if-eqz v2, :cond_1c

    if-eqz p1, :cond_12

    goto :goto_6

    :cond_12
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {v0, p1}, LYI;->m(ILandroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    :goto_6
    const/4 v2, 0x5

    if-ne v0, v2, :cond_15

    iget-object v2, v1, Lfo;->b:Lpo;

    iget v2, v2, Lpo;->i:I

    if-eqz v2, :cond_13

    const/4 v3, 0x3

    if-ne v2, v3, :cond_14

    :cond_13
    invoke-virtual {v1, v0, p1}, Lfo;->n(ILjava/lang/CharSequence;)V

    :cond_14
    invoke-virtual {v1}, Lfo;->dismiss()V

    goto/16 :goto_d

    :cond_15
    iget-object v2, v1, Lfo;->b:Lpo;

    iget-boolean v2, v2, Lpo;->t:Z

    const/4 v4, 0x1

    if-eqz v2, :cond_16

    invoke-virtual {v1, v0, p1}, Lfo;->m(ILjava/lang/CharSequence;)V

    goto :goto_b

    :cond_16
    invoke-virtual {v1, p1}, Lfo;->p(Ljava/lang/CharSequence;)V

    iget-object v2, v1, Lfo;->a:Landroid/os/Handler;

    new-instance v6, LVn;

    const/4 v7, 0x1

    invoke-direct {v6, v1, v0, p1, v7}, LVn;-><init>(Lfo;ILjava/lang/CharSequence;I)V

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_1b

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const/16 v7, 0x1c

    if-eq v3, v7, :cond_18

    :cond_17
    :goto_7
    move p1, v5

    goto :goto_9

    :cond_18
    if-nez v0, :cond_19

    goto :goto_7

    :cond_19
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const v3, 0x7f030006

    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object p1

    array-length v3, p1

    move v7, v5

    :goto_8
    if-ge v7, v3, :cond_17

    aget-object v8, p1, v7

    invoke-virtual {v0, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_1a

    move p1, v4

    goto :goto_9

    :cond_1a
    add-int/lit8 v7, v7, 0x1

    goto :goto_8

    :goto_9
    if-eqz p1, :cond_1b

    goto :goto_a

    :cond_1b
    const/16 v5, 0x7d0

    :goto_a
    int-to-long v7, v5

    invoke-virtual {v2, v6, v7, v8}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :goto_b
    iget-object p1, v1, Lfo;->b:Lpo;

    iput-boolean v4, p1, Lpo;->t:Z

    goto :goto_d

    :cond_1c
    if-eqz p1, :cond_1d

    goto :goto_c

    :cond_1d
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f1300ba

    invoke-virtual {v1, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_c
    invoke-virtual {v1, v0, p1}, Lfo;->m(ILjava/lang/CharSequence;)V

    :goto_d
    iget-object p1, v1, Lfo;->b:Lpo;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lpo;->b(LUn;)V

    :cond_1e
    return-void

    :pswitch_6
    check-cast p1, Ljo;

    if-eqz p1, :cond_20

    iget-object v0, p0, LXn;->b:Lfo;

    invoke-virtual {v0, p1}, Lfo;->o(Ljo;)V

    iget-object p1, v0, Lfo;->b:Lpo;

    iget-object v0, p1, Lpo;->o:Lu31;

    if-nez v0, :cond_1f

    new-instance v0, Lu31;

    invoke-direct {v0}, LSP0;-><init>()V

    iput-object v0, p1, Lpo;->o:Lu31;

    :cond_1f
    iget-object p1, p1, Lpo;->o:Lu31;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lpo;->f(Lu31;Ljava/lang/Object;)V

    :cond_20
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch
.end method
