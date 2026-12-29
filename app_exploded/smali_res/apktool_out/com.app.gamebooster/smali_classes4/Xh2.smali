.class public final LXh2;
.super Ldi2;
.source "SourceFile"


# instance fields
.field public final b:I

.field public final synthetic c:Lei2;


# direct methods
.method public constructor <init>(Lei2;II)V
    .locals 0

    iput-object p1, p0, LXh2;->c:Lei2;

    invoke-direct {p0, p2}, Ldi2;-><init>(I)V

    iput p3, p0, LXh2;->b:I

    return-void
.end method


# virtual methods
.method public final execute()V
    .locals 3

    :try_start_0
    iget-object v0, p0, LXh2;->c:Lei2;

    iget-object v0, v0, Lei2;->b:LN61;

    iget v1, p0, Ldi2;->a:I

    iget v2, p0, LXh2;->b:I

    invoke-virtual {v0, v1, v2}, LN61;->sendAccessibilityEvent(II)V
    :try_end_0
    .catch Lcom/facebook/react/bridge/RetryableMountingLayerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lei2;->A:Ljava/lang/String;

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
