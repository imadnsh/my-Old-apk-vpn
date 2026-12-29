.class public final LXJ0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:F


# direct methods
.method public constructor <init>(IF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LXJ0;->a:I

    iput p2, p0, LXJ0;->b:F

    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/react/bridge/Dynamic;)V
    .locals 4

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->isNull()Z

    move-result v0

    const/4 v1, 0x1

    const/high16 v2, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    iput v1, p0, LXJ0;->a:I

    iput v2, p0, LXJ0;->b:F

    return-void

    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v3, Lcom/facebook/react/bridge/ReadableType;->String:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v3, :cond_3

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "auto"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x4

    iput p1, p0, LXJ0;->a:I

    iput v2, p0, LXJ0;->b:F

    return-void

    :cond_1
    const-string v0, "%"

    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x3

    iput v0, p0, LXJ0;->a:I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v1

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result p1

    iput p1, p0, LXJ0;->b:F

    return-void

    :cond_2
    const-string v0, "Unknown value: "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "ReactNative"

    invoke-static {v0, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iput v1, p0, LXJ0;->a:I

    iput v2, p0, LXJ0;->b:F

    return-void

    :cond_3
    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->getType()Lcom/facebook/react/bridge/ReadableType;

    move-result-object v0

    sget-object v3, Lcom/facebook/react/bridge/ReadableType;->Number:Lcom/facebook/react/bridge/ReadableType;

    if-ne v0, v3, :cond_4

    const/4 v0, 0x2

    iput v0, p0, LXJ0;->a:I

    invoke-interface {p1}, Lcom/facebook/react/bridge/Dynamic;->asDouble()D

    move-result-wide v0

    double-to-float p1, v0

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    iput p1, p0, LXJ0;->b:F

    return-void

    :cond_4
    iput v1, p0, LXJ0;->a:I

    iput v2, p0, LXJ0;->b:F

    return-void
.end method
