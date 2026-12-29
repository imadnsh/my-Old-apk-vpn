.class public final Lcom/vungle/ads/internal/model/y0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:Lcom/vungle/ads/internal/model/x0;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/vungle/ads/internal/model/x0;

    invoke-direct {v0}, Lcom/vungle/ads/internal/model/x0;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/model/y0;->Companion:Lcom/vungle/ads/internal/model/x0;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    iput p2, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    return-void
.end method

.method public synthetic constructor <init>(III)V
    .locals 2

    and-int/lit8 v0, p1, 0x3

    const/4 v1, 0x3

    if-ne v1, v0, :cond_0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    iput p3, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    return-void

    :cond_0
    sget-object p2, Lcom/vungle/ads/internal/model/w0;->a:Lcom/vungle/ads/internal/model/w0;

    invoke-virtual {p2}, Lcom/vungle/ads/internal/model/w0;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-static {p1, v1, p2}, LGz0;->a0(IILAQ1;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public static final a(Lcom/vungle/ads/internal/model/y0;LlC;LGp1;)V
    .locals 2

    const-string v0, "self"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "output"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serialDesc"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    const/4 v1, 0x0

    invoke-interface {p1, v1, v0, p2}, LlC;->B(IILAQ1;)V

    iget p0, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    const/4 v0, 0x1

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
    instance-of v1, p1, Lcom/vungle/ads/internal/model/y0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/vungle/ads/internal/model/y0;

    iget v1, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    iget v3, p1, Lcom/vungle/ads/internal/model/y0;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    iget p1, p1, Lcom/vungle/ads/internal/model/y0;->b:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    const-string v0, "AdSizeParam(width="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget v1, p0, Lcom/vungle/ads/internal/model/y0;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", height="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/vungle/ads/internal/model/y0;->b:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
