.class public final Lcom/vungle/ads/internal/model/l1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/k1;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:J

.field public final d:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/k1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/k1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/l1;->Companion:Lcom/vungle/ads/internal/model/k1;

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V
    .locals 2

    and-int/lit8 v0, p1, 0xf

    const/16 v1, 0xf

    if-ne v1, v0, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    iput-wide p4, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    iput-object p6, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    return-void

    :cond_0
    sget-object p2, Lcom/vungle/ads/internal/model/j1;->a:Lcom/vungle/ads/internal/model/j1;

    invoke-virtual {p2}, Lcom/vungle/ads/internal/model/j1;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-static {p1, v1, p2}, LGz0;->a0(IILAQ1;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public constructor <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "consentStatus"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "consentSource"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "consentMessageVersion"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p3, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    .line 4
    iput-object p4, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    .line 5
    iput-wide p1, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    .line 6
    iput-object p5, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/model/l1;LlC;LGp1;)V
    .locals 3

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serialDesc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-interface {p1, p2, v1, v0}, LlC;->p(LAQ1;ILjava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    const/4 v1, 0x1

    invoke-interface {p1, p2, v1, v0}, LlC;->p(LAQ1;ILjava/lang/String;)V

    iget-wide v0, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    const/4 v2, 0x2

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->g(LAQ1;IJ)V

    iget-object p0, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-interface {p1, p2, v0, p0}, LlC;->p(LAQ1;ILjava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/model/l1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/l1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    iget-wide v5, p1, Lcom/vungle/ads/internal/model/l1;->c:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    iget-object p1, p1, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-wide v2, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    invoke-static {v0, v1, v2, v3}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    const-string v0, "GDPR(consentStatus="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", consentSource="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", consentTimestamp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/vungle/ads/internal/model/l1;->c:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", consentMessageVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/l1;->d:Ljava/lang/String;

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lcom/vungle/ads/internal/bidding/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
