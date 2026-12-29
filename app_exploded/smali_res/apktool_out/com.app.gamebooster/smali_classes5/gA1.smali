.class public final LgA1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final synthetic a()Lcom/facebook/react/runtime/JSTimerExecutor;
    .locals 1

    sget-object v0, Lcom/facebook/react/runtime/ReactInstance;->h:LgA1;

    invoke-direct {v0}, LgA1;->createJSTimerExecutor()Lcom/facebook/react/runtime/JSTimerExecutor;

    move-result-object v0

    return-object v0
.end method

.method private final createJSTimerExecutor()Lcom/facebook/react/runtime/JSTimerExecutor;
    .locals 1
    .annotation build LkV;
    .end annotation

    invoke-static {}, Lcom/facebook/react/runtime/ReactInstance;->a()Lcom/facebook/react/runtime/JSTimerExecutor;

    move-result-object v0

    return-object v0
.end method
