.class public final Lcom/vungle/ads/internal/model/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/c0;


# instance fields
.field public final a:Lcom/vungle/ads/internal/model/g0;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/c0;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/c0;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/d0;->Companion:Lcom/vungle/ads/internal/model/c0;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/vungle/ads/internal/model/g0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p1, p1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    return-void

    :cond_0
    iput-object p2, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/model/d0;LlC;LGp1;)V
    .locals 2

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    const-string v1, "serialDesc"

    invoke-static {p1, v0, p2, v1, p2}, Lt92;->u(LlC;Ljava/lang/String;LGp1;Ljava/lang/String;LGp1;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    if-eqz v0, :cond_1

    :goto_0
    sget-object v0, Lcom/vungle/ads/internal/model/e0;->a:Lcom/vungle/ads/internal/model/e0;

    iget-object p0, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    const/4 v1, 0x0

    invoke-interface {p1, p2, v1, v0, p0}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/model/d0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/d0;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    iget-object p1, p1, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/g0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "ViewAbility(om="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/d0;->a:Lcom/vungle/ads/internal/model/g0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
