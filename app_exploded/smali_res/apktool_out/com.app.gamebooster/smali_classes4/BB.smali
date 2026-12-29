.class public final synthetic LBB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJe0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LBB;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, LBB;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Landroid/content/Context;

    check-cast p2, Landroid/content/pm/ResolveInfo;

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    check-cast p4, Ljava/lang/CharSequence;

    check-cast p5, Lv92;

    iget-wide v0, p5, Lv92;->a:J

    invoke-static {v0, v1}, Lv92;->f(J)I

    move-result p5

    invoke-static {v0, v1}, Lv92;->e(J)I

    move-result v0

    invoke-interface {p4, p5, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p4

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p4

    new-instance p5, Landroid/content/Intent;

    invoke-direct {p5}, Landroid/content/Intent;-><init>()V

    const-string v0, "android.intent.action.PROCESS_TEXT"

    invoke-virtual {p5, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p5

    const-string v0, "text/plain"

    invoke-virtual {p5, v0}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p5

    const-string v0, "android.intent.extra.PROCESS_TEXT_READONLY"

    invoke-virtual {p5, v0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object p3

    iget-object p2, p2, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    iget-object p5, p2, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    iget-object p2, p2, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    invoke-virtual {p3, p5, p2}, Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p2

    const-string p3, "android.intent.extra.PROCESS_TEXT"

    invoke-virtual {p2, p3, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p1, p2}, LBB;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, Lq72;

    check-cast p2, Lc72;

    check-cast p3, Lte0;

    check-cast p4, LXB;

    check-cast p5, Ljava/lang/Integer;

    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    move-result p5

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p5, 0x8

    if-nez v0, :cond_0

    move-object v0, p4

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    move-object v0, p4

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, p5

    goto :goto_2

    :cond_2
    move v0, p5

    :goto_2
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_5

    and-int/lit8 v1, p5, 0x40

    if-nez v1, :cond_3

    move-object v1, p4

    check-cast v1, LfC;

    invoke-virtual {v1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_3
    move-object v1, p4

    check-cast v1, LfC;

    invoke-virtual {v1, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    if-eqz v1, :cond_4

    const/16 v1, 0x20

    goto :goto_4

    :cond_4
    const/16 v1, 0x10

    :goto_4
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 p5, p5, 0x180

    if-nez p5, :cond_7

    move-object p5, p4

    check-cast p5, LfC;

    invoke-virtual {p5, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_6

    const/16 p5, 0x100

    goto :goto_5

    :cond_6
    const/16 p5, 0x80

    :goto_5
    or-int/2addr v0, p5

    :cond_7
    and-int/lit16 p5, v0, 0x493

    const/16 v1, 0x492

    if-eq p5, v1, :cond_8

    const/4 p5, 0x1

    goto :goto_6

    :cond_8
    const/4 p5, 0x0

    :goto_6
    and-int/lit8 v1, v0, 0x1

    check-cast p4, LfC;

    invoke-virtual {p4, v1, p5}, LfC;->O(IZ)Z

    move-result p5

    if-eqz p5, :cond_9

    and-int/lit16 p5, v0, 0x3fe

    invoke-static {p1, p2, p3, p4, p5}, LWP;->c(Lq72;Lc72;Lte0;LXB;I)V

    goto :goto_7

    :cond_9
    invoke-virtual {p4}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    check-cast p1, Lq72;

    check-cast p2, Lc72;

    check-cast p3, Lte0;

    check-cast p4, LXB;

    check-cast p5, Ljava/lang/Integer;

    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    move-result p5

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_c

    and-int/lit8 v0, p5, 0x8

    if-nez v0, :cond_a

    move-object v0, p4

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_8

    :cond_a
    move-object v0, p4

    check-cast v0, LfC;

    invoke-virtual {v0, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_8
    if-eqz v0, :cond_b

    const/4 v0, 0x4

    goto :goto_9

    :cond_b
    const/4 v0, 0x2

    :goto_9
    or-int/2addr v0, p5

    goto :goto_a

    :cond_c
    move v0, p5

    :goto_a
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_f

    and-int/lit8 v1, p5, 0x40

    if-nez v1, :cond_d

    move-object v1, p4

    check-cast v1, LfC;

    invoke-virtual {v1, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_b

    :cond_d
    move-object v1, p4

    check-cast v1, LfC;

    invoke-virtual {v1, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    :goto_b
    if-eqz v1, :cond_e

    const/16 v1, 0x20

    goto :goto_c

    :cond_e
    const/16 v1, 0x10

    :goto_c
    or-int/2addr v0, v1

    :cond_f
    and-int/lit16 p5, p5, 0x180

    if-nez p5, :cond_11

    move-object p5, p4

    check-cast p5, LfC;

    invoke-virtual {p5, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_10

    const/16 p5, 0x100

    goto :goto_d

    :cond_10
    const/16 p5, 0x80

    :goto_d
    or-int/2addr v0, p5

    :cond_11
    and-int/lit16 p5, v0, 0x493

    const/16 v1, 0x492

    if-eq p5, v1, :cond_12

    const/4 p5, 0x1

    goto :goto_e

    :cond_12
    const/4 p5, 0x0

    :goto_e
    and-int/lit8 v1, v0, 0x1

    check-cast p4, LfC;

    invoke-virtual {p4, v1, p5}, LfC;->O(IZ)Z

    move-result p5

    if-eqz p5, :cond_13

    and-int/lit16 p5, v0, 0x3fe

    invoke-static {p1, p2, p3, p4, p5}, LWP;->c(Lq72;Lc72;Lte0;LXB;I)V

    goto :goto_f

    :cond_13
    invoke-virtual {p4}, LfC;->R()V

    :goto_f
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
