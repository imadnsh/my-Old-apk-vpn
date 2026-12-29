.class public final Lcom/vungle/ads/internal/model/y1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/i1;


# instance fields
.field public final a:Lcom/vungle/ads/internal/model/p3;

.field public final b:Lcom/vungle/ads/internal/model/q0;

.field public final c:Lcom/vungle/ads/internal/model/x1;

.field public d:Lcom/vungle/ads/internal/model/r1;

.field public e:Lcom/vungle/ads/internal/model/u1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/i1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/i1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/y1;->Companion:Lcom/vungle/ads/internal/model/i1;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/q0;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/u1;)V
    .locals 3

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v2, v0, :cond_4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_0

    iput-object v1, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    goto :goto_0

    :cond_0
    iput-object p3, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    goto :goto_1

    :cond_1
    iput-object p4, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    :goto_1
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    goto :goto_2

    :cond_2
    iput-object p5, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    :goto_2
    and-int/lit8 p1, p1, 0x10

    if-nez p1, :cond_3

    iput-object v1, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    return-void

    :cond_3
    iput-object p6, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    return-void

    :cond_4
    sget-object p2, Lcom/vungle/ads/internal/model/v0;->a:Lcom/vungle/ads/internal/model/v0;

    invoke-virtual {p2}, Lcom/vungle/ads/internal/model/v0;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-static {p1, v2, p2}, LGz0;->a0(IILAQ1;)V

    throw v1
.end method

.method public synthetic constructor <init>(Lcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/q0;Lcom/vungle/ads/internal/model/x1;)V
    .locals 6

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/vungle/ads/internal/model/y1;-><init>(Lcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/q0;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/u1;)V

    return-void
.end method

.method public constructor <init>(Lcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/q0;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/u1;)V
    .locals 1

    const-string v0, "device"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    .line 4
    iput-object p2, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    .line 5
    iput-object p3, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    .line 6
    iput-object p4, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    .line 7
    iput-object p5, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/model/y1;LlC;LGp1;)V
    .locals 3

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serialDesc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    const/4 v2, 0x0

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    if-eqz v0, :cond_1

    :goto_0
    sget-object v0, Lcom/vungle/ads/internal/model/o0;->a:Lcom/vungle/ads/internal/model/o0;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    const/4 v2, 0x1

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    if-eqz v0, :cond_3

    :goto_1
    sget-object v0, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    const/4 v2, 0x2

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    if-eqz v0, :cond_5

    :goto_2
    sget-object v0, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    const/4 v2, 0x3

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_5
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    if-eqz v0, :cond_7

    :goto_3
    sget-object v0, Lcom/vungle/ads/internal/model/s1;->a:Lcom/vungle/ads/internal/model/s1;

    iget-object p0, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    const/4 v1, 0x4

    invoke-interface {p1, p2, v1, v0, p0}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_7
    return-void
.end method


# virtual methods
.method public final a()Lcom/vungle/ads/internal/model/p3;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    return-object v0
.end method

.method public final a(Lcom/vungle/ads/internal/model/r1;)V
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    return-void
.end method

.method public final a(Lcom/vungle/ads/internal/model/u1;)V
    .locals 0

    .line 4
    iput-object p1, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    return-void
.end method

.method public final b()Lcom/vungle/ads/internal/model/r1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    return-object v0
.end method

.method public final c()Lcom/vungle/ads/internal/model/u1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    return-object v0
.end method

.method public final d()Lcom/vungle/ads/internal/model/x1;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/model/y1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/y1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    iget-object p1, p1, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/p3;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/q0;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    if-nez v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/x1;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    if-nez v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/r1;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    if-nez v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/u1;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "CommonRequestBody(device="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", app="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->b:Lcom/vungle/ads/internal/model/q0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", user="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->c:Lcom/vungle/ads/internal/model/x1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", ext="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->d:Lcom/vungle/ads/internal/model/r1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", request="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/y1;->e:Lcom/vungle/ads/internal/model/u1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
