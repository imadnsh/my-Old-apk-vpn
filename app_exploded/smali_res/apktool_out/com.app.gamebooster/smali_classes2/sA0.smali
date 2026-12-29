.class public final LsA0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LV02;

.field public final b:LOw2;

.field public final c:Lty2;

.field public final d:LbS;

.field public final e:Lbz2;

.field public final f:LO10;

.field public final g:LeZ;

.field public final h:LwN;

.field public final i:LTk1;

.field public final j:LU81;

.field public final k:LQU1;

.field public final l:LyV0;

.field public final m:LV81;

.field public final n:LyV0;

.field public final o:Ls11;

.field public final p:LQF1;

.field public final q:LOd;

.field public final r:LTk1;

.field public final s:LTA1;

.field public final t:LyV0;

.field public final u:LK81;

.field public final v:LiV1;

.field public final w:LW81;

.field public final x:Ly42;


# direct methods
.method public constructor <init>(LV02;LOw2;Lty2;LbS;Lbz2;LO10;LwN;LTk1;LU81;LQU1;LyV0;LV81;LyV0;Ls11;LQF1;LOd;LTk1;LTA1;LyV0;LK81;LiV1;LW81;)V
    .locals 18

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    sget-object v0, LeZ;->e:LeZ;

    sget-object v16, Ly42;->a:LW81;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v16, v0

    sget-object v0, LW81;->k:LsC;

    move-object/from16 v17, v0

    const-string v0, "storageManager"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "finder"

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinClassFinder"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deserializedDescriptorResolver"

    invoke-static {v4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signaturePropagator"

    invoke-static {v5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorReporter"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaPropertyInitializerEvaluator"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "samConversionResolver"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sourceElementFactory"

    invoke-static {v9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "moduleClassResolver"

    invoke-static {v10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "packagePartProvider"

    invoke-static {v11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "supertypeLoopChecker"

    invoke-static {v12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lookupTracker"

    invoke-static {v13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {v14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reflectionTypes"

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "annotationTypeQualifierResolver"

    move-object/from16 v15, p16

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signatureEnhancement"

    move-object/from16 v15, p17

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaClassesTracker"

    move-object/from16 v15, p18

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    move-object/from16 v15, p19

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kotlinTypeChecker"

    move-object/from16 v15, p20

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaTypeEnhancementState"

    move-object/from16 v15, p21

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "javaModuleResolver"

    move-object/from16 v15, p22

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntheticPartsProvider"

    move-object/from16 v15, v17

    invoke-static {v15, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    iput-object v1, v0, LsA0;->a:LV02;

    iput-object v2, v0, LsA0;->b:LOw2;

    iput-object v3, v0, LsA0;->c:Lty2;

    iput-object v4, v0, LsA0;->d:LbS;

    iput-object v5, v0, LsA0;->e:Lbz2;

    iput-object v6, v0, LsA0;->f:LO10;

    move-object/from16 v1, v16

    iput-object v1, v0, LsA0;->g:LeZ;

    iput-object v7, v0, LsA0;->h:LwN;

    iput-object v8, v0, LsA0;->i:LTk1;

    iput-object v9, v0, LsA0;->j:LU81;

    iput-object v10, v0, LsA0;->k:LQU1;

    iput-object v11, v0, LsA0;->l:LyV0;

    iput-object v12, v0, LsA0;->m:LV81;

    iput-object v13, v0, LsA0;->n:LyV0;

    iput-object v14, v0, LsA0;->o:Ls11;

    move-object/from16 v1, p15

    iput-object v1, v0, LsA0;->p:LQF1;

    move-object/from16 v1, p16

    iput-object v1, v0, LsA0;->q:LOd;

    move-object/from16 v1, p17

    iput-object v1, v0, LsA0;->r:LTk1;

    move-object/from16 v1, p18

    iput-object v1, v0, LsA0;->s:LTA1;

    move-object/from16 v1, p19

    iput-object v1, v0, LsA0;->t:LyV0;

    move-object/from16 v1, p20

    iput-object v1, v0, LsA0;->u:LK81;

    move-object/from16 v1, p21

    iput-object v1, v0, LsA0;->v:LiV1;

    move-object/from16 v1, p22

    iput-object v1, v0, LsA0;->w:LW81;

    iput-object v15, v0, LsA0;->x:Ly42;

    return-void
.end method
