.class public final LCS1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LUv2;

.field public b:LUv2;

.field public c:LUv2;

.field public d:LUv2;

.field public e:LCG;

.field public f:LCG;

.field public g:LCG;

.field public h:LCG;

.field public i:LeZ;

.field public j:LeZ;

.field public k:LeZ;

.field public l:LeZ;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCS1;->a:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCS1;->b:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCS1;->c:LUv2;

    new-instance v0, LUJ1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCS1;->d:LUv2;

    new-instance v0, Lw;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LCS1;->e:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LCS1;->f:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LCS1;->g:LCG;

    new-instance v0, Lw;

    invoke-direct {v0, v1}, Lw;-><init>(F)V

    iput-object v0, p0, LCS1;->h:LCG;

    new-instance v0, LeZ;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LCS1;->i:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LCS1;->j:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LCS1;->k:LeZ;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    iput-object v0, p0, LCS1;->l:LeZ;

    return-void
.end method

.method public static b(LUv2;)V
    .locals 1

    instance-of v0, p0, LUJ1;

    if-eqz v0, :cond_0

    check-cast p0, LUJ1;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    :cond_0
    instance-of v0, p0, LVI;

    if-eqz v0, :cond_1

    check-cast p0, LVI;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    return-void
.end method


# virtual methods
.method public final a()LDS1;
    .locals 2

    new-instance v0, LDS1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LCS1;->a:LUv2;

    iput-object v1, v0, LDS1;->a:LUv2;

    iget-object v1, p0, LCS1;->b:LUv2;

    iput-object v1, v0, LDS1;->b:LUv2;

    iget-object v1, p0, LCS1;->c:LUv2;

    iput-object v1, v0, LDS1;->c:LUv2;

    iget-object v1, p0, LCS1;->d:LUv2;

    iput-object v1, v0, LDS1;->d:LUv2;

    iget-object v1, p0, LCS1;->e:LCG;

    iput-object v1, v0, LDS1;->e:LCG;

    iget-object v1, p0, LCS1;->f:LCG;

    iput-object v1, v0, LDS1;->f:LCG;

    iget-object v1, p0, LCS1;->g:LCG;

    iput-object v1, v0, LDS1;->g:LCG;

    iget-object v1, p0, LCS1;->h:LCG;

    iput-object v1, v0, LDS1;->h:LCG;

    iget-object v1, p0, LCS1;->i:LeZ;

    iput-object v1, v0, LDS1;->i:LeZ;

    iget-object v1, p0, LCS1;->j:LeZ;

    iput-object v1, v0, LDS1;->j:LeZ;

    iget-object v1, p0, LCS1;->k:LeZ;

    iput-object v1, v0, LDS1;->k:LeZ;

    iget-object v1, p0, LCS1;->l:LeZ;

    iput-object v1, v0, LDS1;->l:LeZ;

    return-object v0
.end method
