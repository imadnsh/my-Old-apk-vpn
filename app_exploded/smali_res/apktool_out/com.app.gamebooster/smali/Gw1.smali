.class public final LGw1;
.super Ld20;
.source "SourceFile"


# static fields
.field public static final d:Luq1;


# instance fields
.field public a:Lkg0;

.field public b:S

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Luq1;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Luq1;-><init>(I)V

    sput-object v0, LGw1;->d:Luq1;

    return-void
.end method


# virtual methods
.method public final canCoalesce()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getCoalescingKey()S
    .locals 1

    iget-short v0, p0, LGw1;->b:S

    return v0
.end method

.method public final getEventData()Lcom/facebook/react/bridge/WritableMap;
    .locals 1

    iget-object v0, p0, LGw1;->a:Lkg0;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Luh0;->n(Lkg0;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    return-object v0
.end method

.method public final getEventName()Ljava/lang/String;
    .locals 1

    iget-boolean v0, p0, LGw1;->c:Z

    if-eqz v0, :cond_0

    const-string v0, "topGestureHandlerEvent"

    return-object v0

    :cond_0
    const-string v0, "onGestureHandlerEvent"

    return-object v0
.end method

.method public final onDispose()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LGw1;->a:Lkg0;

    sget-object v0, LGw1;->d:Luq1;

    invoke-virtual {v0, p0}, Luq1;->a(Ljava/lang/Object;)Z

    return-void
.end method
