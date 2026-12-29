.class public final LXM0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LNC;
.implements LFh0;
.implements LJQ;


# instance fields
.field public a:LQ9;

.field public b:LeN0;

.field public c:Lq82;

.field public final d:LOl1;


# direct methods
.method public constructor <init>(LQ9;LeN0;Lq82;)V
    .locals 0

    invoke-direct {p0}, Lg11;-><init>()V

    iput-object p1, p0, LXM0;->a:LQ9;

    iput-object p2, p0, LXM0;->b:LeN0;

    iput-object p3, p0, LXM0;->c:Lq82;

    const/4 p1, 0x0

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LXM0;->d:LOl1;

    return-void
.end method


# virtual methods
.method public final A(Lk91;)V
    .locals 1

    iget-object v0, p0, LXM0;->d:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final onAttach()V
    .locals 2

    iget-object v0, p0, LXM0;->a:LQ9;

    iget-object v1, v0, LQ9;->a:LXM0;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "Expected textInputModifierNode to be null"

    invoke-static {v1}, Lvw0;->c(Ljava/lang/String;)V

    :goto_0
    iput-object p0, v0, LQ9;->a:LXM0;

    return-void
.end method

.method public final onDetach()V
    .locals 1

    iget-object v0, p0, LXM0;->a:LQ9;

    invoke-virtual {v0, p0}, LQ9;->k(LXM0;)V

    return-void
.end method
