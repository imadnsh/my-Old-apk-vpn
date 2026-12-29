.class public final Lcom/ironsource/C0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/y0;

.field private final b:LoN0;


# direct methods
.method public constructor <init>(Lcom/ironsource/y0;LoN0;)V
    .locals 1

    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    iput-object p2, p0, Lcom/ironsource/C0;->b:LoN0;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/y0;LoN0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/C0;-><init>(Lcom/ironsource/y0;LoN0;)V

    return-void
.end method

.method public static synthetic a(Lcom/ironsource/C0;Lcom/ironsource/y0;LoN0;ILjava/lang/Object;)Lcom/ironsource/C0;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    .line 3
    iget-object p1, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/ironsource/C0;->b:LoN0;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/ironsource/C0;->a(Lcom/ironsource/y0;LoN0;)Lcom/ironsource/C0;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lcom/ironsource/y0;LoN0;)Lcom/ironsource/C0;
    .locals 1

    .line 2
    const-string v0, "adUnit"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/ironsource/C0;

    invoke-direct {v0, p1, p2}, Lcom/ironsource/C0;-><init>(Lcom/ironsource/y0;LoN0;)V

    return-object v0
.end method

.method public final a()Lcom/ironsource/y0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    return-object v0
.end method

.method public final b()LoN0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/C0;->b:LoN0;

    return-object v0
.end method

.method public final c()LoN0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/C0;->b:LoN0;

    return-object v0
.end method

.method public final d()Lcom/ironsource/y0;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ironsource/C0;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ironsource/C0;

    iget-object v1, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    iget-object v3, p1, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/ironsource/C0;->b:LoN0;

    iget-object p1, p1, Lcom/ironsource/C0;->b:LoN0;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/ironsource/C0;->b:LoN0;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LoN0;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lcom/ironsource/C0;->a:Lcom/ironsource/y0;

    iget-object v1, p0, Lcom/ironsource/C0;->b:LoN0;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "AdUnitCallback(adUnit="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", adInfo="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
