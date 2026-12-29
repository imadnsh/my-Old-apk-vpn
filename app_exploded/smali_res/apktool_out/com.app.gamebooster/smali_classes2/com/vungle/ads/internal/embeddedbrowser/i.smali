.class public final Lcom/vungle/ads/internal/embeddedbrowser/i;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lcom/vungle/ads/internal/embeddedbrowser/x;

.field public final c:Lcom/vungle/ads/internal/util/u;

.field public final d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

.field public final e:I

.field public final f:Lte0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/f0;ILte0;)V
    .locals 1

    const-string v0, "url"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "policy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    iput-object p3, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    iput-object p4, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iput p5, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    iput-object p6, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/i;)Lcom/vungle/ads/internal/embeddedbrowser/i;
    .locals 7

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    iget-object v3, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    iget-object v4, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget v5, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    .line 1
    const-string p0, "url"

    invoke-static {v1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "policy"

    invoke-static {v2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "source"

    invoke-static {v4, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lcom/vungle/ads/internal/embeddedbrowser/i;-><init>(Ljava/lang/String;Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/f0;ILte0;)V

    return-object v0
.end method


# virtual methods
.method public final a()Lcom/vungle/ads/internal/util/u;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    return-object v0
.end method

.method public final b()Lte0;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    return-object v0
.end method

.method public final c()Lcom/vungle/ads/internal/embeddedbrowser/x;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    return-object v0
.end method

.method public final d()I
    .locals 1

    iget v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    return v0
.end method

.method public final e()Lcom/vungle/ads/internal/embeddedbrowser/f0;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/embeddedbrowser/i;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    iget-object v3, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    iget-object v3, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    iget-object v3, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    iget-object v3, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    iget v3, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    iget-object p1, p1, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_7

    return v2

    :cond_7
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    invoke-virtual {v2}, Lcom/vungle/ads/internal/embeddedbrowser/x;->hashCode()I

    move-result v2

    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    const/4 v3, 0x0

    if-nez v0, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/vungle/ads/internal/util/u;->hashCode()I

    move-result v0

    :goto_0
    add-int/2addr v2, v0

    mul-int/2addr v2, v1

    iget-object v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v2, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "Request(url="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", policy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->b:Lcom/vungle/ads/internal/embeddedbrowser/x;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", logEntry="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->c:Lcom/vungle/ads/internal/util/u;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", source="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->d:Lcom/vungle/ads/internal/embeddedbrowser/f0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", requestedOrientation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", onAppOpened="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/embeddedbrowser/i;->f:Lte0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
