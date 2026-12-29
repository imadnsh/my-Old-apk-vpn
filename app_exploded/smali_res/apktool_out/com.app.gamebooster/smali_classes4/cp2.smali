.class public final Lcp2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLd1;


# instance fields
.field public final synthetic a:Lep2;

.field public final synthetic b:Lfp2;


# direct methods
.method public constructor <init>(Lep2;Lfp2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcp2;->a:Lep2;

    iput-object p2, p0, Lcp2;->b:Lfp2;

    return-void
.end method


# virtual methods
.method public final j(Landroid/view/View;LQt2;)LQt2;
    .locals 3

    new-instance v0, Lfp2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, Lcp2;->b:Lfp2;

    iget v2, v1, Lfp2;->a:I

    iput v2, v0, Lfp2;->a:I

    iget v2, v1, Lfp2;->b:I

    iput v2, v0, Lfp2;->b:I

    iget v2, v1, Lfp2;->c:I

    iput v2, v0, Lfp2;->c:I

    iget v1, v1, Lfp2;->d:I

    iput v1, v0, Lfp2;->d:I

    iget-object v1, p0, Lcp2;->a:Lep2;

    invoke-interface {v1, p1, p2, v0}, Lep2;->i(Landroid/view/View;LQt2;Lfp2;)LQt2;

    move-result-object p1

    return-object p1
.end method
