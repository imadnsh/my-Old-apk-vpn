.class public final LU72;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LeN0;

.field public final b:Lq82;

.field public final c:LB82;

.field public final d:Z

.field public final e:Z

.field public final f:Lq92;

.field public final g:Lvd1;

.field public final h:LNi2;

.field public final i:LZL;

.field public final j:LTA1;

.field public final k:Lkotlin/jvm/functions/Function1;

.field public final l:I


# direct methods
.method public constructor <init>(LeN0;Lq82;LB82;ZZLq92;Lvd1;LNi2;LZL;Lkotlin/jvm/functions/Function1;I)V
    .locals 1

    sget-object v0, LZI;->e:LTA1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU72;->a:LeN0;

    iput-object p2, p0, LU72;->b:Lq82;

    iput-object p3, p0, LU72;->c:LB82;

    iput-boolean p4, p0, LU72;->d:Z

    iput-boolean p5, p0, LU72;->e:Z

    iput-object p6, p0, LU72;->f:Lq92;

    iput-object p7, p0, LU72;->g:Lvd1;

    iput-object p8, p0, LU72;->h:LNi2;

    iput-object p9, p0, LU72;->i:LZL;

    iput-object v0, p0, LU72;->j:LTA1;

    iput-object p10, p0, LU72;->k:Lkotlin/jvm/functions/Function1;

    iput p11, p0, LU72;->l:I

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 3

    iget-object v0, p0, LU72;->a:LeN0;

    iget-object v0, v0, LeN0;->d:Lgz2;

    check-cast p1, Ljava/util/Collection;

    invoke-static {p1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    new-instance v1, Le80;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {p1, v2, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    invoke-virtual {v0, p1}, Lgz2;->j(Ljava/util/List;)LB82;

    move-result-object p1

    iget-object v0, p0, LU72;->k:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
