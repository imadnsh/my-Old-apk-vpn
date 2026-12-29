.class public final Lxs1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/ContentResolver;

.field public final b:Landroid/content/res/Resources;

.field public final c:Landroid/content/res/AssetManager;

.field public final d:LYf0;

.field public final e:Lcr0;

.field public final f:LGU1;

.field public final g:LBV;

.field public final h:Z

.field public final i:LV20;

.field public final j:LHw0;

.field public final k:Lm32;

.field public final l:Lgz2;

.field public final m:Lgz2;

.field public final n:LwN;

.field public final o:Lmo1;

.field public final p:LT41;

.field public final q:I


# direct methods
.method public constructor <init>(Landroid/content/Context;LYf0;LyQ;LGU1;LBV;ZLV20;LHw0;Lgz2;Lgz2;Lm32;LwN;Lmo1;LT41;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    iput-object v0, p0, Lxs1;->a:Landroid/content/ContentResolver;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iput-object v0, p0, Lxs1;->b:Landroid/content/res/Resources;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    iput-object p1, p0, Lxs1;->c:Landroid/content/res/AssetManager;

    iput-object p2, p0, Lxs1;->d:LYf0;

    iput-object p3, p0, Lxs1;->e:Lcr0;

    iput-object p4, p0, Lxs1;->f:LGU1;

    iput-object p5, p0, Lxs1;->g:LBV;

    iput-boolean p6, p0, Lxs1;->h:Z

    iput-object p7, p0, Lxs1;->i:LV20;

    iput-object p8, p0, Lxs1;->j:LHw0;

    iput-object p9, p0, Lxs1;->m:Lgz2;

    iput-object p10, p0, Lxs1;->l:Lgz2;

    iput-object p11, p0, Lxs1;->k:Lm32;

    iput-object p12, p0, Lxs1;->n:LwN;

    iput-object p13, p0, Lxs1;->o:Lmo1;

    new-instance p1, LY81;

    invoke-direct {p1}, LY81;-><init>()V

    new-instance p1, LY81;

    invoke-direct {p1}, LY81;-><init>()V

    const/16 p1, 0x800

    iput p1, p0, Lxs1;->q:I

    iput-object p14, p0, Lxs1;->p:LT41;

    return-void
.end method


# virtual methods
.method public final a(Lus1;ZLPr0;)LEH1;
    .locals 6

    new-instance v0, LEH1;

    iget-object v1, p0, Lxs1;->i:LV20;

    check-cast v1, LsN;

    iget-object v1, v1, LsN;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ExecutorService;

    iget-object v2, p0, Lxs1;->j:LHw0;

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, LEH1;-><init>(Ljava/util/concurrent/Executor;LHw0;Lus1;ZLPr0;)V

    return-object v0
.end method
