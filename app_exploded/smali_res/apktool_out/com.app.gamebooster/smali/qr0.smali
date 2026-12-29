.class public final Lqr0;
.super Ld20;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 10

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    .line 1
    invoke-direct/range {v0 .. v9}, Lqr0;-><init>(IIILjava/lang/String;Ljava/lang/String;IIII)V

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;Ljava/lang/String;IIII)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Ld20;-><init>(II)V

    .line 3
    iput p3, p0, Lqr0;->a:I

    .line 4
    iput-object p4, p0, Lqr0;->b:Ljava/lang/String;

    .line 5
    iput-object p5, p0, Lqr0;->c:Ljava/lang/String;

    .line 6
    iput p6, p0, Lqr0;->d:I

    .line 7
    iput p7, p0, Lqr0;->e:I

    .line 8
    iput p8, p0, Lqr0;->f:I

    .line 9
    iput p9, p0, Lqr0;->g:I

    return-void
.end method


# virtual methods
.method public final getCoalescingKey()S
    .locals 1

    iget v0, p0, Lqr0;->a:I

    int-to-short v0, v0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x1

    iget v3, p0, Lqr0;->a:I

    if-eq v3, v2, :cond_2

    const/4 v2, 0x2

    if-eq v3, v2, :cond_1

    const/4 v1, 0x5

    if-eq v3, v1, :cond_0

    return-object v0

    :cond_0
    const-string v1, "loaded"

    iget v2, p0, Lqr0;->f:I

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string v1, "total"

    iget v3, p0, Lqr0;->g:I

    invoke-interface {v0, v1, v3}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    int-to-double v1, v2

    int-to-double v3, v3

    div-double/2addr v1, v3

    const-string v3, "progress"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    return-object v0

    :cond_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "uri"

    iget-object v3, p0, Lqr0;->c:Ljava/lang/String;

    invoke-interface {v2, v1, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget v1, p0, Lqr0;->d:I

    int-to-double v3, v1

    const-string v1, "width"

    invoke-interface {v2, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    iget v1, p0, Lqr0;->e:I

    int-to-double v3, v1

    const-string v1, "height"

    invoke-interface {v2, v1, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "source"

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    return-object v0

    :cond_2
    const-string v1, "error"

    iget-object v2, p0, Lqr0;->b:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget v0, p0, Lqr0;->a:I

    invoke-static {v0}, Lje0;->x(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
