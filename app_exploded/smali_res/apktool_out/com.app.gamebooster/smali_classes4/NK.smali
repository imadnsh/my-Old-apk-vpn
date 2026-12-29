.class public final LNK;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    iput p2, p0, LNK;->i:I

    iput-object p1, p0, LNK;->j:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    iget v1, v0, LNK;->i:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v20, p1

    check-cast v20, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const/4 v2, 0x3

    and-int/2addr v1, v2

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    move-object/from16 v1, v20

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v1, Le11;->a:Le11;

    sget-object v3, LqL;->p:LqL;

    invoke-static {v1, v3}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    new-instance v12, LJ62;

    invoke-direct {v12, v2}, LJ62;-><init>(I)V

    const/16 v22, 0x0

    const v23, 0x1fdfc

    iget-object v2, v0, LNK;->j:Ljava/lang/String;

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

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

    and-int/lit8 v2, v2, 0x3

    const/4 v3, 0x2

    if-ne v2, v3, :cond_3

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_3

    :cond_3
    :goto_2
    check-cast v1, LfC;

    iget-object v4, v0, LNK;->j:Ljava/lang/String;

    invoke-virtual {v1, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_4

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_5

    :cond_4
    new-instance v3, La7;

    const/4 v2, 0x4

    invoke-direct {v3, v4, v2}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v3, Lkotlin/jvm/functions/Function1;

    const/4 v2, 0x0

    sget-object v5, Le11;->a:Le11;

    invoke-static {v5, v2, v3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    const/16 v24, 0x0

    const v25, 0x1fffc

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    move-object/from16 v22, v1

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_1
    move-object/from16 v20, p1

    check-cast v20, LXB;

    move-object/from16 v1, p2

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x3

    const/4 v2, 0x2

    if-ne v1, v2, :cond_7

    move-object/from16 v1, v20

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v1}, LfC;->R()V

    goto :goto_5

    :cond_7
    :goto_4
    sget-object v1, Le11;->a:Le11;

    sget-object v2, Li3;->L:Li3;

    invoke-static {v1, v2}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    const/16 v22, 0x0

    const v23, 0x1fffc

    iget-object v2, v0, LNK;->j:Ljava/lang/String;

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

    :goto_5
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
