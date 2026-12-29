.class public final LLl2;
.super LMl2;
.source "SourceFile"


# instance fields
.field public final m:Lv42;


# direct methods
.method public constructor <init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;Lte0;)V
    .locals 0

    invoke-direct/range {p0 .. p11}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    move-object p1, p0

    invoke-static {p12}, Ls81;->U(Lte0;)Lv42;

    move-result-object p2

    iput-object p2, p1, LLl2;->m:Lv42;

    return-void
.end method


# virtual methods
.method public final H0(LZe0;Lo41;I)LMl2;
    .locals 13

    new-instance v0, LLl2;

    invoke-virtual {p0}, LA;->getAnnotations()LUd;

    move-result-object v4

    const-string v1, "<get-annotations>(...)"

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LQl2;->getType()LtI0;

    move-result-object v6

    const-string v1, "getType(...)"

    invoke-static {v6, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LMl2;->I0()Z

    move-result v7

    new-instance v12, LvM1;

    const/4 v1, 0x6

    invoke-direct {v12, p0, v1}, LvM1;-><init>(Ljava/lang/Object;I)V

    const/4 v2, 0x0

    iget-boolean v8, p0, LMl2;->i:Z

    iget-boolean v9, p0, LMl2;->j:Z

    iget-object v10, p0, LMl2;->k:LtI0;

    sget-object v11, LIX1;->j9:Ltd1;

    move-object v1, p1

    move-object v5, p2

    move/from16 v3, p3

    invoke-direct/range {v0 .. v12}, LLl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;Lte0;)V

    return-object v0
.end method
