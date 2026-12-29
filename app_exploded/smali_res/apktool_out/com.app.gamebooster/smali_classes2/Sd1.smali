.class public final LSd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;
.implements Lku;


# instance fields
.field public final a:LHN0;

.field public final b:LMd1;

.field public c:LTd1;

.field public final synthetic d:LUd1;


# direct methods
.method public constructor <init>(LUd1;LHN0;LMd1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LSd1;->d:LUd1;

    iput-object p2, p0, LSd1;->a:LHN0;

    iput-object p3, p0, LSd1;->b:LMd1;

    invoke-virtual {p2, p0}, LHN0;->a(LWN0;)V

    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 1

    iget-object v0, p0, LSd1;->a:LHN0;

    invoke-virtual {v0, p0}, LHN0;->b(LWN0;)V

    iget-object v0, p0, LSd1;->b:LMd1;

    invoke-virtual {v0, p0}, LMd1;->removeCancellable(Lku;)V

    iget-object v0, p0, LSd1;->c:LTd1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LTd1;->cancel()V

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, LSd1;->c:LTd1;

    return-void
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 0

    sget-object p1, LEN0;->ON_START:LEN0;

    if-ne p2, p1, :cond_0

    iget-object p1, p0, LSd1;->d:LUd1;

    iget-object p2, p0, LSd1;->b:LMd1;

    invoke-virtual {p1, p2}, LUd1;->b(LMd1;)LTd1;

    move-result-object p1

    iput-object p1, p0, LSd1;->c:LTd1;

    return-void

    :cond_0
    sget-object p1, LEN0;->ON_STOP:LEN0;

    if-ne p2, p1, :cond_1

    iget-object p1, p0, LSd1;->c:LTd1;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LTd1;->cancel()V

    return-void

    :cond_1
    sget-object p1, LEN0;->ON_DESTROY:LEN0;

    if-ne p2, p1, :cond_2

    invoke-virtual {p0}, LSd1;->cancel()V

    :cond_2
    return-void
.end method
