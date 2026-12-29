.class public final LFB;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# instance fields
.field public final a:LLO0;


# direct methods
.method public constructor <init>(LLO0;)V
    .locals 0

    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    iput-object p1, p0, LFB;->a:LLO0;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, LFB;->a:LLO0;

    invoke-virtual {p1}, LLO0;->a()LMO0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, LMO0;->onClick(LLO0;)V

    :cond_0
    return-void
.end method
