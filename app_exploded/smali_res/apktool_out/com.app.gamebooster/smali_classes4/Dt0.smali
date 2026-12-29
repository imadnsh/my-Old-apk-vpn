.class public final synthetic LDt0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic a:LPt0;

.field public final synthetic b:LYs0;

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(LPt0;LYs0;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDt0;->a:LPt0;

    iput-object p2, p0, LDt0;->b:LYs0;

    iput-object p3, p0, LDt0;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    const-string p1, "$prompts"

    iget-object p2, p0, LDt0;->c:Ljava/util/List;

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lhu0;

    const/4 v0, 0x0

    iget-object v1, p0, LDt0;->a:LPt0;

    iget-object v2, p0, LDt0;->b:LYs0;

    invoke-direct {p1, v1, v2, p2, v0}, Lhu0;-><init>(LPt0;LYs0;Ljava/util/List;LyF;)V

    const/4 p2, 0x1

    invoke-static {p1, p2}, LLV1;->h0(Lkotlin/jvm/functions/Function1;Z)V

    return-void
.end method
