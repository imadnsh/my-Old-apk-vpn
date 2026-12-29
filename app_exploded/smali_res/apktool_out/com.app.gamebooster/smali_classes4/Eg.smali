.class public final synthetic LEg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LEg;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LEg;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, LFG;

    return-object p1

    :pswitch_0
    check-cast p1, LHG;

    check-cast p2, LFG;

    const-string v0, "acc"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, LFG;->getKey()LGG;

    move-result-object v0

    invoke-interface {p1, v0}, LHG;->minusKey(LGG;)LHG;

    move-result-object p1

    sget-object v0, Lp00;->a:Lp00;

    if-ne p1, v0, :cond_0

    goto :goto_1

    :cond_0
    sget-object v1, LV81;->e:LV81;

    invoke-interface {p1, v1}, LHG;->get(LGG;)LFG;

    move-result-object v2

    check-cast v2, LBF;

    if-nez v2, :cond_1

    new-instance v0, LuA;

    invoke-direct {v0, p2, p1}, LuA;-><init>(LFG;LHG;)V

    :goto_0
    move-object p2, v0

    goto :goto_1

    :cond_1
    invoke-interface {p1, v1}, LHG;->minusKey(LGG;)LHG;

    move-result-object p1

    if-ne p1, v0, :cond_2

    new-instance p1, LuA;

    invoke-direct {p1, v2, p2}, LuA;-><init>(LFG;LHG;)V

    move-object p2, p1

    goto :goto_1

    :cond_2
    new-instance v0, LuA;

    new-instance v1, LuA;

    invoke-direct {v1, p2, p1}, LuA;-><init>(LFG;LHG;)V

    invoke-direct {v0, v2, v1}, LuA;-><init>(LFG;LHG;)V

    goto :goto_0

    :goto_1
    return-object p2

    :pswitch_1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_3

    move v0, v2

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    :goto_2
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance v1, LCa;

    const p1, 0x7f0801b4

    invoke-direct {v1, p1}, LCa;-><init>(I)V

    const/16 p1, 0x40

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v2

    const/16 v6, 0x30

    const/16 v7, 0x18

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    goto :goto_3

    :cond_4
    invoke-virtual {v5}, LfC;->R()V

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_2
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_5

    move v0, v2

    goto :goto_4

    :cond_5
    const/4 v0, 0x0

    :goto_4
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_6

    new-instance v1, LCa;

    const p1, 0x7f0801b4

    invoke-direct {v1, p1}, LCa;-><init>(I)V

    const/16 p1, 0x40

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v2

    const/16 v6, 0x30

    const/16 v7, 0x18

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v7}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    goto :goto_5

    :cond_6
    invoke-virtual {v5}, LfC;->R()V

    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_3
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_7

    move v0, v2

    goto :goto_6

    :cond_7
    const/4 v0, 0x0

    :goto_6
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_8

    new-instance v1, LCa;

    const p1, 0x7f080161

    invoke-direct {v1, p1}, LCa;-><init>(I)V

    const/16 p1, 0x14

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->U(F)Lfh0;

    move-result-object v2

    sget-object p1, LLD1;->c:Lu80;

    new-instance v4, LCz;

    new-instance p2, LWb2;

    invoke-direct {p2, p1}, LWb2;-><init>(LIz;)V

    invoke-direct {v4, p2}, LCz;-><init>(LWb2;)V

    const v6, 0x8030

    const/16 v7, 0x8

    const/4 v3, 0x0

    invoke-static/range {v1 .. v7}, LHP;->d(LCr0;Lfh0;ILCz;LXB;II)V

    goto :goto_7

    :cond_8
    invoke-virtual {v5}, LfC;->R()V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_4
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_9

    move v0, v2

    goto :goto_8

    :cond_9
    const/4 v0, 0x0

    :goto_8
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_a

    const/16 p1, 0xf

    invoke-static {p1}, LyB2;->E(I)J

    move-result-wide v2

    const/16 p1, 0x20

    int-to-float v4, p1

    const/16 v6, 0x1b0

    const/4 v7, 0x1

    const/4 v1, 0x0

    invoke-static/range {v1 .. v7}, LRs2;->a(Ljava/lang/String;JFLXB;II)V

    goto :goto_9

    :cond_a
    invoke-virtual {v5}, LfC;->R()V

    :goto_9
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_5
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_b

    move v0, v2

    goto :goto_a

    :cond_b
    const/4 v0, 0x0

    :goto_a
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_c

    goto :goto_b

    :cond_c
    invoke-virtual {p1}, LfC;->R()V

    :goto_b
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_6
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_d

    move v0, v2

    goto :goto_c

    :cond_d
    const/4 v0, 0x0

    :goto_c
    and-int/2addr p2, v2

    move-object v5, p1

    check-cast v5, LfC;

    invoke-virtual {v5, p2, v0}, LfC;->O(IZ)Z

    move-result p1

    if-eqz p1, :cond_e

    const/16 p1, 0xf

    invoke-static {p1}, LyB2;->E(I)J

    move-result-wide v2

    const/16 p1, 0x20

    int-to-float v4, p1

    const/16 v6, 0x1b0

    const/4 v7, 0x1

    const/4 v1, 0x0

    invoke-static/range {v1 .. v7}, LRs2;->a(Ljava/lang/String;JFLXB;II)V

    goto :goto_d

    :cond_e
    invoke-virtual {v5}, LfC;->R()V

    :goto_d
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_7
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_f

    move v0, v2

    goto :goto_e

    :cond_f
    const/4 v0, 0x0

    :goto_e
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_10

    goto :goto_f

    :cond_10
    invoke-virtual {p1}, LfC;->R()V

    :goto_f
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_8
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    and-int/lit8 v0, p2, 0x3

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v1, :cond_11

    move v0, v2

    goto :goto_10

    :cond_11
    const/4 v0, 0x0

    :goto_10
    and-int/2addr p2, v2

    check-cast p1, LfC;

    invoke-virtual {p1, p2, v0}, LfC;->O(IZ)Z

    move-result p2

    if-eqz p2, :cond_12

    goto :goto_11

    :cond_12
    invoke-virtual {p1}, LfC;->R()V

    :goto_11
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_9
    check-cast p1, Ljava/lang/String;

    check-cast p2, LFG;

    const-string v0, "acc"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_12

    :cond_13
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_12
    return-object p1

    :pswitch_a
    check-cast p1, Lkotlin/Pair;

    check-cast p2, Ljava/io/File;

    invoke-static {p1, p2}, Lcom/unity3d/services/core/network/domain/CleanupDirectory;->a(Lkotlin/Pair;Ljava/io/File;)Lkotlin/Pair;

    move-result-object p1

    return-object p1

    :pswitch_b
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    check-cast p2, LbJ0;

    int-to-float p1, p1

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p1, v0

    sget-object v0, LbJ0;->a:LbJ0;

    const/high16 v1, -0x40800000    # -1.0f

    if-ne p2, v0, :cond_14

    goto :goto_13

    :cond_14
    const/4 p2, -0x1

    int-to-float p2, p2

    mul-float/2addr v1, p2

    :goto_13
    const/4 p2, 0x1

    int-to-float p2, p2

    add-float/2addr p2, v1

    mul-float/2addr p2, p1

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :pswitch_c
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Llq2;

    invoke-direct {p1}, Llq2;-><init>()V

    return-object p1

    :pswitch_d
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LF51;

    sget-object p2, LIF1;->a:LJF1;

    const-class v0, Lo30;

    invoke-virtual {p2, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2, v2}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo30;

    const-class v3, LT42;

    invoke-virtual {p2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-virtual {p1, v3, v2, v2}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LT42;

    new-instance v4, Lu51;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    sget-object v5, LHg;->a:Lu12;

    const-class v6, LSG;

    invoke-virtual {p2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-virtual {p1, v6, v2, v5}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSG;

    const-class v6, LIU;

    invoke-virtual {p2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    invoke-virtual {p1, v6, v2, v2}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LIU;

    new-instance v7, LFg;

    const/4 v8, 0x0

    invoke-direct {v7, p1, v8}, LFg;-><init>(LsM1;I)V

    const-class v8, LoQ1;

    invoke-virtual {p2, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-virtual {p1, p2, v2, v2}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    move-object v8, p1

    check-cast v8, LoQ1;

    move-object v2, v0

    invoke-direct/range {v1 .. v8}, LF51;-><init>(Lo30;LT42;Lu51;LSG;LIU;LFg;LoQ1;)V

    return-object v1

    :pswitch_e
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LoQ1;

    sget-object v0, LHg;->a:Lu12;

    sget-object v1, LIF1;->a:LJF1;

    const-class v2, LSG;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3, v0}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    const-class v2, LIU;

    invoke-virtual {v1, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p1, v1, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIU;

    invoke-direct {p2, v0, p1}, LoQ1;-><init>(LSG;LIU;)V

    return-object p2

    :pswitch_f
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LYI;->b()Lk32;

    move-result-object p1

    new-instance p2, LOG;

    const-string v0, "native-core-init"

    invoke-direct {p2, v0}, LOG;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p2}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p1

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    return-object p1

    :pswitch_10
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LT42;->a:LT42;

    return-object p1

    :pswitch_11
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lp30;->a:Lp30;

    return-object p1

    :pswitch_12
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, LSN;->a:LSN;

    return-object p1

    :pswitch_13
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p2, LIF1;->a:LJF1;

    const-class v0, LG01;

    invoke-virtual {p2, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LG01;

    new-instance v0, Ldk;

    const-class v2, LIU;

    invoke-virtual {p2, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p2

    invoke-virtual {p1, p2, v1, v1}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIU;

    new-instance v2, Lp8;

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v3, 0x0

    const-class v5, LG01;

    const-string v6, "isMobile"

    const-string v7, "isMobile()Z"

    invoke-direct/range {v2 .. v9}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {v0, p1, v2}, Ldk;-><init>(LIU;Lp8;)V

    return-object v0

    :pswitch_14
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LX70;

    const-class v0, Lo30;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo30;

    invoke-direct {p2, p1}, LX70;-><init>(Lo30;)V

    return-object p2

    :pswitch_15
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LOq2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :pswitch_16
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljq2;

    invoke-direct {p1}, Ljq2;-><init>()V

    return-object p1

    :pswitch_17
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LQp0;

    invoke-direct {p1}, LQp0;-><init>()V

    return-object p1

    :pswitch_18
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$single"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "it"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LG01;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :pswitch_19
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$factory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "<destruct>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIF1;->a:LJF1;

    const-class v1, Ljj1;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p2, v1}, Lwl1;->a(LXD0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljj1;

    new-instance v1, LWn1;

    const-class v2, Ljq2;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljq2;

    const-class v4, LIU;

    invoke-virtual {v0, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-virtual {p1, v0, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIU;

    invoke-direct {v1, p2, v2, p1}, LWn1;-><init>(Ljj1;Ljq2;LIU;)V

    return-object v1

    :pswitch_1a
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$factory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "<destruct>"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-class p1, Ljava/lang/Runnable;

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-virtual {p2, p1}, Lwl1;->a(LXD0;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Ljava/lang/Runnable;

    new-instance p1, Lfq2;

    new-instance p2, LX81;

    const/16 v0, 0x1d

    invoke-direct {p2, v0}, LX81;-><init>(I)V

    new-instance v3, LV;

    sget-object v5, Lcom/app/gamebooster/turbomodule/vpn/NativeVpnModule;->Companion:LQ61;

    const/4 v9, 0x0

    const/4 v10, 0x1

    const/4 v4, 0x1

    const-class v6, LQ61;

    const-string v7, "emitAnalysisProgress"

    const-string v8, "emitAnalysisProgress(Lcom/app/gamebooster/turbomodule/vpn/VpnAnalysisProgressSnapshot;)V"

    invoke-direct/range {v3 .. v10}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v12, v3

    new-instance v4, LGg;

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v6, v5

    const/4 v5, 0x2

    const-class v7, LQ61;

    const-string v8, "emitAnalysisOutcome"

    const-string v9, "emitAnalysisOutcome(Ljava/lang/String;Lcom/app/gamebooster/turbomodule/vpn/RateLimitResult;)V"

    invoke-direct/range {v4 .. v11}, LGg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    move-object v8, v4

    new-instance v0, Lp8;

    const/4 v6, 0x0

    const/4 v7, 0x2

    const/4 v1, 0x0

    const-class v3, Ljava/lang/Runnable;

    const-string v4, "run"

    const-string v5, "run()V"

    invoke-direct/range {v0 .. v7}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {p1, p2, v12, v8, v0}, Lfq2;-><init>(LX81;LV;LGg;Lp8;)V

    return-object p1

    :pswitch_1b
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$factory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "<destruct>"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LIF1;->a:LJF1;

    const-class v1, Lnq2;

    invoke-virtual {v0, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {p2, v1}, Lwl1;->a(LXD0;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lnq2;

    new-instance v1, LNq2;

    const-class v2, LP61;

    invoke-virtual {v0, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LP61;

    const-class v4, Llq2;

    invoke-virtual {v0, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-virtual {p1, v4, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llq2;

    const-class v5, LIU;

    invoke-virtual {v0, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-virtual {p1, v0, v3, v3}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LIU;

    invoke-direct {v1, p2, v2, v4, p1}, LNq2;-><init>(Lnq2;LP61;Llq2;LIU;)V

    return-object v1

    :pswitch_1c
    check-cast p1, LsM1;

    check-cast p2, Lwl1;

    const-string v0, "$this$factory"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "it"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, LP61;

    const-class v0, Lo30;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1}, LsM1;->a(LXD0;Lwl1;LLv1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo30;

    invoke-direct {p2, p1}, LP61;-><init>(Lo30;)V

    return-object p2

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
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
