.class public final Lg9;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:LV31;


# direct methods
.method public synthetic constructor <init>(LV31;I)V
    .locals 0

    iput p2, p0, Lg9;->i:I

    iput-object p1, p0, Lg9;->j:LV31;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, Lg9;->i:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v20, p1

    check-cast v20, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_1

    move-object/from16 v1, v20

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, v0, Lg9;->j:LV31;

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    const/16 v22, 0x0

    const v23, 0x1fffe

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :cond_2
    :goto_1
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eq v3, v4, :cond_3

    move v3, v5

    goto :goto_2

    :cond_3
    move v3, v6

    :goto_2
    and-int/2addr v2, v5

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_4

    sget-object v2, Li3;->o:Li3;

    invoke-virtual {v1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_4
    check-cast v2, Lkotlin/jvm/functions/Function1;

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v6, v2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    iget-object v3, v0, Lg9;->j:LV31;

    invoke-interface {v3}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lkotlin/jvm/functions/Function2;

    invoke-static {v2, v3, v1, v6}, LU51;->g(Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_3

    :cond_5
    invoke-virtual {v1}, LfC;->R()V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
