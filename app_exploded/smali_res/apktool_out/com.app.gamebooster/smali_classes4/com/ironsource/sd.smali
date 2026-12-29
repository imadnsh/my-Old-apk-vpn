.class public final Lcom/ironsource/sd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:J

.field private final b:Lcom/ironsource/W3;


# direct methods
.method public constructor <init>(JLcom/ironsource/W3;)V
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lcom/ironsource/sd;->a:J

    .line 3
    iput-object p3, p0, Lcom/ironsource/sd;->b:Lcom/ironsource/W3;

    return-void
.end method

.method public synthetic constructor <init>(JLcom/ironsource/W3;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    .line 4
    sget-object p3, Lcom/ironsource/W3;->f:Lcom/ironsource/W3;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/sd;-><init>(JLcom/ironsource/W3;)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-wide v0, p0, Lcom/ironsource/sd;->a:J

    return-wide v0
.end method

.method public final b()Lcom/ironsource/W3;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/sd;->b:Lcom/ironsource/W3;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget-wide v0, p0, Lcom/ironsource/sd;->a:J

    iget-object v2, p0, Lcom/ironsource/sd;->b:Lcom/ironsource/W3;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "PacingCappingConfig(timeInterval="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " unit="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
