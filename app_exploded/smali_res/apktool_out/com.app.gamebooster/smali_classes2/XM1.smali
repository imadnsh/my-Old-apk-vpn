.class public final synthetic LXM1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic a:LHM1;

.field public final synthetic b:LaN1;


# direct methods
.method public synthetic constructor <init>(LHM1;LaN1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXM1;->a:LHM1;

    iput-object p2, p0, LXM1;->b:LaN1;

    return-void
.end method


# virtual methods
.method public final onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    const-string v0, "<unused var>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "insets"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LXM1;->a:LHM1;

    invoke-static {p1, p2}, LQt2;->g(Landroid/view/View;Landroid/view/WindowInsets;)LQt2;

    move-result-object p1

    iget-object v0, p0, LXM1;->b:LaN1;

    invoke-virtual {v0, p1}, LaN1;->q(LQt2;)V

    return-object p2
.end method
