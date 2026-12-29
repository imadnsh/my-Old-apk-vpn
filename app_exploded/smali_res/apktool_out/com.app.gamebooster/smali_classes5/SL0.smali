.class public final LSL0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:LjU;

.field public c:Lne0;

.field public d:I

.field public e:I

.field public f:I


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LjU;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, LjU;-><init>(I)V

    iput-object v0, p0, LSL0;->b:LjU;

    const/4 v0, -0x1

    iput v0, p0, LSL0;->d:I

    iput v0, p0, LSL0;->e:I

    iput-object p1, p0, LSL0;->a:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final a(IJZLkotlin/jvm/functions/Function1;)LRL0;
    .locals 5

    iget-object v0, p0, LSL0;->c:Lne0;

    if-eqz v0, :cond_3

    new-instance v1, Lqr1;

    iget-object v2, v0, Lne0;->d:Ljava/lang/Object;

    check-cast v2, Lrr1;

    instance-of v3, v2, LAa;

    iget-object v4, p0, LSL0;->b:LjU;

    invoke-direct {v1, v0, p1, v4, p5}, Lqr1;-><init>(Lne0;ILjU;Lkotlin/jvm/functions/Function1;)V

    new-instance p5, LqE;

    invoke-direct {p5, p2, p3}, LqE;-><init>(J)V

    iput-object p5, v1, Lqr1;->d:LqE;

    if-eqz v3, :cond_1

    const/4 p2, 0x1

    if-eqz p4, :cond_0

    check-cast v2, LAa;

    iget-object p3, v2, LAa;->b:Ljava/util/PriorityQueue;

    new-instance p4, Les1;

    invoke-direct {p4, p2, v1}, Les1;-><init>(ILqr1;)V

    invoke-virtual {p3, p4}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    iget-boolean p3, v2, LAa;->c:Z

    if-nez p3, :cond_2

    iput-boolean p2, v2, LAa;->c:Z

    iget-object p2, v2, LAa;->a:Landroid/view/View;

    invoke-virtual {p2, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    check-cast v2, LAa;

    iget-object p3, v2, LAa;->b:Ljava/util/PriorityQueue;

    new-instance p4, Les1;

    const/4 p5, 0x0

    invoke-direct {p4, p5, v1}, Les1;-><init>(ILqr1;)V

    invoke-virtual {p3, p4}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    iget-boolean p3, v2, LAa;->c:Z

    if-nez p3, :cond_2

    iput-boolean p2, v2, LAa;->c:Z

    iget-object p2, v2, LAa;->a:Landroid/view/View;

    invoke-virtual {p2, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v2, v1}, Lrr1;->a(Lqr1;)V

    :cond_2
    :goto_0
    const-string p2, "compose:lazy:schedule_prefetch:index"

    int-to-long p3, p1

    invoke-static {p2, p3, p4}, Lgw2;->d0(Ljava/lang/String;J)V

    return-object v1

    :cond_3
    sget-object p1, LXX;->a:LXX;

    return-object p1
.end method
