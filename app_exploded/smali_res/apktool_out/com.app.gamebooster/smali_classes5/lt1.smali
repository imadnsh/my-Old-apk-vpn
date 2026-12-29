.class public final Llt1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/Promise;


# instance fields
.field public final synthetic a:Lbf0;

.field public final synthetic b:Lkt1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;Lkt1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, Lbf0;

    iput-object p1, p0, Llt1;->a:Lbf0;

    iput-object p2, p0, Llt1;->b:Lkt1;

    return-void
.end method


# virtual methods
.method public final reject(Ljava/lang/String;)V
    .locals 3

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "UnknownCode"

    const/4 v1, 0x0

    iget-object v2, p0, Llt1;->b:Lkt1;

    invoke-interface {v2, v0, p1, v1}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object p2, p0, Llt1;->b:Lkt1;

    const/4 v0, 0x0

    invoke-interface {p2, p1, v0, v0}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llt1;->b:Lkt1;

    const/4 v1, 0x0

    invoke-interface {v0, p1, p2, v1}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInfo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object p3, p0, Llt1;->b:Lkt1;

    const/4 v0, 0x0

    invoke-interface {p3, p1, p2, v0}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Llt1;->b:Lkt1;

    invoke-interface {v0, p1, p2, p3}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 0

    if-nez p1, :cond_0

    .line 9
    const-string p1, "UnknownCode"

    :cond_0
    iget-object p4, p0, Llt1;->b:Lkt1;

    invoke-interface {p4, p1, p2, p3}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llt1;->b:Lkt1;

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1, p2}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/String;Ljava/lang/Throwable;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInfo"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object p3, p0, Llt1;->b:Lkt1;

    const/4 v0, 0x0

    invoke-interface {p3, p1, v0, p2}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/Throwable;)V
    .locals 3

    const-string v0, "throwable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "UnknownCode"

    const/4 v1, 0x0

    iget-object v2, p0, Llt1;->b:Lkt1;

    invoke-interface {v2, v0, v1, p1}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final reject(Ljava/lang/Throwable;Lcom/facebook/react/bridge/WritableMap;)V
    .locals 2

    const-string v0, "throwable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string p2, "UnknownCode"

    const/4 v0, 0x0

    iget-object v1, p0, Llt1;->b:Lkt1;

    invoke-interface {v1, p2, v0, p1}, Lkt1;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final resolve(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Llt1;->a:Lbf0;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
