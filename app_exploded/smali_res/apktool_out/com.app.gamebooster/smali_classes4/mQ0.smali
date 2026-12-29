.class public final LmQ0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lld1;


# instance fields
.field public final a:LiQ0;

.field public final b:LjQ0;

.field public c:Z


# direct methods
.method public constructor <init>(LiQ0;LjQ0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LmQ0;->c:Z

    iput-object p1, p0, LmQ0;->a:LiQ0;

    iput-object p2, p0, LmQ0;->b:LjQ0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, LmQ0;->c:Z

    iget-object v0, p0, LmQ0;->b:LjQ0;

    iget-object v1, p0, LmQ0;->a:LiQ0;

    invoke-interface {v0, v1, p1}, LjQ0;->onLoadFinished(LiQ0;Ljava/lang/Object;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LmQ0;->b:LjQ0;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
