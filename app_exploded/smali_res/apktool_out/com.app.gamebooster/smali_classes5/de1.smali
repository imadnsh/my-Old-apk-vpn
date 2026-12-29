.class public final Lde1;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final e:Luq1;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LYM0;->a:[LYM0;

    new-instance v0, Luq1;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, Lde1;->e:Luq1;

    return-void
.end method


# virtual methods
.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 5

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/facebook/react/bridge/ReadableMapBuilder;

    invoke-direct {v1, v0}, Lcom/facebook/react/bridge/ReadableMapBuilder;-><init>(Lcom/facebook/react/bridge/WritableMap;)V

    iget v2, p0, Lde1;->a:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    const-string v4, "x"

    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v2, p0, Lde1;->b:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    const-string/jumbo v4, "y"

    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v2, p0, Lde1;->c:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    const-string v4, "width"

    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    iget v2, p0, Lde1;->d:I

    int-to-float v2, v2

    invoke-static {v2}, Lth0;->W(F)F

    move-result v2

    float-to-double v2, v2

    const-string v4, "height"

    invoke-virtual {v1, v4, v2, v3}, Lcom/facebook/react/bridge/ReadableMapBuilder;->put(Ljava/lang/String;D)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "layout"

    invoke-interface {v1, v2, v0}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string v0, "target"

    invoke-virtual {p0}, Ld20;->getViewTag()I

    move-result v2

    invoke-interface {v1, v0, v2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v1
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topLayout"

    return-object v0
.end method

.method public final onDispose()V
    .locals 1

    sget-object v0, Lde1;->e:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z

    return-void
.end method
