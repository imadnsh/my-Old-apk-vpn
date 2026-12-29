.class public final LTQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:LZN0;

.field public final b:LEN0;

.field public c:Z


# direct methods
.method public constructor <init>(LZN0;LEN0;)V
    .locals 1

    const-string v0, "registry"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "event"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTQ1;->a:LZN0;

    iput-object p2, p0, LTQ1;->b:LEN0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-boolean v0, p0, LTQ1;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LTQ1;->a:LZN0;

    iget-object v1, p0, LTQ1;->b:LEN0;

    invoke-virtual {v0, v1}, LZN0;->e(LEN0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LTQ1;->c:Z

    :cond_0
    return-void
.end method
