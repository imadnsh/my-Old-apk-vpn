.class public final Lcom/vungle/ads/internal/model/x1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/w1;


# instance fields
.field public a:Lcom/vungle/ads/internal/model/l1;

.field public b:Lcom/vungle/ads/internal/model/b1;

.field public c:Lcom/vungle/ads/internal/model/e1;

.field public d:Lcom/vungle/ads/fpd/FirstPartyData;

.field public e:Lcom/vungle/ads/internal/model/o1;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/w1;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/w1;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/x1;->Companion:Lcom/vungle/ads/internal/model/w1;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/vungle/ads/internal/model/l1;Lcom/vungle/ads/internal/model/b1;Lcom/vungle/ads/internal/model/e1;Lcom/vungle/ads/fpd/FirstPartyData;Lcom/vungle/ads/internal/model/o1;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    :goto_3
    and-int/lit8 p1, p1, 0x10

    if-nez p1, :cond_4

    iput-object v1, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    return-void

    :cond_4
    iput-object p6, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    return-void
.end method

.method public constructor <init>(Lcom/vungle/ads/internal/model/l1;Lcom/vungle/ads/internal/model/b1;Lcom/vungle/ads/internal/model/e1;Lcom/vungle/ads/fpd/FirstPartyData;Lcom/vungle/ads/internal/model/o1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    iput-object p2, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    iput-object p3, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    iput-object p4, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    iput-object p5, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/model/x1;LlC;LGp1;)V
    .locals 3

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    const-string v1, "serialDesc"

    invoke-static {p1, v0, p2, v1, p2}, Lt92;->u(LlC;Ljava/lang/String;LGp1;Ljava/lang/String;LGp1;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    if-eqz v0, :cond_1

    :goto_0
    sget-object v0, Lcom/vungle/ads/internal/model/j1;->a:Lcom/vungle/ads/internal/model/j1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    const/4 v2, 0x0

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_1
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    if-eqz v0, :cond_3

    :goto_1
    sget-object v0, Lcom/vungle/ads/internal/model/z0;->a:Lcom/vungle/ads/internal/model/z0;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    const/4 v2, 0x1

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    if-eqz v0, :cond_5

    :goto_2
    sget-object v0, Lcom/vungle/ads/internal/model/c1;->a:Lcom/vungle/ads/internal/model/c1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    const/4 v2, 0x2

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_5
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    if-eqz v0, :cond_7

    :goto_3
    sget-object v0, Lcom/vungle/ads/fpd/FirstPartyData$$serializer;->INSTANCE:Lcom/vungle/ads/fpd/FirstPartyData$$serializer;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    const/4 v2, 0x3

    invoke-interface {p1, p2, v2, v0, v1}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_7
    invoke-interface {p1, p2}, LlC;->e(LAQ1;)Z

    move-result v0

    if-eqz v0, :cond_8

    goto :goto_4

    :cond_8
    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    if-eqz v0, :cond_9

    :goto_4
    sget-object v0, Lcom/vungle/ads/internal/model/m1;->a:Lcom/vungle/ads/internal/model/m1;

    iget-object p0, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    const/4 v1, 0x4

    invoke-interface {p1, p2, v1, v0, p0}, LlC;->q(LAQ1;ILyF0;Ljava/lang/Object;)V

    :cond_9
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/vungle/ads/internal/model/x1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/x1;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    iget-object v3, p1, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    iget-object p1, p1, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/l1;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    if-nez v2, :cond_1

    move v2, v1

    goto :goto_1

    :cond_1
    iget-object v2, v2, Lcom/vungle/ads/internal/model/b1;->a:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    if-nez v2, :cond_2

    move v2, v1

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Lcom/vungle/ads/internal/model/e1;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    if-nez v2, :cond_3

    move v2, v1

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    if-nez v2, :cond_4

    goto :goto_4

    :cond_4
    iget-object v1, v2, Lcom/vungle/ads/internal/model/o1;->a:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_4
    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    const-string v0, "User(gdpr="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->a:Lcom/vungle/ads/internal/model/l1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", ccpa="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->b:Lcom/vungle/ads/internal/model/b1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", coppa="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->c:Lcom/vungle/ads/internal/model/e1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", fpd="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->d:Lcom/vungle/ads/fpd/FirstPartyData;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", iab="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/vungle/ads/internal/model/x1;->e:Lcom/vungle/ads/internal/model/o1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
