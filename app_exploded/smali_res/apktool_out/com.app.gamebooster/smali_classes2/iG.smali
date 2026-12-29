.class public final synthetic LiG;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, LiG;->a:I

    iput-object p1, p0, LiG;->b:Ljava/lang/Object;

    iput-object p2, p0, LiG;->c:Ljava/lang/Object;

    iput-object p3, p0, LiG;->d:Ljava/lang/Object;

    iput-object p4, p0, LiG;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/ArrayList;LWE1;Ljava/util/List;ILwK0;)V
    .locals 0

    .line 2
    const/4 p4, 0x2

    iput p4, p0, LiG;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiG;->b:Ljava/lang/Object;

    iput-object p2, p0, LiG;->c:Ljava/lang/Object;

    iput-object p3, p0, LiG;->d:Ljava/lang/Object;

    iput-object p5, p0, LiG;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LiG;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/Promise;

    check-cast p1, Lcom/facebook/react/bridge/WritableMap;

    invoke-static {v0, v1, v2, v3, p1}, Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;->c(Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/app/gamebooster/turbomodule/apkupdater/NativeApkUpdaterModule;Ljava/util/concurrent/atomic/AtomicReference;Lcom/facebook/react/bridge/Promise;Lcom/facebook/react/bridge/WritableMap;)LTi2;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, LVE1;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, LcT;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, LiO1;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, LK9;

    check-cast p1, Lhd;

    iget-object v4, p1, Lhd;->e:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    iget v5, v0, LVE1;->a:F

    sub-float/2addr v4, v5

    invoke-static {v4}, Lh21;->a(F)Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v1, v2, v4}, LcT;->c(LiO1;F)F

    move-result v1

    sub-float v1, v4, v1

    invoke-static {v1}, Lh21;->a(F)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p1}, Lhd;->a()V

    goto :goto_0

    :cond_0
    iget v1, v0, LVE1;->a:F

    add-float/2addr v1, v4

    iput v1, v0, LVE1;->a:F

    :cond_1
    iget v0, v0, LVE1;->a:F

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v3, v0}, LK9;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Lhd;->a()V

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_1
    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, LSL0;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, LDL0;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, LY12;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, Lrr1;

    check-cast p1, LPU;

    new-instance p1, Lne0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p1, Lne0;->b:Ljava/lang/Object;

    iput-object v2, p1, Lne0;->c:Ljava/lang/Object;

    iput-object v3, p1, Lne0;->d:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p1, Lne0;->a:Z

    iput-object p1, v0, LSL0;->c:Lne0;

    new-instance p1, LL8;

    const/4 v1, 0x7

    invoke-direct {p1, v0, v1}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :pswitch_2
    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, LWE1;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, LwK0;

    check-cast p1, Lqr1;

    iget-object v4, p1, Lqr1;->e:LW12;

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    invoke-interface {v4}, LW12;->d()I

    move-result v4

    goto :goto_1

    :cond_3
    move v4, v5

    :goto_1
    move v6, v5

    :goto_2
    if-ge v5, v4, :cond_7

    iget-object v7, v3, LwK0;->q:LFg1;

    sget-object v8, LFg1;->a:LFg1;

    const-wide/16 v9, 0x0

    if-ne v7, v8, :cond_5

    iget-object v7, p1, Lqr1;->e:LW12;

    if-eqz v7, :cond_4

    invoke-interface {v7, v5}, LW12;->a(I)J

    move-result-wide v9

    :cond_4
    const-wide v7, 0xffffffffL

    and-long/2addr v7, v9

    :goto_3
    long-to-int v7, v7

    goto :goto_4

    :cond_5
    iget-object v7, p1, Lqr1;->e:LW12;

    if-eqz v7, :cond_6

    invoke-interface {v7, v5}, LW12;->a(I)J

    move-result-wide v9

    :cond_6
    const/16 v7, 0x20

    shr-long v7, v9, v7

    goto :goto_3

    :goto_4
    add-int/2addr v6, v7

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_7
    if-eqz v0, :cond_8

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_8
    iget p1, v1, LWE1;->a:I

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    if-ne p1, v0, :cond_9

    goto :goto_5

    :cond_9
    iget p1, v1, LWE1;->a:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v1, LWE1;->a:I

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, LV31;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, Lgv0;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, LVE1;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, LSG;

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ld02;

    if-eqz p1, :cond_a

    invoke-interface {p1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    goto :goto_6

    :cond_a
    move-wide v6, v4

    :goto_6
    iget-wide v8, v1, Lgv0;->c:J

    iget-object p1, v1, Lgv0;->a:LX31;

    const-wide/high16 v10, -0x8000000000000000L

    cmp-long v0, v8, v10

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v0, :cond_b

    iget v0, v2, LVE1;->a:F

    invoke-interface {v3}, LSG;->getCoroutineContext()LHG;

    move-result-object v10

    invoke-static {v10}, LeM;->L(LHG;)F

    move-result v10

    cmpg-float v0, v0, v10

    if-nez v0, :cond_b

    goto :goto_8

    :cond_b
    iput-wide v4, v1, Lgv0;->c:J

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget v4, p1, LX31;->c:I

    move v5, v8

    :goto_7
    if-ge v5, v4, :cond_c

    aget-object v10, v0, v5

    check-cast v10, Ldv0;

    iput-boolean v9, v10, Ldv0;->g:Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    :cond_c
    invoke-interface {v3}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    invoke-static {v0}, LeM;->L(LHG;)F

    move-result v0

    iput v0, v2, LVE1;->a:F

    :goto_8
    iget v0, v2, LVE1;->a:F

    const/4 v2, 0x0

    cmpg-float v2, v0, v2

    if-nez v2, :cond_d

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    :goto_9
    if-ge v8, p1, :cond_12

    aget-object v1, v0, v8

    check-cast v1, Ldv0;

    iget-object v2, v1, Ldv0;->e:Lj62;

    iget-object v2, v2, Lj62;->c:Ljava/lang/Object;

    iget-object v3, v1, Ldv0;->d:LOl1;

    invoke-virtual {v3, v2}, LOl1;->setValue(Ljava/lang/Object;)V

    iput-boolean v9, v1, Ldv0;->g:Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_9

    :cond_d
    iget-wide v2, v1, Lgv0;->c:J

    sub-long/2addr v6, v2

    long-to-float v2, v6

    div-float/2addr v2, v0

    float-to-long v2, v2

    iget-object v0, p1, LX31;->a:[Ljava/lang/Object;

    iget p1, p1, LX31;->c:I

    move v4, v8

    move v5, v9

    :goto_a
    if-ge v4, p1, :cond_11

    aget-object v6, v0, v4

    check-cast v6, Ldv0;

    iget-boolean v7, v6, Ldv0;->f:Z

    if-nez v7, :cond_f

    iget-object v7, v6, Ldv0;->i:Lgv0;

    iget-object v7, v7, Lgv0;->b:LOl1;

    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v7, v10}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-boolean v7, v6, Ldv0;->g:Z

    if-eqz v7, :cond_e

    iput-boolean v8, v6, Ldv0;->g:Z

    iput-wide v2, v6, Ldv0;->h:J

    :cond_e
    iget-wide v10, v6, Ldv0;->h:J

    sub-long v10, v2, v10

    iget-object v7, v6, Ldv0;->e:Lj62;

    invoke-virtual {v7, v10, v11}, Lj62;->f(J)Ljava/lang/Object;

    move-result-object v7

    iget-object v12, v6, Ldv0;->d:LOl1;

    invoke-virtual {v12, v7}, LOl1;->setValue(Ljava/lang/Object;)V

    iget-object v7, v6, Ldv0;->e:Lj62;

    invoke-interface {v7, v10, v11}, LSc;->c(J)Z

    move-result v7

    iput-boolean v7, v6, Ldv0;->f:Z

    :cond_f
    iget-boolean v6, v6, Ldv0;->f:Z

    if-nez v6, :cond_10

    move v5, v8

    :cond_10
    add-int/lit8 v4, v4, 0x1

    goto :goto_a

    :cond_11
    xor-int/lit8 p1, v5, 0x1

    iget-object v0, v1, Lgv0;->d:LOl1;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    :cond_12
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    iget-object v0, p0, LiG;->b:Ljava/lang/Object;

    check-cast v0, LeN0;

    iget-object v1, p0, LiG;->c:Ljava/lang/Object;

    check-cast v1, LO82;

    iget-object v2, p0, LiG;->d:Ljava/lang/Object;

    check-cast v2, LB82;

    iget-object v3, p0, LiG;->e:Ljava/lang/Object;

    check-cast v3, LZr0;

    check-cast p1, LPU;

    invoke-virtual {v0}, LeN0;->b()Z

    move-result p1

    if-eqz p1, :cond_13

    iget-object p1, v0, LeN0;->d:Lgz2;

    iget-object v4, v0, LeN0;->v:LjG;

    iget-object v5, v0, LeN0;->w:LjG;

    new-instance v6, LYE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v7, LIb;

    const/16 v8, 0xc

    invoke-direct {v7, p1, v4, v6, v8}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, v1, LO82;->a:LUo1;

    invoke-interface {p1, v2, v3, v7, v5}, LUo1;->a(LB82;LZr0;LIb;LjG;)V

    new-instance v2, LR82;

    invoke-direct {v2, v1, p1}, LR82;-><init>(LO82;LUo1;)V

    iget-object p1, v1, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iput-object v2, v6, LYE1;->a:Ljava/lang/Object;

    iput-object v2, v0, LeN0;->e:LR82;

    :cond_13
    new-instance p1, Lsa;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lsa;-><init>(I)V

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
