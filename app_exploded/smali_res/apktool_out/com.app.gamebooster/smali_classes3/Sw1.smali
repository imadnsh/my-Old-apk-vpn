.class public final LSw1;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final d:Luq1;


# instance fields
.field public a:Lkg0;

.field public b:I

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Luq1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, LSw1;->d:Luq1;

    return-void
.end method


# virtual methods
.method public final canCoalesce()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getCoalescingKey()S
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 3

    iget-object v0, p0, LSw1;->a:Lkg0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    iget v1, p0, LSw1;->b:I

    iget v2, p0, LSw1;->c:I

    invoke-static {v0, v1, v2}, Laz0;->h(Lkg0;II)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "onGestureHandlerStateChange"

    return-object v0
.end method

.method public final onDispose()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LSw1;->a:Lkg0;

    const/4 v0, 0x0

    iput v0, p0, LSw1;->b:I

    iput v0, p0, LSw1;->c:I

    sget-object v0, LSw1;->d:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z

    return-void
.end method
