.class public final Lcom/vungle/ads/internal/model/c4;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/b4;


# instance fields
.field public final a:Lcom/vungle/ads/internal/model/p3;

.field public final b:Lcom/vungle/ads/internal/model/x1;

.field public final c:Lcom/vungle/ads/internal/model/r1;

.field public final d:Lcom/vungle/ads/internal/model/z3;

.field public final e:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/b4;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/b4;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/c4;->Companion:Lcom/vungle/ads/internal/model/b4;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/z3;I)V
    .locals 3

    and-int/lit8 v0, p1, 0x11

    const/4 v1, 0x0

    const/16 v2, 0x11

    if-ne v2, v0, :cond_3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_0

    iput-object v1, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    goto :goto_0

    :cond_0
    iput-object p3, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    goto :goto_1

    :cond_1
    iput-object p4, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    :goto_1
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_2

    iput-object v1, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    goto :goto_2

    :cond_2
    iput-object p5, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    :goto_2
    iput p6, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    return-void

    :cond_3
    sget-object p2, Lcom/vungle/ads/internal/model/a4;->a:Lcom/vungle/ads/internal/model/a4;

    invoke-virtual {p2}, Lcom/vungle/ads/internal/model/a4;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-static {p1, v2, p2}, LGz0;->a0(IILAQ1;)V

    throw v1
.end method

.method public constructor <init>(Lcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/z3;I)V
    .locals 1

    const-string v0, "device"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    .line 4
    iput-object p2, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    .line 5
    iput-object p3, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    .line 6
    iput-object p4, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    .line 7
    iput p5, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/model/c4;LlC;LGp1;)V
    .locals 3

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serialDesc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/vungle/ads/internal/model/k3;->a:Lcom/vungle/ads/internal/model/k3;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    const/4 v2, 0x0

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    if-eqz v0, :cond_1

    :goto_0
    sget-object v0, Lcom/vungle/ads/internal/model/v1;->a:Lcom/vungle/ads/internal/model/v1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    const/4 v2, 0x1

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    if-eqz v0, :cond_3

    :goto_1
    sget-object v0, Lcom/vungle/ads/internal/model/p1;->a:Lcom/vungle/ads/internal/model/p1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    const/4 v2, 0x2

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    if-eqz v0, :cond_5

    :goto_2
    sget-object v0, Lcom/vungle/ads/internal/model/x3;->a:Lcom/vungle/ads/internal/model/x3;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    const/4 v2, 0x3

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_5
    iget p0, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    const/4 v0, 0x4

    invoke-interface {p1, v0, p0, p2}, LlC;->B(IILAQ1;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/model/c4;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/c4;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget v1, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    iget p1, p1, Lcom/vungle/ads/internal/model/c4;->e:I

    if-eq v1, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/p3;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/x1;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    if-nez v1, :cond_1

    move v1, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/r1;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    if-nez v1, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Lcom/vungle/ads/internal/model/z3;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    const-string v0, "RtbToken(device="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->a:Lcom/vungle/ads/internal/model/p3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", user="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->b:Lcom/vungle/ads/internal/model/x1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", ext="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->c:Lcom/vungle/ads/internal/model/r1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", request="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/c4;->d:Lcom/vungle/ads/internal/model/z3;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", ordinalView="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/vungle/ads/internal/model/c4;->e:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
