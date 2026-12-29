.class public final LJL;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic i:LwB;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LwB;Z)V
    .locals 0

    iput-object p1, p0, LJL;->i:LwB;

    iput-boolean p2, p0, LJL;->j:Z

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LkK1;

    move-object/from16 v7, p2

    check-cast v7, LXB;

    move-object/from16 v1, p3

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    and-int/lit8 v1, v1, 0x11

    const/16 v2, 0x10

    if-ne v1, v2, :cond_1

    move-object v1, v7

    check-cast v1, LfC;

    invoke-virtual {v1}, LfC;->A()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->R()V

    goto/16 :goto_4

    :cond_1
    :goto_0
    iget-object v1, v0, LJL;->i:LwB;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v7, v3}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget v1, LLr;->d:F

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v1

    invoke-static {v7, v1}, LGz0;->q(LXB;Lh11;)V

    sget-object v1, La61;->g:LTr0;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    new-instance v8, LSr0;

    const/16 v16, 0x0

    const/16 v18, 0x60

    const-string v9, "Filled.ArrowDropDown"

    const/high16 v10, 0x41c00000    # 24.0f

    const/high16 v11, 0x41c00000    # 24.0f

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const-wide/16 v14, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v8 .. v18}, LSr0;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v1, Ljm2;->a:I

    new-instance v1, LAX1;

    sget-wide v4, Lzz;->b:J

    invoke-direct {v1, v4, v5}, LAX1;-><init>(J)V

    new-instance v4, Ljava/util/ArrayList;

    const/16 v5, 0x20

    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v5, Lwm1;

    const/high16 v6, 0x40e00000    # 7.0f

    const/high16 v9, 0x41200000    # 10.0f

    invoke-direct {v5, v6, v9}, Lwm1;-><init>(FF)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, LDm1;

    const/high16 v6, 0x40a00000    # 5.0f

    invoke-direct {v5, v6, v6}, LDm1;-><init>(FF)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, LDm1;

    const/high16 v9, -0x3f600000    # -5.0f

    invoke-direct {v5, v6, v9}, LDm1;-><init>(FF)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v5, Lsm1;->c:Lsm1;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v8, v4, v1}, LSr0;->a(LSr0;Ljava/util/ArrayList;LAX1;)V

    invoke-virtual {v8}, LSr0;->b()LTr0;

    move-result-object v1

    sput-object v1, La61;->g:LTr0;

    :goto_1
    iget-boolean v4, v0, LJL;->j:Z

    if-eqz v4, :cond_3

    move-object v5, v7

    check-cast v5, LfC;

    const v6, -0x511090f5

    invoke-virtual {v5, v6}, LfC;->Y(I)V

    const v6, 0x7f130164

    invoke-static {v7, v6}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v2}, LfC;->p(Z)V

    goto :goto_2

    :cond_3
    move-object v5, v7

    check-cast v5, LfC;

    const v6, -0x510f20b6

    invoke-virtual {v5, v6}, LfC;->Y(I)V

    const v6, 0x7f130168

    invoke-static {v7, v6}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v2}, LfC;->p(Z)V

    :goto_2
    if-eqz v4, :cond_4

    const/high16 v2, 0x43340000    # 180.0f

    goto :goto_3

    :cond_4
    const/4 v2, 0x0

    :goto_3
    invoke-static {v3, v2}, LpY0;->E(Lh11;F)Lh11;

    move-result-object v4

    const/4 v8, 0x0

    const/16 v9, 0x8

    move-object v3, v6

    const-wide/16 v5, 0x0

    move-object v2, v1

    invoke-static/range {v2 .. v9}, Luq0;->a(LTr0;Ljava/lang/String;Lh11;JLXB;II)V

    :goto_4
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
