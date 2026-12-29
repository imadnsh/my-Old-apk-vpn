.class public final LsK0;
.super LA;
.source "SourceFile"


# instance fields
.field public final c:LpK0;

.field public final d:LHL0;

.field public final e:I

.field public final synthetic f:LHL0;

.field public final synthetic g:LHK0;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:J


# direct methods
.method public constructor <init>(LpK0;LHL0;ILHK0;IIJ)V
    .locals 0

    iput-object p2, p0, LsK0;->f:LHL0;

    iput-object p4, p0, LsK0;->g:LHK0;

    iput p5, p0, LsK0;->h:I

    iput p6, p0, LsK0;->i:I

    iput-wide p7, p0, LsK0;->j:J

    const/4 p4, 0x7

    invoke-direct {p0, p4}, LA;-><init>(I)V

    iput-object p1, p0, LsK0;->c:LpK0;

    iput-object p2, p0, LsK0;->d:LHL0;

    iput p3, p0, LsK0;->e:I

    return-void
.end method


# virtual methods
.method public final F0(IIIJI)LxK0;
    .locals 18

    move-object/from16 v0, p0

    move/from16 v2, p1

    iget-object v1, v0, LsK0;->c:LpK0;

    invoke-virtual {v1, v2}, LpK0;->e(I)Ljava/lang/Object;

    move-result-object v3

    iget-object v1, v1, LpK0;->b:LoK0;

    invoke-virtual {v1, v2}, LFB1;->e0(I)Ljava/lang/Object;

    move-result-object v12

    iget-object v1, v0, LsK0;->d:LHL0;

    move-wide/from16 v14, p4

    invoke-virtual {v0, v1, v2, v14, v15}, LA;->C0(LHL0;IJ)Ljava/util/List;

    move-result-object v9

    invoke-static {v14, v15}, LqE;->f(J)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v14, v15}, LqE;->j(J)I

    move-result v1

    :goto_0
    move v4, v1

    goto :goto_1

    :cond_0
    invoke-static {v14, v15}, LqE;->e(J)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "does not have fixed height"

    invoke-static {v1}, Lvw0;->a(Ljava/lang/String;)V

    :cond_1
    invoke-static {v14, v15}, LqE;->i(J)I

    move-result v1

    goto :goto_0

    :goto_1
    iget-object v1, v0, LsK0;->f:LHL0;

    iget-object v1, v1, LHL0;->b:LZ12;

    invoke-interface {v1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v6

    iget-object v1, v0, LsK0;->g:LHK0;

    iget-object v13, v1, LHK0;->m:LBL0;

    new-instance v1, LxK0;

    iget v8, v0, LsK0;->i:I

    iget-wide v10, v0, LsK0;->j:J

    iget v7, v0, LsK0;->h:I

    move/from16 v16, p2

    move/from16 v17, p3

    move/from16 v5, p6

    invoke-direct/range {v1 .. v17}, LxK0;-><init>(ILjava/lang/Object;IILbJ0;IILjava/util/List;JLjava/lang/Object;LBL0;JII)V

    return-object v1
.end method
