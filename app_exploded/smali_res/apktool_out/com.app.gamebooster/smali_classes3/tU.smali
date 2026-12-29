.class public final LtU;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lm32;


# instance fields
.field public final a:LwN;

.field public final b:Lig;

.field public final c:LV20;

.field public final d:LX81;

.field public final e:LkU;

.field public final f:LkU;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LwN;Lzr0;)V
    .locals 5

    iget-object v0, p2, Lzr0;->n:Lig;

    iget-object v1, p2, Lzr0;->h:LsN;

    iget-object v2, p2, Lzr0;->i:LX81;

    iget-object v3, p2, Lzr0;->k:LkU;

    iget-object p2, p2, Lzr0;->t:LkU;

    const-string v4, "poolFactory"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "executorSupplier"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "imageCacheStatsTracker"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "mainDiskCacheConfig"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "smallImageDiskCacheConfig"

    invoke-static {p2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LtU;->a:LwN;

    iput-object v0, p0, LtU;->b:Lig;

    iput-object v1, p0, LtU;->c:LV20;

    iput-object v2, p0, LtU;->d:LX81;

    iput-object v3, p0, LtU;->e:LkU;

    iput-object p2, p0, LtU;->f:LkU;

    sget-object p1, LOM0;->a:LOM0;

    new-instance p2, LqU;

    const/4 v0, 0x0

    invoke-direct {p2, p0, v0}, LqU;-><init>(LtU;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LtU;->g:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LtU;->g:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LsU;

    return-object v0
.end method
