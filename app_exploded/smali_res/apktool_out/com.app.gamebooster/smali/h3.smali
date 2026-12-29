.class public final Lh3;
.super LEI0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final j:Lh3;

.field public static final k:Lh3;

.field public static final l:Lh3;

.field public static final m:Lh3;

.field public static final n:Lh3;


# instance fields
.field public final synthetic i:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, Lh3;

    const/4 v1, 0x3

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lh3;-><init>(II)V

    sput-object v0, Lh3;->j:Lh3;

    new-instance v0, Lh3;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lh3;-><init>(II)V

    sput-object v0, Lh3;->k:Lh3;

    new-instance v0, Lh3;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lh3;-><init>(II)V

    sput-object v0, Lh3;->l:Lh3;

    new-instance v0, Lh3;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lh3;-><init>(II)V

    sput-object v0, Lh3;->m:Lh3;

    new-instance v0, Lh3;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lh3;-><init>(II)V

    sput-object v0, Lh3;->n:Lh3;

    return-void
.end method

.method public synthetic constructor <init>(II)V
    .locals 0

    iput p2, p0, Lh3;->i:I

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v0, p0

    iget v1, v0, Lh3;->i:I

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXd2;

    move-object/from16 v2, p2

    check-cast v2, LXB;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    check-cast v2, LfC;

    const v3, -0x44d2bf44

    invoke-virtual {v2, v3}, LfC;->Y(I)V

    sget-object v3, LMw0;->a:LMw0;

    sget-object v4, LMw0;->b:LMw0;

    invoke-interface {v1, v3, v4}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v5

    const/4 v6, 0x0

    const/16 v7, 0x43

    if-eqz v5, :cond_0

    sget-object v1, LPY;->b:LHT;

    const/4 v3, 0x2

    invoke-static {v7, v6, v1, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v1

    goto :goto_1

    :cond_0
    invoke-interface {v1, v4, v3}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v3

    if-nez v3, :cond_2

    sget-object v3, LMw0;->c:LMw0;

    invoke-interface {v1, v3, v4}, LXd2;->b(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x7

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v3, v1, v4}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v1

    goto :goto_1

    :cond_2
    :goto_0
    sget-object v1, LPY;->b:LHT;

    new-instance v3, Llf2;

    const/16 v4, 0x53

    invoke-direct {v3, v4, v7, v1}, Llf2;-><init>(IILNY;)V

    move-object v1, v3

    :goto_1
    invoke-virtual {v2, v6}, LfC;->p(Z)V

    return-object v1

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LpX0;

    move-object/from16 v2, p2

    check-cast v2, LiX0;

    move-object/from16 v3, p3

    check-cast v3, LqE;

    iget-wide v3, v3, LqE;->a:J

    sget v5, LNs1;->a:F

    invoke-interface {v1, v5}, LcR;->G(F)I

    move-result v5

    mul-int/lit8 v6, v5, 0x2

    const/4 v7, 0x0

    invoke-static {v7, v6, v3, v4}, LtE;->i(IIJ)J

    move-result-wide v3

    invoke-interface {v2, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v2

    iget v3, v2, Leo1;->b:I

    sub-int/2addr v3, v6

    iget v4, v2, Leo1;->a:I

    new-instance v6, Lg3;

    const/4 v7, 0x1

    invoke-direct {v6, v2, v5, v7}, Lg3;-><init>(Ljava/lang/Object;II)V

    sget-object v2, Lt00;->a:Lt00;

    invoke-interface {v1, v4, v3, v2, v6}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LkK1;

    move-object/from16 v1, p2

    check-cast v1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_4

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_3

    :cond_4
    :goto_2
    const v2, 0x7f130186

    invoke-static {v1, v2}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v2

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

    move-object/from16 v20, v1

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_3
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_2
    move-object/from16 v1, p1

    check-cast v1, LkK1;

    move-object/from16 v1, p2

    check-cast v1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v2, v2, 0x11

    const/16 v3, 0x10

    if-ne v2, v3, :cond_6

    move-object v2, v1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v2}, LfC;->R()V

    goto :goto_5

    :cond_6
    :goto_4
    const v2, 0x7f13017b

    invoke-static {v1, v2}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v2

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

    move-object/from16 v20, v1

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    :goto_5
    sget-object v1, LTi2;->a:LTi2;

    return-object v1

    :pswitch_3
    move-object/from16 v1, p1

    check-cast v1, LpX0;

    move-object/from16 v2, p2

    check-cast v2, LiX0;

    move-object/from16 v3, p3

    check-cast v3, LqE;

    iget-wide v3, v3, LqE;->a:J

    sget v5, Lj3;->a:F

    invoke-interface {v1, v5}, LcR;->G(F)I

    move-result v5

    mul-int/lit8 v6, v5, 0x2

    const/4 v7, 0x0

    invoke-static {v6, v7, v3, v4}, LtE;->i(IIJ)J

    move-result-wide v3

    invoke-interface {v2, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v2

    iget v3, v2, Leo1;->b:I

    iget v4, v2, Leo1;->a:I

    sub-int/2addr v4, v6

    new-instance v6, Lg3;

    invoke-direct {v6, v2, v5, v7}, Lg3;-><init>(Ljava/lang/Object;II)V

    sget-object v2, Lt00;->a:Lt00;

    invoke-interface {v1, v4, v3, v2, v6}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
