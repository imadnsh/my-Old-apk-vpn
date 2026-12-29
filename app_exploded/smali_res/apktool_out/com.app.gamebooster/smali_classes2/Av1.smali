.class public LAv1;
.super Li22;
.source "SourceFile"

# interfaces
.implements LGo0;


# instance fields
.field public final b:LF20;

.field public c:LCv1;


# direct methods
.method public constructor <init>(Lx22;)V
    .locals 5

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Li22;-><init>(Lx22;)V

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LAv1;->b:LF20;

    new-instance p1, LCv1;

    invoke-virtual {p0}, Li22;->a()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Li22;->a:Lx22;

    invoke-virtual {v1}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lx22;->getOptedIn()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v1}, Lx22;->getStatus()LK22;

    move-result-object v3

    sget-object v4, LK22;->NO_PERMISSION:LK22;

    if-eq v3, v4, :cond_0

    invoke-virtual {v1}, Lx22;->getRemoteDisabledReason()I

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-direct {p1, v0, v2, v1}, LCv1;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    iput-object p1, p0, LAv1;->c:LCv1;

    return-void
.end method
