.class public final LYa;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln72;


# instance fields
.field public final a:Landroid/view/View;

.field public final b:Lkotlin/jvm/functions/Function1;

.field public final c:Lte0;

.field public final d:Lg41;

.field public final e:LnX1;

.field public final f:LTa;

.field public final g:LTa;

.field public h:Landroid/view/ActionMode;

.field public i:LG7;

.field public j:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Landroid/view/View;Lkotlin/jvm/functions/Function1;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYa;->a:Landroid/view/View;

    iput-object p2, p0, LYa;->b:Lkotlin/jvm/functions/Function1;

    iput-object p3, p0, LYa;->c:Lte0;

    new-instance p1, Lg41;

    invoke-direct {p1}, Lg41;-><init>()V

    iput-object p1, p0, LYa;->d:Lg41;

    new-instance p1, LnX1;

    new-instance p2, LTa;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LTa;-><init>(LYa;I)V

    invoke-direct {p1, p2}, LnX1;-><init>(Lkotlin/jvm/functions/Function1;)V

    iput-object p1, p0, LYa;->e:LnX1;

    new-instance p1, LTa;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, LTa;-><init>(LYa;I)V

    iput-object p1, p0, LYa;->f:LTa;

    new-instance p1, LTa;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p2}, LTa;-><init>(LYa;I)V

    iput-object p1, p0, LYa;->g:LTa;

    return-void
.end method


# virtual methods
.method public final a(Lc72;LP32;)Ljava/lang/Object;
    .locals 4

    new-instance v0, LXa;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LXa;-><init>(LYa;Lc72;LyF;)V

    sget-object p1, LZ31;->a:LZ31;

    iget-object v2, p0, LYa;->d:Lg41;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Ld41;

    invoke-direct {v3, p1, v2, v0, v1}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v3, p2}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
