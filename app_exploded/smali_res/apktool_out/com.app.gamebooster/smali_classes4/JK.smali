.class public final LJK;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lw32;

.field public final d:LK71;

.field public final e:Ljava/util/List;

.field public final f:Z

.field public final g:I

.field public final h:Ljava/util/concurrent/Executor;

.field public final i:Ljava/util/concurrent/Executor;

.field public final j:Landroid/content/Intent;

.field public final k:Z

.field public final l:Z

.field public final m:Ljava/util/Set;

.field public final n:Ljava/util/List;

.field public final o:Ljava/util/List;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lw32;LK71;Ljava/util/ArrayList;ZILjava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/LinkedHashSet;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 3

    move-object/from16 v0, p14

    move-object/from16 v1, p15

    const-string v2, "context"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "migrationContainer"

    invoke-static {p4, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "journalMode"

    invoke-static {p7, v2}, LxM;->r(ILjava/lang/String;)V

    const-string v2, "queryExecutor"

    invoke-static {p8, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "transactionExecutor"

    invoke-static {p9, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "typeConverters"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "autoMigrationSpecs"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJK;->a:Landroid/content/Context;

    iput-object p2, p0, LJK;->b:Ljava/lang/String;

    iput-object p3, p0, LJK;->c:Lw32;

    iput-object p4, p0, LJK;->d:LK71;

    iput-object p5, p0, LJK;->e:Ljava/util/List;

    iput-boolean p6, p0, LJK;->f:Z

    iput p7, p0, LJK;->g:I

    iput-object p8, p0, LJK;->h:Ljava/util/concurrent/Executor;

    iput-object p9, p0, LJK;->i:Ljava/util/concurrent/Executor;

    iput-object p10, p0, LJK;->j:Landroid/content/Intent;

    iput-boolean p11, p0, LJK;->k:Z

    move p1, p12

    iput-boolean p1, p0, LJK;->l:Z

    move-object/from16 p1, p13

    iput-object p1, p0, LJK;->m:Ljava/util/Set;

    iput-object v0, p0, LJK;->n:Ljava/util/List;

    iput-object v1, p0, LJK;->o:Ljava/util/List;

    return-void
.end method
