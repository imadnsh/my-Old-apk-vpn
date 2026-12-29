.class public final LjS;
.super LBt1;
.source "SourceFile"

# interfaces
.implements LOR;


# instance fields
.field public final B:Lsu1;

.field public final C:Lq41;

.field public final D:LQU1;

.field public final E:LBm2;

.field public final F:LZR;


# direct methods
.method public constructor <init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;IZZZZZLsu1;Lq41;LQU1;LBm2;LZR;)V
    .locals 16

    move-object/from16 v15, p14

    move-object/from16 v0, p15

    move-object/from16 v1, p16

    move-object/from16 v2, p17

    const-string v3, "containingDeclaration"

    move-object/from16 v4, p1

    invoke-static {v4, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "annotations"

    move-object/from16 v5, p3

    invoke-static {v5, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "modality"

    move-object/from16 v6, p4

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "visibility"

    move-object/from16 v7, p5

    invoke-static {v7, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "name"

    move-object/from16 v8, p7

    invoke-static {v8, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "kind"

    move/from16 v9, p8

    invoke-static {v9, v3}, LxM;->r(ILjava/lang/String;)V

    const-string v3, "proto"

    invoke-static {v15, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "nameResolver"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "typeTable"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "versionRequirementTable"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v9, LIX1;->j9:Ltd1;

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move/from16 v10, p9

    move/from16 v11, p10

    move/from16 v13, p11

    move/from16 v14, p12

    move/from16 v12, p13

    move-object v1, v4

    move-object v3, v5

    move-object v4, v6

    move-object v5, v7

    move-object v7, v8

    move/from16 v6, p6

    move/from16 v8, p8

    invoke-direct/range {v0 .. v14}, LBt1;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;ILIX1;ZZZZZ)V

    iput-object v15, v0, LjS;->B:Lsu1;

    move-object/from16 v1, p15

    iput-object v1, v0, LjS;->C:Lq41;

    move-object/from16 v1, p16

    iput-object v1, v0, LjS;->D:LQU1;

    move-object/from16 v2, p17

    iput-object v2, v0, LjS;->E:LBm2;

    move-object/from16 v1, p18

    iput-object v1, v0, LjS;->F:LZR;

    return-void
.end method


# virtual methods
.method public final A()Lq41;
    .locals 1

    iget-object v0, p0, LjS;->C:Lq41;

    return-object v0
.end method

.method public final B()LZR;
    .locals 1

    iget-object v0, p0, LjS;->F:LZR;

    return-object v0
.end method

.method public final J0(LlM;LN01;LJR;Lzt1;ILo41;)LBt1;
    .locals 21

    move-object/from16 v0, p0

    const-string v1, "newOwner"

    move-object/from16 v3, p1

    invoke-static {v3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "newModality"

    move-object/from16 v6, p2

    invoke-static {v6, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "newVisibility"

    move-object/from16 v7, p3

    invoke-static {v7, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "kind"

    move/from16 v10, p5

    invoke-static {v10, v1}, LxM;->r(ILjava/lang/String;)V

    const-string v1, "newName"

    move-object/from16 v9, p6

    invoke-static {v9, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LjS;

    invoke-virtual {v0}, LA;->getAnnotations()LUd;

    move-result-object v5

    invoke-virtual {v0}, LjS;->isExternal()Z

    move-result v13

    iget-object v1, v0, LjS;->E:LBm2;

    iget-object v4, v0, LjS;->F:LZR;

    iget-boolean v8, v0, LBt1;->g:Z

    iget-boolean v11, v0, LBt1;->o:Z

    iget-boolean v12, v0, LBt1;->p:Z

    iget-boolean v14, v0, LBt1;->s:Z

    iget-boolean v15, v0, LBt1;->q:Z

    move-object/from16 v19, v1

    iget-object v1, v0, LjS;->B:Lsu1;

    move-object/from16 v16, v1

    iget-object v1, v0, LjS;->C:Lq41;

    move-object/from16 v17, v1

    iget-object v1, v0, LjS;->D:LQU1;

    move-object/from16 v18, v1

    move-object/from16 v20, v4

    move-object/from16 v4, p4

    invoke-direct/range {v2 .. v20}, LjS;-><init>(LlM;Lzt1;LUd;LN01;LJR;ZLo41;IZZZZZLsu1;Lq41;LQU1;LBm2;LZR;)V

    return-object v2
.end method

.method public final W()LD1;
    .locals 1

    iget-object v0, p0, LjS;->B:Lsu1;

    return-object v0
.end method

.method public final isExternal()Z
    .locals 2

    sget-object v0, LT80;->E:LQ80;

    iget-object v1, p0, LjS;->B:Lsu1;

    iget v1, v1, Lsu1;->d:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final w()LQU1;
    .locals 1

    iget-object v0, p0, LjS;->D:LQU1;

    return-object v0
.end method
