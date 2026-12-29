.class public final LsN1;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final k:Luq1;


# instance fields
.field public a:F

.field public b:F

.field public c:F

.field public d:F

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:LvN1;

.field public j:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Luq1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, LsN1;->k:Luq1;

    return-void
.end method


# virtual methods
.method public final canCoalesce()Z
    .locals 2

    iget-object v0, p0, LsN1;->i:LvN1;

    sget-object v1, LvN1;->d:LvN1;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 13

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v2, v0}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    const-string v3, "top"

    const-wide/16 v4, 0x0

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v3, "bottom"

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v3, "left"

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    const-string v3, "right"

    invoke-virtual {v2, v3, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v3, v2}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget v4, p0, LsN1;->a:F

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    float-to-double v4, v4

    const-string v6, "x"

    invoke-virtual {v3, v6, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v4, p0, LsN1;->b:F

    invoke-static {v4}, Lth0;->W(F)F

    move-result v4

    float-to-double v4, v4

    const-string/jumbo v7, "y"

    invoke-virtual {v3, v7, v4, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v3

    invoke-static {v3, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v4, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget v5, p0, LsN1;->e:I

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    float-to-double v8, v5

    const-string v5, "width"

    invoke-virtual {v4, v5, v8, v9}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v8, p0, LsN1;->f:I

    int-to-float v8, v8

    invoke-static {v8}, Lth0;->W(F)F

    move-result v8

    float-to-double v8, v8

    const-string v10, "height"

    invoke-virtual {v4, v10, v8, v9}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v4

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v8, v4}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget v9, p0, LsN1;->g:I

    int-to-float v9, v9

    invoke-static {v9}, Lth0;->W(F)F

    move-result v9

    float-to-double v11, v9

    invoke-virtual {v8, v5, v11, v12}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v5, p0, LsN1;->h:I

    int-to-float v5, v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    float-to-double v11, v5

    invoke-virtual {v8, v10, v11, v12}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v5

    invoke-static {v5, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v8, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v8, v5}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget v9, p0, LsN1;->c:F

    invoke-static {v9}, Lth0;->W(F)F

    move-result v9

    float-to-double v9, v9

    invoke-virtual {v8, v6, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v6, p0, LsN1;->d:F

    invoke-static {v6}, Lth0;->W(F)F

    move-result v6

    float-to-double v9, v6

    invoke-virtual {v8, v7, v9, v10}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v6

    invoke-static {v6, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "contentInset"

    invoke-interface {v6, v1, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "contentOffset"

    invoke-interface {v6, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "contentSize"

    invoke-interface {v6, v0, v3}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "layoutMeasurement"

    invoke-interface {v6, v0, v4}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "velocity"

    invoke-interface {v6, v0, v5}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "target"

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v1

    invoke-interface {v6, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    iget-wide v0, p0, LsN1;->j:J

    long-to-double v0, v0

    const-string v2, "timestamp"

    invoke-interface {v6, v2, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v0, "responderIgnoreScroll"

    const/4 v1, 0x1

    invoke-interface {v6, v0, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    return-object v6
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 2

    sget-object v0, LvN1;->a:Lwg1;

    iget-object v1, p0, LsN1;->i:LvN1;

    invoke-static {v1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lwg1;->g(LvN1;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final onDispose()V
    .locals 2

    :try_start_0
    sget-object v0, LsN1;->k:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "sN1"

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
